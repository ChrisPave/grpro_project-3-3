package Entities;
import java.awt.Color;
import java.io.ObjectInput;
import java.io.ObjectInputFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;


/**
 * En ulv lever i en flok og jager sammen med den. Flokkens leder bevæger sig
 * rundt, og de andre ulve følger efter. Flokken bygger en fælles hule, som
 * ulvene sover og formerer sig i om natten. Ulve fra forskellige flokke
 * kæmper, når de mødes.
 *
 * @see Pack
 */
public class Wolf extends Predator{
    /**
     * Den flok, ulven tilhører.
     */
    Pack pack;
    /**
     * Angiver om ulven er flokkens leder. Feltet bliver ikke opdateret. Lederen
     * findes i stedet med {@link #isLeader()}.
     */
    boolean isLeader;
    
    

    /**
     * Opretter en ny ulv uden svamp og tilføjer den til flokken. En ulv kan gå
     * 35 ticks uden at spise og dør af alderdom, når den er 45 ticks gammel.
     *
     * @param pack den flok, ulven tilhører
     */
    public Wolf(Pack pack) {
    super(35, 45, false);
    this.pack = pack;
    pack.addWolf(this);
}


/**
 * Bestemmer hvad ulven gør i hvert tick:
 * <ol>
 *   <li>Alderen sættes op med 1.</li>
 *   <li>Er ulven i hulen, forlader den hulen om dagen og kan få en unge om natten.</li>
 *   <li>Ulven kæmper mod ulve fra andre flokke ved siden af den.</li>
 *   <li>Er det nat, og står ulven ved hulen, går den ind.</li>
 *   <li>Ellers udføres resten af turen af {@link Animal#act(World)}.</li>
 * </ol>
 *
 * @param world den verden, ulven lever i
 */
   @Override
public void act(World world) {
      age++;
    if (!world.contains(this)) return;
    
    isLeader();
    if (!world.isOnTile(this)) {         // is the wolf inside the den?
        if (world.isDay()) {
            leaveDen(world);              // Morning the wolf leaves the den
        } else {
            breed(world, species(world));                 // During the night a puppy has a chance to be born
        }
        return;                           // a wolf in the den does nothing else
    }
    wolfFight(world);
    if (!world.contains(this)) return;    // the wolf died
        
    if(pack.getDen() != null && distance(world.getLocation(this), pack.getDen().DenLocaion(world)) <= 1 && world.isNight()){
        enterDen(world);  // if the wolf is near the den at night, it goes inside
    } else {
       super.act(world);
    }
   
    
       
       
    
  
       
}
/**
 * Erstatter ulven med en {@link FungiWolf}, som tager ulvens plads i flokken.
 * Er ulven i hulen, kommer den smittede ulv også i hulen.
 *
 * @param world den verden, ulven lever i
 */
@Override 
void turn(World world){
    FungiWolf infected = new FungiWolf(this);
    pack.replaceWolf(this, infected);
    if(world.isOnTile(this)){
         Location l = world.getLocation(this);
         world.delete(this);
         world.setTile(l, infected);
    } else {
        world.delete(this);
        world.add(infected);
    }
   

}
/**
 * Sætter ulvens energi til 65 plus dens sult.
 *
 * @param world den verden, ulven lever i
 */
@Override 
void updateEnergy(World world){
    energy = 65 + hunger;
}

   
/**
 * Ulven spiser som andre rovdyr, se {@link Predator#eat(World, Object)}.
 * Spiser den et ådsel, deler den maden med flokken: de andre ulve får 10 i
 * sult for et lille ådsel og 20 for et stort, dog højst op til 35.
 *
 * @param world den verden, ulven lever i
 * @param target det objekt, ulven forsøger at spise
 * @return resultatet fra {@link Predator#eat(World, Object)}
 */
@Override
boolean eat(World world, Object target){
    if(target == null) return false;
    boolean ate = super.eat(world, target);
    if(world.contains(target)){
        return ate;
    }
    if(target instanceof SmallCarcass || target instanceof SmallFungiCarcass){
        for(Wolf w : pack.getWolves()){
            if(w != this){
                if(w.hunger >= 25){
                    w.hunger = 35;
                } else {
                    w.hunger = w.hunger + 10;
                }
            }
        }
    } else if(target instanceof Carcass || target instanceof FungiCarcass){
        for(Wolf w : pack.getWolves()){
            if(w != this){
                if(w.hunger >= 15){
                    w.hunger = 35;
                } else {
                    w.hunger = w.hunger + 20;
                }
            }
        }
    }
    return ate;
}



/**
 * Tjekker om ulven er flokkens leder, altså den første ulv i flokken.
 *
 * @return sand hvis ulven er leder, ellers falsk
 */
boolean isLeader(){
    if(pack.getLeader() == this){
        return true;
    } else {
        return false;
    }
}
 /**
  * Returnerer ulven selv. Ulve bruger ikke arten til at formere sig, da ungen
  * oprettes direkte i {@link #breed(World, Object)}.
  *
  * @param world den verden, ulven lever i
  * @return ulven selv
  */
@Override
 Object species(World world){
        return this;
    }
    
 
    /**
     * Finder alt det, ulven kan spise inden for 10 felter: kaniner, vaskebjørne
     * og ådsler, og bjørne hvis flokken har mere end 4 ulve.
     *
     * @param world den verden, ulven lever i
     * @return en liste med de spiselige objekter
     */
   @Override 
    List<Object> targets(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 10);
        List<Object> avalible = new ArrayList<Object>();
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
            if((o instanceof Bear || o instanceof FungiBear) && pack.packSize()>4){
                avalible.add(o);
                } else if(o instanceof Rabbit|| o instanceof FungiRabbit){
                    avalible.add(o);
                    }   else if(o instanceof Carcass || o instanceof FungiCarcass){
                        avalible.add(o);
                        } else if(o instanceof SmallCarcass || o instanceof SmallFungiCarcass){
                            avalible.add(o);
                            } else if(o instanceof Raccoon || o instanceof FungiRaccoon){
                                avalible.add(o);
                                }
                            
        }
        return avalible;

    }
   
            


        
     
 

    

    // The leader walks around randomly, the other wolves follow the leader
/**
 * Bevæger ulven sammen med flokken:
 * <ul>
 *   <li>Om natten går alle ulve mod hulen, hvis flokken har en.</li>
 *   <li>En ulv, der ikke er leder, går mod lederen. Er lederen i hulen, går
 *       ulven tilfældigt rundt.</li>
 *   <li>Lederen venter, til flokken er samlet. Har flokken ingen hule, bygger
 *       lederen en. Derefter jager lederen eller går tilfældigt rundt.</li>
 * </ul>
 *
 * @param world den verden, ulven lever i
 * @param energy ulvens energi, som er chancen i procent for at den bevæger sig
 */
@Override
public void moveAccordingToEnergy(World world, int energy) {
    if (world.isNight() && pack.getDen() != null) {
        super.moveTowardsTarget(world, pack.getDen());   // night: every wolf goes home
        return;
    }
    Wolf leader = pack.getLeader();
    if (leader == null || !world.contains(leader)) return;

    if (leader != this) {
        if(!world.isOnTile(leader)){
            super.moveAccordingToEnergy(world, energy);
            return;
        } 
        super.moveTowardsTarget(world, leader);      // The pack goes to the leader
        return;
    }
    // From here on, this wolf is the leader
    if (!isPackTogether(world)) {
        return;                                // Leader waits for pack
    }
     if (pack.getDen() == null) {               // NEW: no den yet → build one
        buildDen(world);
    }
    super.moveAccordingToEnergy(world, energy);
}
    /**
     * Tjekker om alle flokkens ulve på kortet er højst 2 felter fra lederen.
     *
     * @param world den verden, ulven lever i
     * @return sand hvis flokken er samlet, ellers falsk
     */
    boolean isPackTogether(World world) {
        Location leaderLocation = world.getLocation(this);
        for (Wolf w : pack.getWolves()) {
            if (world.contains(w) && world.isOnTile(w)) {
                if (distance(world.getLocation(w), leaderLocation) > 2) {
                    return false;                  // one wolf is too far away
                }
            }
        }
    return true;
    }
   
        /**
         * Finder det nærmeste spiselige objekt inden for 10 felter: ådsler, kaniner,
         * og bjørne hvis ulvens sult er 15 eller lavere.
         *
         * @param world den verden, ulven lever i
         * @return det nærmeste mål, eller {@code null} hvis der ikke er noget
         */
        @Override
        Object findTarget(World world) {
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 10);   // all tiles within 10 steps
            Object nearest = null;
            int best = Integer.MAX_VALUE;
            for (Location l : area) {
                Object o = world.getTile(l);
                if (o instanceof Carcass || o instanceof SmallCarcass || o instanceof FungiCarcass || o instanceof SmallFungiCarcass || o instanceof Rabbit || (hunger <= 15 && o instanceof Bear)) {
                    int d = distance(l, current);
                    if (d < best) {
                        best = d;
                        nearest = o;
                    }
                }
            }
            return nearest;
        }

   
       
        /**
         * Er mindst 2 ulve fra flokken i hulen, er der 5 % chance for, at der bliver
         * født en unge i hulen. Ungen kommer i samme flok og har svamp, hvis ulven har
         * svamp.
         *
         * @param world den verden, ulven lever i
         * @param species bruges ikke
         * @return sand hvis der blev født en unge, ellers falsk
         */
       @Override
        boolean breed(World world, Object species) {
            int wolvesInDen = 0;
            for (Wolf w : pack.getWolves()) {
            if (world.contains(w) && !world.isOnTile(w)) {
            wolvesInDen++;
        }
    }
            if (wolvesInDen < 2) return false;
            if (new Random().nextInt(100) >= 5) return false; 
            if(fungi){
                world.add(new FungiWolf(pack));  
            } else {
                world.add(new Wolf(pack));
            }
            return true;
}
          
       
    /**
     * Bygger en hule på ulvens felt, som hele flokken deler. Ligger der allerede
     * et ikke-blokerende objekt på feltet, prøver ulven igen næste tick.
     *
     * @param world den verden, ulven lever i
     */
    void buildDen(World world) {
        Location current = world.getLocation(this);
        if (world.containsNonBlocking(current)) {
            return;                       // grass or a hole is here, try again next step
            }
        WolfDen den = new WolfDen(pack);
            world.setTile(current, den);
            pack.setDen(den);                 // now the whole pack shares this den
    }
            // At night: if the wolf is within the 8 tiles around the den, it goes inside
    /**
     * Om natten går ulven ind i hulen, hvis den står højst ét felt fra den.
     *
     * @param world den verden, ulven lever i
     */
    void enterDen(World world) {
        WolfDen den = pack.getDen();
        if (den == null || !world.isNight()) return;
        if (distance(world.getLocation(this), world.getLocation(den)) <= 1) {
            world.remove(this);
        }
    }
    /**
     * Ulven kommer ud af hulen på et tilfældigt ledigt felt ved siden af den.
     * Er der ikke plads, prøver den igen næste tick.
     *
     * @param world den verden, ulven lever i
     */
    void leaveDen(World world) {
        WolfDen den = pack.getDen();
        if (den == null) return;
            Set<Location> free = world.getEmptySurroundingTiles(world.getLocation(den));
        if (free.isEmpty()) return;                // no room, try again next step
            List<Location> options = new ArrayList<>(free);
            world.setTile(options.get(new Random().nextInt(options.size())), this);
    }

    /**
     * Om dagen kæmper ulven mod ulve fra andre flokke på nabofelterne. Begge ulve
     * har 50 % chance for at vinde. Taberen dør, efterlader et {@link Carcass} og
     * fjernes fra sin flok.
     *
     * @param world den verden, ulven lever i
     */
    void wolfFight(World world){
        //If there is a wolf from another pack nearby, they fight
        if(world.isDay()==true){
              Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 1);
        for(Location loc: area){
            Object o = world.getTile(loc);
            if(o instanceof Wolf && this.pack != ((Wolf) o).pack){
                Wolf otherWolf = (Wolf) o;
               if(new Random().nextInt(100) < 50){
                
                   world.delete(this);
                   pack.removeWolf(this);
                   world.setTile(current, new Carcass());
                   
                   return;
               } else {
                     world.delete(otherWolf);
                     otherWolf.pack.removeWolf(otherWolf);
                     world.setTile(loc, new Carcass());
               }
            }
               }
            }
                      
        }
        /**
         * Ulven dør af alderdom eller sult, efterlader et ådsel og fjernes fra flokken.
         *
         * @param world den verden, ulven lever i
         * @param species ulvens art, som bestemmer hvilket ådsel der efterlades
         */
        @Override
        void die(World world, Object species){
            if(age >= maxAge || hunger <= 0){
            super.die(world, species);
            pack.removeWolf(this);
            }
        }
      
    /**
     * Returnerer hvordan ulven vises i simulationen:
     * <ul>
     *   <li>"wolf-leader": ulven er flokkens leder</li>
     *   <li>"wolf-small": ulven er 10 ticks eller yngre</li>
     *   <li>"wolf": alle andre ulve</li>
     * </ul>
     *
     * @return visningsinformation med det billede, der passer til ulvens tilstand
     */
     @Override
    public DisplayInformation getInformation() {
        if(isLeader() == true){
            return new DisplayInformation(Color.gray, "wolf-leader");
        } else if(age <= 10 && isLeader() == false){
            return new DisplayInformation(Color.gray, "wolf-small");
        } else {
            return new DisplayInformation(Color.gray, "wolf");
        }
        
    }
}





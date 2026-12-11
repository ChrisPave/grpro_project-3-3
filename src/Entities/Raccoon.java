package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

/**
 * En vaskebjørn er et natdyr, som spiser ådsler og gemmer sig i en busk om
 * dagen. Den springer væk fra bjørne og ulve, der kommer for tæt på.
 */
public class Raccoon extends Predator {
    /**
     * lokationen på busken, som vaskebjørnen gemmer sig i om dagen
     */
    Location bushLocation;   
       /**
        * Konstruktøren styrer vaskebjørnens felter.
        * En vaskebjørn har 35 sult, en max alder på 40 og ingen svamp
        */
       public Raccoon(){
        super(35, 40, false);
    }

 
    /**
     * Act bestemmer hvad en vaskebjørn foretager sig i hvert tick, og bestemmer også rækkefølgen
     * <ul>
     *   <li>Er den gemt i sin busk, kommer den frem mellem tid 10 og 15.</li>
     *   <li>Er den gemt, og er busken forsvundet, kommer den frem på buskens felt.</li>
     *   <li>kalder på super.act.</li>
     * </ul>
     * Alderen sættes op med 1 i hvert tick
     *
     * @param world den verden, vaskebjørnen lever i
     */
    @Override
    public void act(World world) {
        if (!world.contains(this)) return;
        age++;
        if (!world.isOnTile(this) && isBush(world.getTile(bushLocation))) {
            int time = world.getCurrentTime();
            if (time >= 10 && time <= 15) {
                reappear(world);
            }
            return;
        } else if(!world.isOnTile(this) && bushLocation != null && world.isTileEmpty(bushLocation)){
            
            world.setTile(bushLocation, this);
            bushLocation = null;
            return;
        } else {
            super.act(world);
        }
       
    }


    /**
     * Bestemmer hvor meget en vaskebjørn bevæger sig
     * Springer hvis der er et rovdyr  nærheden
     * <ol>
     *   <li> (0-9): vaskebjørnen går mod sin busk og gemmer sig</li>
     *   <li>tid 10-15: vaskebjørnen jager ådsler, eller går tilfældigt rundt</li>
     *   <li>tid 16-19: vaskebjørnen går mod sin busk og gemmer sig</li>
     * </ol>
     *
     * @param world den verden, vaskebjørnen lever i
     * @param energy vaskebjørnens energi, som er chancen i procent for at den bevæger sig tilfældigt
     */
    @Override
    public void moveAccordingToEnergy(World world, int energy) {
        if (world.isDay()){
            if(isInDanger(world)) return;
            flee(world);
            return;
            }
            if(isInDanger(world)) return; 
        int time = world.getCurrentTime();

        if (time <= 15) {
            if (!targets(world).isEmpty()) {
                super.hunt(world, 10);
                return;
            } else {
                super.moveAccordingToEnergy(world, energy); 
                return;  
            }
        } else { 
            flee(world);
        }
        }
    


    /**
     * Tjekker om der står en bjørn eller en ulv inden for 2 felter.
     *
     * @param world den verden, vaskebjørnen lever i
     * @return sand hvis der er et rovdyr i nærheden, ellers falsk
     */
    boolean isPredatorNearby(World world){
         Location current = world.getLocation(this);
    Set<Location> surrounding = world.getSurroundingTiles(current, 2);
    for(Location loc : surrounding){
       Object o = world.getTile(loc);
       if(o instanceof Bear || o instanceof Wolf){
        return true;
       }
        }
            return false;
    }
     /**
      * Springer væk fra en bjørn eller en ulv i nærheden, hvis der findes et
      * sikrere felt mere end ét felt væk.
      *
      * @param world den verden, vaskebjørnen lever i
      * @return sand hvis vaskebjørnen sprang væk, ellers falsk
      */
     boolean isInDanger(World world){
        if (isPredatorNearby(world) && distance(world.getLocation(this), jump(world)) > 1) {
            Location current = world.getLocation(this);
            Location safe = jump(world);
            if (safe != null && !safe.equals(current)) {
                world.move(this, safe);
                return true;
            }
        }
        return false;
    }

    /**
     * Erstatter vaskebjørnen med en {@link FungiRaccoon} på samme felt. Den
     * smittede vaskebjørn overtager vaskebjørnens sult, alder og busk.
     *
     * @param world den verden, vaskebjørnen lever i
     */
    @Override 
    void turn(World world){
        Location current =world.getLocation(this);
        world.delete(this);
        world.setTile(current, new FungiRaccoon(this));
    }

    /**
     * Finder alle ådsler inden for 10 felter, som vaskebjørnen kan spise.
     *
     * @param world den verden, vaskebjørnen lever i
     * @return en liste med ådslerne
     */
    @Override 
    List<Object> targets(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 10);
        List<Object> avalible = new ArrayList<Object>();
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
           if(o instanceof Carcass || o instanceof FungiCarcass){
            avalible.add(o);
           } else if(o instanceof SmallCarcass || o instanceof SmallFungiCarcass){
            avalible.add(o);
           }
                            
        }
        return avalible;

    }
    /**
     * Returnerer vaskebjørnens art, som bruges når vaskebjørnen formerer sig.
     *
     * @param world den verden, vaskebjørnen lever i
     * @return en ny {@link Raccoon}, eller en ny {@link FungiRaccoon} hvis vaskebjørnen har svamp
     */
     @Override
    Object species(World world){
        if(fungi == false){
            return new Raccoon();
        } else {
            return new FungiRaccoon();
        }
    }
    /**
     * Finder et ådsel på et af nabofelterne.
     *
     * @param world den verden, vaskebjørnen lever i
     * @return det første ådsel, der findes, eller {@code null} hvis der ikke er noget
     */
    @Override
    Object findTarget(World world){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        for(Location loc: area){
            
            Object o = world.getTile(loc);
            if(o instanceof Carcass){
                return o;
        } else if(o instanceof SmallCarcass){
            return o;
            } else if(o instanceof FungiCarcass){
                return o;
                } else if(o instanceof SmallFungiCarcass){
                    return o;
                }
                }
                return null;
    }
    // Go to the nearest bush and hide in it
    /**
     * Vaskebjørnen går mod sin busk. Har den ingen busk, eller er busken
     * forsvundet, finder den den nærmeste. Når vaskebjørnen står ved siden af
     * busken, gemmer den sig ved at blive fjernet fra kortet.
     *
     * @param world den verden, vaskebjørnen lever i
     */
    void flee(World world){
        Location current = world.getLocation(this);
        if(bushLocation == null || !isBush(world.getTile(bushLocation))){
            bushLocation = findNearestBush(world, current); 
            if(bushLocation == null) return; 
        }
        if(distance(current, bushLocation) > 1){
            super.moveTowardsTarget(world, world.getTile(bushLocation));
            current = world.getLocation(this);
        }
        if(distance(current, bushLocation) <= 1){
            world.remove(this); 
        }
    }

    /**
     * Tjekker om et objekt er en busk eller en bærbusk.
     *
     * @param o det objekt, der tjekkes
     * @return sand hvis objektet er en {@link Bush} eller en {@link BerryBush}
     */
    boolean isBush(Object o){
        return o instanceof Bush || o instanceof BerryBush;
    }
    
    /**
     * Finder den busk, der er tættest på vaskebjørnen.
     *
     * @param world den verden, vaskebjørnen lever i
     * @param current vaskebjørnens nuværende placering
     * @return placeringen af den nærmeste busk, eller {@code null} hvis der ikke er nogen buske
     */
    Location findNearestBush(World world, Location current){
        Location nearest = null;
        int best = Integer.MAX_VALUE;
        for(Location loc : world.getSurroundingTiles(current, world.getSize())){
            if(isBush(world.getTile(loc))){
                int d = distance(current, loc);
                if(d < best){
                    best = d;
                    nearest = loc;
                }
            }
        }
        return nearest;
    }

  
    /**
     * Placerer vaskebjørnen på et tilfældigt ledigt felt ved siden af sin busk.
     * Er der ingen ledige felter, bliver den i busken og prøver igen næste tick.
     *
     * @param world den verden, vaskebjørnen lever i
     */
    void reappear(World world){
        if(bushLocation == null) return;
        Set<Location> free = world.getEmptySurroundingTiles(bushLocation);
        if(free.isEmpty()) return; 
        List<Location> freeTiles = new ArrayList<>(free);
        Location next = freeTiles.get(new Random().nextInt(freeTiles.size()));
        world.setTile(next, this);
    }
    /**
     * Finder det felt inden for 2 felter, som er længst væk fra en bjørn eller en
     * ulv i nærheden. Findes der intet felt, som er længere væk end vaskebjørnens
     * nuværende placering, returneres den nuværende placering.
     *
     * @param world den verden, vaskebjørnen lever i
     * @return det sikreste felt, eller {@code null} hvis der ikke er nogen bjørn eller ulv inden for 2 felter
     */
    public Location jump(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 2);
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
            if(o instanceof Bear || o instanceof Wolf){
                Location predator = world.getLocation(o);
                Set<Location> free = world.getSurroundingTiles(current, 2);
                List<Location> freeList = new ArrayList<Location>();
                for(Location location : free){
                    if(world.isTileEmpty(location)){
                        freeList.add(location);
                    }
                }

                int safe = distance(current, predator);
                Location next = current;
                for(Location l : freeList){
                    if(distance(predator, l) > safe){ 
                        safe = distance(predator, l);
                        next = l;
                    }
                }
                return next;
                
            }
            
           
        }
        return null;
    }
   
    /**
     * Om natten kan vaskebjørnen formere sig, hvis der står en anden vaskebjørn
     * ved siden af den, og der er et ledigt nabofelt. Chancen er 16 %, og ungen er
     * altid en rask {@link Raccoon}.
     *
     * @param world den verden, vaskebjørnen lever i
     * @param species vaskebjørnens art, som bruges til at finde en partner
     * @return sand hvis der blev født en unge, ellers falsk
     */
    @Override
    boolean breed(World world, Object species) {
        if(world.isDay()) return false;
       Location current = world.getLocation(this);
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(area.isEmpty()) return false;
        if(super.breed(world, species)==true){
             if(new Random().nextInt(100) > 15) return false; 
        List<Location> options = new ArrayList<Location>(area);
        Location next = options.get(new Random().nextInt(options.size()));
                world.setTile(next, new Raccoon());
                return true;
        }
        return false;
    }
    /**
     * Returnerer hvordan vaskebjørnen vises i simulationen, afhængigt af dens
     * alder, og om den er smittet med svamp:
     * <ul>
     *   <li>"raccoon-small": 10 ticks eller yngre, uden svamp</li>
     *   <li>"raccoon": ældre end 10 ticks, uden svamp</li>
     *   <li>"raccoon-fungi-small": 10 ticks eller yngre, med svamp</li>
     *   <li>"raccoon-fungi": ældre end 10 ticks, med svamp</li>
     * </ul>
     *
     * @return visningsinformation med det billede, der passer til vaskebjørnens tilstand
     */
    @Override
    public DisplayInformation getInformation() {
        if(age <= 10 && fungi == true){
            return new DisplayInformation(Color.white, "raccoon-fungi-small");
        } else if(age > 10 && fungi == true){
            return new DisplayInformation(Color.white, "raccoon-fungi");
        } else if(age <= 10 && fungi == false){
            return new DisplayInformation(Color.white, "raccoon-small");
        } else {
            return new DisplayInformation(Color.white, "raccoon");
        }
       
    }

}
package Entities;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import helpers.FreeNonBlockingTiles;
import Entities.Hole;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;


/**
 * En kanin er et dyr, som kan følgende:
 * <ol>
 * <li> Bevæge sig rundt på verdenen, en kanin med høj alder bevæger sig mindre</li>
 * <li> Grave hull</li>
 * <li> gemme sig i huller om natten </li>
 * <li> formere sig med andre kaniner </li>
 * <li> spise græs </li>
 * </ol> 
 */
public class Rabbit extends Animal {
 
   
     
     /**
      * Opretter en ny kanin  En kanin kan gå 20 ticks uden at spise og
      * dør af alderdom, når den er 35 ticks gammel.
      */
     public Rabbit(){
        
       super(20, 35, false);
        
     }
      /**
       * Kaninens hul, som den gemmer sig i om natten.
       */
      Hole myHole;
   
    
    
   
    /**
     * Bestemmer i hvilken rækkefølge kaninens handlinger udføres i hvert tick:
     * <ol>
     *   <li>Alderen sættes op med 1.</li>
     *   <li>Er kaninen gemt, og er tiden 0 (morgen), kommer den frem igen.</li>
     *   <li>Bruger superklassens act metode.</li>
     *   <li>Står kaninen stadig på et felt, kan den grave et hul.</li>
     * </ol>
     *
     * @param world den verden, kaninen lever i
     */
    @Override
    public void act(World world) {
        age++;
        if(!world.isOnTile(this) && world.getCurrentTime() == 0){
            reappear(world);
        }
        
        super.act(world);
       if(!world.contains(this)|| !world.isOnTile(this)){
        return;
       }
       dig(world);
    }
    
   

        
    /**
     * Bevæger kaninen afhængigt af tidspunktet på dagen:
     * <ul>
     *   <li>tid 0: kaninen kommer frem fra sit hul, eller bevæger sig tilfældigt</li>
     *   <li>tid 1-5: kaninen bevæger sig tilfældigt</li>
     *   <li>tid 6-9: kaninen bevæger sig tilfældigt og søger derefter mod sit hul</li>
     *   <li>om natten (10-19): kaninen søger mod sit hul og gemmer sig</li>
     * </ul>
     *
     * @param world den verden, kaninen lever i
     * @param energy kaninens energi, som er chancen i procent for at den bevæger sig tilfældigt
     */
       @Override
    void moveAccordingToEnergy(World world, int energy){
         if(world.getCurrentTime()==0){
            if(!world.isOnTile(this) && world.getCurrentTime()== 0){
               reappear(world);
            } else {
                
                 super.moveAccordingToEnergy(world, energy);
            }
        } else if(world.getCurrentTime() > 0 && world.getCurrentTime() <= 5){
            super.moveAccordingToEnergy(world, energy);
        } else if (world.getCurrentTime() > 5 && world.getCurrentTime() <=9){
            if(world.contains(Hole.class)){
                flee(world);
            } else {
                super.moveAccordingToEnergy(world, energy);
            }
            flee(world);
        } else if (world.getCurrentTime() > 9){
             if(world.isOnTile(this)){
                 flee(world);
             } else {
                return;
             }
        }
    }
       
        
    
    
    /**
     * Returnerer kaninens art.
     *
     * @param world den verden, kaninen lever i
     * @return hvis fingi == false, new Rabbit() ellers new FungiRabbit()
     */
    @Override 
    Object species(World world){
        if(fungi == false){
            return new Rabbit();
        } else {
            return new FungiRabbit();
        }
       
    }
        /**
         * Finder noget at spise. Græs på kaninens eget felt vælges først. Ellers
         * returneres det første græs eller den første svamp på et nabofelt.
         *
         * @param world den verden, kaninen lever i
         * @return græsset eller svampen, eller null hvis der ikke er noget
         */
        @Override
        Object findTarget(World world){
          Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        Object g = world.getNonBlocking(current);
            if(g instanceof Grass){
                return g;
            }
        for(Location loc: area){
            Object o = world.getTile(loc);
            if(o instanceof Grass){
                return o;
            } else if(o instanceof Fungi){
                return o;
            }
           
    }
     return null;
}

    /**
     * Kaninen kan grav et hul på et felt, hvis der ikke allerede er et
     * Kaninen erstatter sit gamle hul med det nye
     * @param world den verden, kaninen lever i
     */
    void dig(World world) {
        
        if(new Random().nextInt(100) < 5) { 
            Location loc = world.getLocation(this);
            if(world.containsNonBlocking(loc)) {
               return; 
            }
            if(myHole != null){
                myHole.owner = null;
            }
            myHole = new Hole(this);
            world.setTile(loc, myHole);
           
           
        }
    }
    /**
     * Returnerer kaninens hul.
     *
     * @return kaninens hul, eller null hvis den ikke har et
     */
    public Hole getHole(){
       
        return myHole;
    }


    /**
     * Kaninen søger mod sit hul når det er aften.  Har kaninen ikke et hul, finden den det nærmeste, og gemmer det som dets hul
     * Når kaninen sit hul, gemmer den sig i løbet af natten
     *
     * @param world den verden, kaninen lever i
     */
    void flee(World world) {
        if(myHole!=null){
            
            super.moveTowardsTarget(world, myHole);
             Location current = world.getLocation(this);
             Location holeLocation = world.getLocation(myHole);
             
             if(world.isNight() && distance(current, holeLocation) <= 1){
                 world.remove(this); 
             }
            
    
        } else{
            
           Location current = world.getLocation(this);
           Hole nearest = null;
           int best = Integer.MAX_VALUE;
           for(Location loc : world.getSurroundingTiles(current,10)){
            Object o = world.getTile(loc);
            if(o instanceof Hole){
               int d = Math.max(Math.abs(loc.getX() - current.getX()),
                             Math.abs(loc.getY() - current.getY()));
            if (d < best) {
                best = d; 
                nearest = (Hole) o;
            }
            
           }
            
        }
        myHole = nearest;
        if(myHole == null){
            return;
        }
    super.moveTowardsTarget(world, myHole);
          Location currentLocation = world.getLocation(this);
             Location currentHoleLocation = world.getLocation(myHole);
             if(currentLocation.equals(currentHoleLocation)&&world.isNight()){
                 world.remove(this);
             }
       
       
       }
    }
       
     
    /**
     * Returnerer kaninens art
     *
     * @return hvis fungi==false new Rabbit, ellers new FungiRabbit()
     */
    Rabbit RabbitType(){
        if(fungi == false){
        return new Rabbit();
        } else {
            return new FungiRabbit();
        }
        
    }
    


/**
 * Om dagen har kaninen 15 % chance for at formere sig, hvis der står en anden
 * kanin ved siden af den, og der er et ledigt nabofelt. Kaninen skal være
 * ældre end 5 ticks. Ungen placeres på et tilfældigt ledigt nabofelt.
 *
 * @param world den verden, kaninen lever i
 * @param species Den nye kanin, som skal placeres
 * @return sand hvis der blev født en unge, ellers falsk
 */
@Override 
boolean breed(World world, Object species){
   if(world.isDay() && world.isOnTile(this)){
         Location current = world.getLocation(this);
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(area.isEmpty()) return false;
        if(new Random().nextInt(100) < 15) { //Sandsynlighed
        if(super.breed(world, species)== true) {
            if(age >5){
           
               List<Location> options = new ArrayList<>(area);
                Location next = options.get(new Random().nextInt(options.size()));
                world.setTile(next, species);
                return true;
            }
        }
           
         else {
            return false; // For ung
        }
    } else { //Ingen kaniner ved siden af, eller fejlet chance
        return false;
    }
    

   
}
    return false; 
}
/**
 * Sætter kaninens energi til 100 minus dens alder, så unge kaniner bevæger
 * sig mere end gamle.
 *
 * @param world den verden, kaninen lever i
 */
    @Override
void updateEnergy(World world){
    energy = 100 - age;
}

/**
 * Spiser græs og svampe
 *Hvis kanien spiser en svamp, bliver den til en FungiRabbit
 *
 * @param world den verden, kaninen lever i
 * @param target objektet kaninen spiser
 * @return sand hvis kaninen spiste, ellers falsk
 */
@Override
boolean eat(World world, Object target){
    if(world.isDay()){
        if(target instanceof Grass){
            super.eat(world, target);
            if(hunger > 10){
                hunger = 20;
            } else {
                hunger = hunger + 10;
            }
            
            return true;
        } else if(target instanceof Fungi){
            if(hunger > 10){
                hunger = 20;
            } else {
                hunger = hunger + 10;
            }
            if(fungi == true) return true;
            fungi = true;
            Location current = world.getLocation(this);
            world.delete(this);
            world.setTile(current, new FungiRabbit(this));
            return true;
        }
    } else {
        return false;
    }
    return false;
    }


    
   



/**
 * Kaninen dukker op fra sit hul
 * Er hullet optaget af en anden blocking entity, vil kaninen grave et nyt, et andet sted på verdnen
 * 
 *
 * @param world den verden, kaninen lever i
 */
void reappear(World world){
    if(world.isOnTile(this)) return;
    Location holeLocation = world.getLocation(myHole);
    if(world.isTileEmpty(holeLocation)){
        world.setTile(holeLocation, this); 
        return;
    }
    
    List<Location> options = new ArrayList<>();
    for(Location tile : FreeNonBlockingTiles.getFreeTiles(world)){
        if(world.isTileEmpty(tile)){
            options.add(tile);
        }
    }
    if(options.isEmpty()) return;
    Location newHole = options.get(new Random().nextInt(options.size()));
    myHole.owner = null; 
    myHole = new Hole(this);
    world.setTile(newHole, myHole);
    world.setTile(newHole, this);
}

    
         
     
/**
 * Kaninen gemmer sig i hullet
 *
 * @param world den verden, kaninen lever i
 */
void hide(World world){
    if(world.isOnTile(this)){
        world.remove(this);
    }
}




/**
 * Returnerer hvordan kaninen vises på baggrund af dens alder
 * <ol>
 *   <li>Hvis kaninen er 5 ticks eller yngre - rabbit-small</li>
 *   <li>"Hvis kaninen er ældre end 5 ticks - rabbit </li>
 * </ol>
 *
 * @return visningsinformation med det billede, der passer til kaninens alder
 */
public DisplayInformation getInformation(){
   
     if (age <= 5){
            return new DisplayInformation(Color.white, "rabbit-small");

    } else {
             return new DisplayInformation(Color.white, "rabbit-large");

    }
}
}

   





package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.random.*;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
/** Animal er en abstrakt klasse, som styrer alle dyrs fællestræk 
 * Dyr spiser, formerer sig med andre dry af samme art, bevæger sig rundt på verdenen, og dør.
*/
public abstract class Animal extends Entities{
   /**
    * Antal ticks dyret kan gå uden at spise, før det dør af sult.
    * Tallet falder med 1 hvert tick og stiger, når dyret spiser.
    */
   protected int hunger; /** feltet styrer dyrets sult */
    protected int energy; /** Feltet styrer dyrets energi-niveau */
    protected boolean fungi; /** Styrer om dyret er inficeret med svamp */
    
    /**Konstruktøren styrer dyrets felter.
     * @param hunger, bestemmer hvor mange ticks et dyr kan gå uden at spise
     * @param maxAge bestemmer hvor gammelt et dyr kan blive, før det dør af alderdom
     * @param fungi bestemmer om dyret har svamp eller ej
     */
   protected Animal( int hunger, int maxAge, boolean fungi){
        super(maxAge); /** sub-klasserne bestemmer selv deres max-alder */
        this.hunger = hunger; /**sub-klasserne bestemmer selv hvor mange ticks de kan gå uden at spise, før de dør */
        this.fungi=fungi; /** sub-klasserne bestemmer selv hvorvidt de har svamp eller ej */
    }
    /** Bestemmer hvordan og i hvilken rækkefølge dyrenes fællestræk eksekveres.
     * Hvis ikke dyret længere er i verdenen udføres nedenstående ikke
     * Hvis dyret er gemt udføres nedenstående ikke
     * @param world er verdenen dyrene lever i
     * @param species, dyrets art
     * @param target, dyrets bytte
     * @param energy, dyrets energi
     * @param hunger, dyrets sult
     */
    public void act(World world){
       
        if(!world.contains(this)){
            return;
        }
        if(!world.isOnTile(this)){
            return;
        } else {
             Object target = findTarget(world);
             Object species = species(world);
             updateEnergy(world);   

            boolean ate = eat(world, target); 
        if(!world.contains(this) || !world.isOnTile(this)) return;
            breed(world, species);
        if(!world.contains(this) || !world.isOnTile(this)) return;
            if(!ate){ 
            moveAccordingToEnergy(world, energy);
            }
              hunger--;
              if(!world.contains(this )|| !world.isOnTile(this)){
                return;
              }
              die(world, species);
        }
          
       
      
       
      
       
      
        
        
    }
    /** Returnerer dyrets art
     * @param world, verdenen dyrene lever i
     * @return objektet species, som er dyrets art
     */
    abstract Object species(World world);
    /** Returnerer det tætteste spiselige objekt
     * @param world, verdenen dyrene lever i
     * @return et objekt findTarget, som er et spiseligt objekt
     */
   abstract Object findTarget(World world);
    

   /** Finder den korteste distance mellem 2 lokationer på verdenen
    * @param Location a, den første lokation
    *@param  Location b, den anden lokation
    * @return en integer, som representerer den kortest mulige distance mellem 2 lokationer
    */
    protected int distance(Location a, Location b) {
        int xDistance = Math.abs(a.getX() - b.getX());   
        int yDistance = Math.abs(a.getY() - b.getY());  
        return Math.max(xDistance, yDistance);    
    }

/** tjekker om 2 dyr af samme art, eller underart, står ved siden af hinanden
 * @param world, som er verdenen dyrene lever i
 * @param species, som er det agerende dyrs art
 * @return sandt, hvis der er et dyr af samme art på et omkringliggende felt. Falsk hvis ikke
 */
    boolean breed(World world, Object species){
       
        Class<?> speciesClass = species.getClass();
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current);
        for(Location loc: surrounding){
            Object o = world.getTile(loc);
            if(o != null && (speciesClass.isInstance(o) || o.getClass().isInstance(species))){
                return true;
            }
            
    }
    
    return false;
}
    
    /** udregner dyrets energi hvert tick. Energien bruges til at bestemme chancen for om et dyr rykker sig
     * @param world, verdenen dyret lever i
     * @return energy, som er en int, der dyrets energi
     */
    void updateEnergy(World world){
        energy = 65 + hunger;
    }
    /** Finder et tilfældigt omkringliggende felt, og flytter dyret dertil
     * Hvis dyrets energi er lavere end et tilfældigt tal fra 0-99
     * Detso højere dyrets energi, desto højere chance har det for at bevæge sig
     * @param world, som er verdenen, dyret lever i
     * @param energy, som er dyrets energi, der bestemmer chancen for at det rykker sig
     */
    void moveAccordingToEnergy(World world, int energy){
        if(energy > new Random().nextInt(100)){
            
    Location current = world.getLocation(this);
    Set<Location> free = world.getEmptySurroundingTiles(current);
    if (free.isEmpty()) return;                    // nowhere to go
    List<Location> options = new ArrayList<>(free);
    Location next = options.get(new Random().nextInt(options.size()));
    world.move(this, next);
}
            }
    
/** Udregner den korteste distance mellem dyret og et givent objekt
 * Rykker dyret et felt tættere på pr tick
 * Dyret tager altid den korteste rute til målet
 * Hvis dyret i forvejen er på targets lokation, køres nedenstånde kode ikke
 * Hvis dyret ikke er gemt, eller målet ikke findes i verdenen, køres nedenstående kode ikke
 * @param world, verdenen, som dyret lever i
 * @param target, som er objektet, dyret rykkes imod
 */
    void moveTowardsTarget(World world, Object target){
        if(!world.isOnTile(this) || !world.contains(target)){
            return;
        } 
            
            Location current = world.getLocation(this);
            Location targetLocation = world.getLocation(target);
            if(current.equals(targetLocation)){
                return;
            } else if (!current.equals(target)) {
                Set<Location> freetiles = world.getEmptySurroundingTiles(current);
                int xDistance = Math.abs(current.getX() - targetLocation.getX());
                int yDistance = Math.abs(current.getY() - targetLocation.getY());
                int distance = Math.max(xDistance, yDistance);
                for(Location tile : freetiles){
                    int xDistanceToTarget = Math.abs(tile.getX() - targetLocation.getX());
                    int yDistanceToTarget = Math.abs(tile.getY() - targetLocation.getY());
                    int distanceToTarget = Math.max(xDistanceToTarget, yDistanceToTarget);
                    if(distanceToTarget < distance && world.isTileEmpty(tile)){
                        world.move(this, tile);
                        break;
                    }
                }
    }

        }
        /** Dyret dør, når det har nået dets maksimale levealder, eller sulter ihjel
         * Når dyret dør bliver det slettet fra verdenen
         * Dyret sætter et ådsel når det dør. Hvilket ådsel de efterlader, afhænger af hvilken art de er, og om de har svamp
         * Bjørne og ulve efterlader store ådsler, som har svamp, hvis de selv har det
         * kaniner og vaskebjørne efterlader små ådsler, som har svamp hvis de selv har det
         * @param world, verdenen som dyret lever i
         * @param species, som er dyrets egen art
         */
        void die(World world, Object species){
            
            if(age >= maxAge || hunger <=0){

                Location l = world.getLocation(this);
                world.delete(this);
                if(species instanceof Bear || species instanceof Wolf){
                    if(fungi == true){
                        world.setTile(l, new FungiCarcass());
                    } else {
                            world.setTile(l, new Carcass());
                    }
               
                } else if(species instanceof Rabbit || species instanceof Raccoon){
                    if(fungi == true){
                         world.setTile(l, new SmallFungiCarcass());
                    } else {
                            world.setTile(l, new SmallCarcass());
                    }
                   
                } 

            }
        }
        /** Dyret spiser et objekt
         * Når et objekt target bliver spist, slettes det fra verdenen
         * Hvis objektet er et andet dyr, efterlader det et ådsel.
         * Ådslets størrelse afhænger af dyret der bliver spists.
         *   Bjørne og ulve efterlader store ådsler, som har svamp, hvis de selv har det
         * kaniner og vaskebjørne efterlader små ådsler, som har svamp hvis de selv har det
         * Underklasserne bestemmer hvor meget et givent objekt mætter
         *  Hvis det spiselige objekt er null, eller objektet ikke eksisterer i verdenen, udføres nedenstående kode ikke
         * @param world, verdenen som dyrene lever i
         * @param target, som er det spiselige objekt, dyret forsøger at spise
         * @return metoden returnerer sandt, hvis handlingen blev udført successfuldt, og objektet target blev spist. Returnerer falskt, hvis handligen ikke blev udført
         * 
         */
        boolean eat(World world, Object target){
           
            Location l = world.getLocation(target);
             if(target == null || !world.contains(target)){
                return false;
             } else {
                world.delete(target);
               if(target instanceof Bear || target instanceof FungiBear){
                if(target instanceof FungiBear){
                    world.setTile(l, new FungiCarcass());
                } else {
                     world.setTile(l, new Carcass());
                }
               
            } else if(target instanceof Wolf || target instanceof FungiWolf){
                ((Wolf) target).pack.removeWolf((Wolf) target);
                if(target instanceof FungiWolf){
                    world.setTile(l, new FungiCarcass());
                } else {
                    world.setTile(l, new Carcass());
                }
                

            }else if(target instanceof Rabbit || target instanceof FungiRabbit){
                if(target instanceof FungiRabbit){
                    world.setTile(l,new SmallFungiCarcass());
                } else {
                    world.setTile(l, new SmallCarcass());
                }
            } else if(target instanceof Raccoon || target instanceof FungiRaccoon){
                if(target instanceof FungiRaccoon){
                    world.setTile(l, new SmallFungiCarcass());
                } else { 
                    world.setTile(l, new SmallCarcass());
                }

                return true;
            }

        }
        return true;
    }
}
     


   
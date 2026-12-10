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
/** Animal er en abstrakt klasse, som styrer alle dyrs fællestræk */
public abstract class Animal extends Entities{
   protected int hunger; /** feltet styrer dyrets sult */
    protected int energy; /** Feltet styrer dyrets energi-niveau */
    protected boolean fungi; /** Styrer om dyret er inficeret med svamp */
    
    /**Konstruktøren styrer dyrets felter.
     * @Param hunger, bestemmer hvor mange ticks et dyr kan gå uden at spise
     * @Param maxAge bestemmer hvor gammelt et dyr kan blive, før det dør af alderdom
     * @Param fungi bestemmer om dyret har svamp eller ej
     */
   protected Animal( int hunger, int maxAge, boolean fungi){
        super(maxAge); /** sub-klasserne bestemmer selv deres max-alder */
        this.hunger = hunger; /**sub-klasserne bestemmer selv hvor mange ticks de kan gå uden at spise, før de dør */
        this.fungi=fungi; /** sub-klasserne bestemmer selv hvorvidt de har svamp eller ej */
    }
    /** Bestemmer hvordan og i hvilken rækkefølge dyrenes fællestræk eksekveres i
     * @Param world er verdenen dyrene lever i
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
    abstract Object species(World world);
   abstract Object findTarget(World world);
    

    protected int distance(Location a, Location b) {
        int xDistance = Math.abs(a.getX() - b.getX());   // steps sideways
        int yDistance = Math.abs(a.getY() - b.getY());   // steps up/down
        return Math.max(xDistance, yDistance);    
    }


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
    
    
    void updateEnergy(World world){
        energy = 65 + hunger;
    }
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
     


   
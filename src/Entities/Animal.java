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
public abstract class Animal implements Actor, DynamicDisplayInformationProvider{
   protected int hunger;
   protected int age = 0;
    protected int energy;
    protected int maxAge;
    protected int distance(Location a, Location b) {
        int xDistance = Math.abs(a.getX() - b.getX());   // steps sideways
        int yDistance = Math.abs(a.getY() - b.getY());   // steps up/down
        return Math.max(xDistance, yDistance);           
    }
   protected Animal( int hunger, int maxAge){
        this.hunger = hunger;
        this.maxAge = maxAge;
    }
    public void act(World world){
         age++;
        if(!world.contains(this)){
            return;
        }
        if(actorLocation(world) == null){
            return;
        } else {
            moveAccordingToEnergy(world, energy, actorLocation(world));
        }
       
        if(world.isOnTile(this)){
            Object species = species(world);
           breed(world, species);
           Object target = findTarget(world);
            eat(world, target);
            hunger--;
        }
          
       
      
        updateEnergy(world);
      
        die(world);
      
        
        
    }
    abstract Object species(World world);
   abstract Object findTarget(World world);
    abstract Location actorLocation(World world);


    boolean breed(World world, Object species){
        if (new Random().nextInt(100) < 5) {   
        Class<?> speciesClass = species.getClass();
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current);
        for(Location loc: surrounding){
            Object o = world.getTile(loc);
            if(o != null && o.getClass() == speciesClass){
                return true;
            }
            
    }
    } else {
        return false;
    }
    return false;
}
    
    
    void updateEnergy(World world){
        energy = 65 + hunger;
    }
    void moveAccordingToEnergy(World world, int energy, Location actorLocation){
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
        void die(World world){
            if(age >= maxAge || hunger <=0){
                world.delete(this);
            }
        }
        boolean eat(World world, Object target){
             if(target == null || !world.contains(target)){
                return false;
             } else {
                world.delete(target);
                return true;
             }
        }
    
}
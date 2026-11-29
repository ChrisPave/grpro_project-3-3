package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.random.*;
import helpers.Eat;
import helpers.Move;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
public abstract class Animal implements Actor, DynamicDisplayInformationProvider{
   protected int hunger;
   protected int age;
   protected int energyBar = 100;
    protected int energy = energyBar - age;
   protected Animal( int hunger){
        this.hunger = hunger;
    }
    public void act(World world){
        age++;
        energy = energy -5;
        hunger--;
        //MoveAccordingToEnergy
        //MoveTowardsTarget
        //Breed
        //Die
        //Eat
    }
    void move(World world, Location loc) {
    Set<Location> free = world.getEmptySurroundingTiles(loc);
    if (free.isEmpty()) return;                    // nowhere to go
    List<Location> options = new ArrayList<>(free);
    Location next = options.get(new Random().nextInt(options.size()));
    world.move(this, next);
}

    void moveAccordingToEnergy(World world, Object actor, int energy, Location loc){
        if(energy > new Random().nextInt(100)){
            move(world, loc);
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
            if(age >= 50 || hunger <=0){
                world.delete(this);
            }
        }
       boolean eat(World world, Class<?> food){
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           Object o = world.getTile(loc);
           if(food.isInstance(o)){
            world.delete(o);
            return true;
           } 
           
        }
        return false;
    } 
    public boolean breed(World world, Class<?> species){
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        for(Location loc : area){
            Object o = world.getTile(loc);
            if(species.isInstance(o)){
                for(Location l : area){
                    if(world.isTileEmpty(loc)){
                        world.setTile(loc, species);
                        return true;
                    } 
                }
            } 
            
            
        }
        return false;
    }
}
package Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.world.Location;
import itumulator.world.World;

public abstract class Predator extends Animal{
    

    protected Predator(int hunger, int maxAge, boolean fungi) {
        super(hunger, maxAge, fungi);
       
    }

   
    @Override 
    public void moveAccordingToEnergy(World world, int energy){
        if(energy <= new Random().nextInt(100)) return;
        if(targets(world).isEmpty()){
            super.moveAccordingToEnergy(world, energy);
        } else {
            hunt(world, energy);
        }
    }
    
    public void hunt(World world, int radius){
           radius = radiusReturn(world);
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, radius);
        int best = Integer.MAX_VALUE;
        Object nearest = null;
        if(targets(world).isEmpty()) return; //No targets 
            for (Location l : surrounding) {
                Object o = world.getTile(l);
                if(!targets(world).contains(o)){
                   //Do nothing
                } else {
                    int d = distance(l, current);
                    if (d < best) {
                        best = d;
                        nearest = o;
                }
                    
                    }
                }
                if(nearest == null) return;
                Location nearestLocation = world.getLocation(nearest);
                if(distance(current, nearestLocation) > 1){
                    moveTowardsTarget(world, nearest);
                } else {
                    super.eat(world, nearest);
                }
            }
            
    
  
     abstract List<Object> targets(World world);
        
     @Override 
     boolean eat(World world, Object target){
        if(target == null) return false; // No targets nearby
        Location current = world.getLocation(this);
        Location targetLocation = world.getLocation(target);
        if(distance(current, targetLocation) > 1) return false; // Nothing to eat nearby
        if(target instanceof Carcass || target instanceof FungiCarcass){
            super.eat(world, target);
            if(hunger > 15){
                hunger = 35;
            } else {
                hunger = hunger + 20;
            }
            if(target instanceof FungiCarcass){
                if(fungi == true) return true; // Animal is already turned
                     turn(world); 
                     fungi = true;
                    return true;
            }
        } else if(target instanceof SmallCarcass || target instanceof SmallFungiCarcass){
            super.eat(world, target);
            if(hunger > 25){
                hunger = 35;
            } else {
                hunger = hunger +10;
            }
            if(target instanceof SmallFungiCarcass){
                if(fungi==true) return true; 
                turn(world);
                fungi=true;
                return true;
            }
        }else if(target instanceof BerryBush){
            Location bushLocation = world.getLocation(target);
            super.eat(world, target);
            world.setTile(bushLocation, new Bush());
            if(hunger > 30){
                hunger = 30;
            } else {
                hunger = hunger +5;
            }
       

             
        }else if(targets(world).contains(target)){
            super.eat(world, target);
            return true;
        }
            return false; // Animal did not eat on this tick
     }
      abstract void turn(World world);
        
 
     public int radiusReturn(World world){
        int radius = 0;
        if(!world.isOnTile(this)){
          
            radius = 0;
        } else {
            Location current = world.getLocation(this);
            Object o =world.getTile(current);
            if(o instanceof Bear){
                radius = 2;
            } else {
                radius = world.getSize() * world.getSize();
            }
        }
        return radius;
     }
}

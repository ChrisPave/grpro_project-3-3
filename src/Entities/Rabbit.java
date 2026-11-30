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


public class Rabbit extends Animal {
   
     // Called by itumulator once every step
     public Rabbit(){
       super(20);
        
     }
      Hole myHole;
    
    
    
   
    @Override
    public void act(World world) {
         
        super.updateEnergy(world);
        super.die(world);
        moveAccordingToTime(world);
       //breed
       //dig
       //eat

        
       
        if(world.getCurrentTime() == 0){
            if(world.isOnTile(this)){
               moveAccordingToEnergy(world, energy);
            } else{
                reappear(world);
            }
        } else if(world.getCurrentTime() > 0 && world.getCurrentTime() <= 5){
           moveAccordingToEnergy(world, energy);
        } else if(world.getCurrentTime() > 5 && world.getCurrentTime() <= 9){
            flee(world);
        }
        if(world.isDay()){
        breed(world);
        dig(world);
        eat(world);
    }

    }
    

        
       
    void moveAccordingToTime(World world){
         if(world.getCurrentTime()==0){
            if(world.isOnTile(this)){
                super.moveAccordingToEnergy(world, energy);
            } else {
                reappear(world);
            }
        } else if(world.getCurrentTime() > 0 && world.getCurrentTime() <= 5){
            super.moveAccordingToEnergy(world, energy);
        } else if (world.getCurrentTime() > 5 && world.getCurrentTime() <=9){
            flee(world);
        } else if (world.getCurrentTime() > 9){
             if(!world.isDay() && myHole!=null && world.isOnTile(this) && world.getLocation(this).equals(world.getLocation(myHole))){
            hide(world);
        }
    }
       
        
    }
    //Rabbits have a higher chance of moving, if they are young
    //Rabbits only move during day-time
    //Rabbits only get hungry during day time
    
        


    void dig(World world) {
        // Rabbit digs a hole
        if(new Random().nextInt(100) < 5) { // 5% chance to dig a hole
            Location loc = world.getLocation(this);
            if(world.containsNonBlocking(loc)) {
               return; // Can't dig a hole if there's already a non-blocking object
            }
            myHole = new Hole(this);
            world.setTile(loc, myHole);
           
           
        }
    }
    public Hole getHole(){
        //Returns the hole of a Rabbit
        return myHole;
    }

//Rabbits seek towards thir hole at nighttime
    void flee(World world) {
        if(myHole!=null){
            //If rabbits DO have a hole
            super.moveTowardsTarget(world, myHole);
             Location current = world.getLocation(this);
             Location holeLocation = world.getLocation(myHole);
             if(current.equals(holeLocation)&&world.isNight()){
                 world.remove(this);
             }
            
    
        } else{
            //If rabbits DO NOT have a hole
            //They find the nearest hole, and claim it as theirs
           Location current = world.getLocation(this);
           Hole nearest = null;
           int best = Integer.MAX_VALUE;
           for(Location loc : world.getSurroundingTiles(current, 4)){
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
       
     
       
    

//Rabbit breeds with another rabbit, and another rabbit gets placed
void breed(World world){
    if (!world.isOnTile(this)) return;                
    Location current = world.getLocation(this);

    // find rabbits on the tiles around this rabbit
    Set<Rabbit> neighbours = world.getAll(Rabbit.class, world.getSurroundingTiles(current));
    if (neighbours.isEmpty()) return;                  // no partner nearby

    if (new Random().nextInt(100) < 5) {              // 5% chance to breed
        Set<Location> free = world.getEmptySurroundingTiles(current);
        if (free.isEmpty()) return;                    // no room for a baby
        List<Location> options = new ArrayList<>(free);
        Location next = options.get(new Random().nextInt(options.size()));
        world.setTile(next, new Rabbit());
    }

}
    

//Rabbits may eat grass, if they are standing on it. Hunger resets after eating
boolean eat(World world){
   Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           Object o = world.getTile(loc);
           if(o instanceof Grass){
            world.delete(o);
            return true;
           } 
           
        }
        return false;
    }


//Rabbits reappear on the map
//If another blocking object is on the tile, the rabbit tries to find an empty tile, and dig an exit there
//The new hole becomes the rabbits hole
void reappear(World world){
    if(!world.isOnTile(this)){
        Location holeLocation = world.getLocation(myHole);
        if(world.isTileEmpty(holeLocation)==true){
            world.setTile(holeLocation, this);
        } else {
              Location newHole = FreeNonBlockingTiles.randomNonBlockingTile(world);
            while(world.isTileEmpty(newHole)==false){
            newHole = FreeNonBlockingTiles.randomNonBlockingTile(world);
        }
         myHole = new Hole(this);
        world.setTile(newHole, myHole);
        world.setTile(newHole, this);
        
    }
}
        }
    
        
     
void hide(World world){
    if(world.isOnTile(this)){
        world.remove(this);
    }
}




public DisplayInformation getInformation(){
            return new DisplayInformation(Color.white, "rabbit-large");
        }
     }




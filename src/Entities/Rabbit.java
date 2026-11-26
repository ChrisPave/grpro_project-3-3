package Entities;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import helpers.Move;
import helpers.Eat;
import helpers.FreeNonBlockingTiles;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;


public class Rabbit extends Animal {
     // Called by itumulator once every step
    Rabbit(int age, int energy, int hunger, Location myHole){
        super(age, energy);
        this.hunger = hunger;
        myHole = null;
    }
    
    
   
    @Override
    public void act(World world) {
        
        
        //Rabbits move differently according to time of day
        //When the day starts, they reappear from their holes, if hidden, or move, if not
        //If it is close to night, they seek towards their holes
        //Rabbits don't move at night
        if(!world.contains(this)){
            return;
        }
        if(world.getCurrentTime() == 0){
            if(world.isOnTile(this)){
                moveAccordingToAge(world);
            } else{
                reappear(world);
            }
        } else if(world.getCurrentTime() > 0 && world.getCurrentTime() <= 5){
           moveAccordingToAge(world);
        } else if(world.getCurrentTime() > 5 && world.getCurrentTime() <= 9){
            flee(world);
        } else if(!world.isDay() && myHole!=null && world.isOnTile(this) && world.getLocation(this).equals(world.getLocation(myHole))){
            hide(world);
        }
        if(world.isDay()){
            hunger--;
            age++;
            energy = energy - 10;
            eatGrass(world);
            dig(world);
            
            starve(world);
            if(age>15){
                breed(world);
            }
        } else {
            return;
        }
        
        
    }
    //Rabbits have a higher chance of moving, if they are young
    //Rabbits only move during day-time
    //Rabbits only get hungry during day time
    void moveAccordingToAge(World world){
        if(world.isDay()==true){
            Location current = world.getLocation(this);
           Move.moveAccordingToEnergy(world,this, energy, current);
        }
    }
        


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
             Move.moveTowardsTarget(world, this, myHole);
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
        Move.moveTowardsTarget(world, this, myHole);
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
void eatGrass(World world){
   Eat.eat(world, this, Grass.class);
   if(hunger > 10){
    hunger = 15;
   }else {
    hunger = hunger + 5;
   }
   if(energy > 80){
    energy = 100;
   } else {
     energy = energy + 20;

   }
  

}

//Rabbits die if they are too old, or starve to death
void starve(World world){ //
    {
        if(hunger <= 0 || age >= 50){
            world.delete(this);
        }
    }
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




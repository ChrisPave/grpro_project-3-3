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
        
       super(20, 35, false);
        
     }
      Hole myHole;
   
    
    
   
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
       
        
    
    //Rabbits have a higher chance of moving, if they are young
    //Rabbits only move during day-time
    //Rabbits only get hungry during day time
    @Override 
    Object species(World world){
        return this;
       
    }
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
                return fungi;
            }
           
    }
     return null;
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
            super.moveTowardsTarget(world, myHole);
             Location current = world.getLocation(this);
             Location holeLocation = world.getLocation(myHole);
             
             if(world.isNight() && distance(current, holeLocation) <= 1){
                 world.remove(this);
             }
            
    
        } else{
            //If rabbits DO NOT have a hole
            //They find the nearest hole, and claim it as theirs
           Location current = world.getLocation(this);
           Hole nearest = null;
           int best = Integer.MAX_VALUE;
           for(Location loc : world.getSurroundingTiles(current, 10)){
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
       
     
    Rabbit RabbitType(){
        if(fungi == false){
        return new Rabbit();
        } else {
            return new FungiRabbit();
        }
        
    }
    

//Rabbit breeds with another rabbit, and another rabbit gets placed
@Override 
boolean breed(World world, Object species){
   if(world.isDay() && world.isOnTile(this)){
         Location current = world.getLocation(this);
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(new Random().nextInt(100) < 15) { // 15% chance to breed
        if(super.breed(world, species)== true) {
            if(age >5){
           
               List<Location> options = new ArrayList<>(area);
                Location next = options.get(new Random().nextInt(options.size()));
                world.setTile(next, species);
                return true;
            }
        }
           
         else {
            return false; // too young to breed
        }
    } else { // No mates nearby, or failed the breeding chance
        return false;
    }
    

   
}
    return false; 
}
    @Override
void updateEnergy(World world){
    energy = 100 - age;
}
//Rabbits may eat grass, if they are standing next to it. Hunger resets after eating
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
    if(fungi == false && age <= 5){
        return new DisplayInformation(Color.white, "rabbit-small");
    } else if(fungi == false && age > 5){
        return new DisplayInformation(Color.white, "rabbit-large");

    } else if (fungi == true && age <= 5){
            return new DisplayInformation(Color.white, "rabbit-fungi-small");

    } else {
             return new DisplayInformation(Color.white, "rabbit-fungi-large");

    }
}
}

   





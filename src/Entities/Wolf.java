package Entities;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;


public class Wolf extends Animal{
    Pack pack;

    public Wolf(Pack pack) {
    super(30);
    this.pack = pack;
    pack.addWolf(this);
}


    @Override
    public void act(World world) {
        eat(world);
        energyDecay();
        wolfAge();
        wolfDies(world, world.getLocation(this));
        if(world.isDay()) {
           move(world);
        }
    }


   
    @Override
     boolean eat(World world){
            Location current = world.getLocation(this);
            Set<Location> area = world.getSurroundingTiles(current);
            for(Location l : area){
                Object o = world.getTile(l);  
                if(hunger <= 15 && o instanceof Bear){         
             world.delete(o);                            
            for(Wolf w : pack.getWolves()){             
                if (w.hunger > 15) {
                    w.hunger = 30;
                } else {
                 w.hunger = w.hunger + 15;
            }
         }
            return true;                              
        }
            if(o instanceof Rabbit){         
                world.delete(o);
                 for(Wolf w : pack.getWolves()){
                    if(w.hunger > 20){
                        w.hunger = 30;
                    } else {
                        w.hunger = w.hunger + 10;
                    }
            }
            return true;
        }
    }
    return false;    
}

        
     
 

    

    // The leader walks around randomly, the other wolves follow the leader
@Override
void move(World world) {
    Wolf leader = pack.getLeader();
    if (leader == null || !world.contains(leader)) return;

    if (leader != this) {
        moveTowardsTarget(world, leader);      // The pack goes to the leader
        return;
    }
    // From here on, this wolf is the leader
    if (!isPackTogether(world)) {
        return;                                // Leader waits for pack
    }
    Object prey = findPrey(world);             // Hunts for prey if the pack is together
    if (prey != null) {
        moveTowardsTarget(world, prey);
    } else {
        moveAccordingToEnergy(world, energy);  //Nothing to hunt, move randomly
    }
}
    boolean isPackTogether(World world) {
        Location leaderLocation = world.getLocation(this);
        for (Wolf w : pack.getWolves()) {
            if (world.contains(w) && world.isOnTile(w)) {
                if (distance(world.getLocation(w), leaderLocation) > 2) {
                    return false;                  // one wolf is too far away
                }
            }
        }
    return true;
    }
        Object findPrey(World world) {
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 10);   // all tiles within 10 steps
            Object nearest = null;
            int best = Integer.MAX_VALUE;
            for (Location l : area) {
                Object o = world.getTile(l);
                if (o instanceof Rabbit || (hunger <= 15 && o instanceof Bear)) {
                    int d = distance(l, current);
                    if (d < best) {
                        best = d;
                        nearest = o;
                    }
                }
            }
            return nearest;
        }

    // Number of steps between two tiles
    int distance(Location a, Location b) {
        int xDistance = Math.abs(a.getX() - b.getX());   // steps sideways
        int yDistance = Math.abs(a.getY() - b.getY());   // steps up/down
        return Math.max(xDistance, yDistance);           // the biggest is the real number of steps
    }

       
        // Wolf loses energy every act / day
        public void energyDecay() {
            energy -= 5;


        }
        // Wolf increases age by 1 each act / day
        public void wolfAge() {
            age += 1;
        }
        // Remove the wolf from the world if it has no energy or is too old
        public void wolfDies(World world, Location location){
           
            if (hunger <= 0 || age >= 50) {
                world.delete(this);
                pack.removeWolf(this);
            }
        }
       @Override
       void breed(World world) {
          
           
       }


       
           


       








































     @Override
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.gray, "wolf");
    }
}





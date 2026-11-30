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
    super(30);
    Pack pack;


    public Wolf(Pack pack) {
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
           moveTowardsPack(world);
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
                w.hunger = w.hunger + 15;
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

        
     
 //Wolf eats rabbit(s)

    

    
        // The leader walks around randomly, the other wolves follow the leader
    public void moveTowardsPack(World world) {
        Wolf leader = pack.getLeader();
        if (leader == this) {
            Move.move(world, this, world.getLocation(this));
     } else if (leader != null) {
            Move.moveTowardsTarget(world, this, leader);
    }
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





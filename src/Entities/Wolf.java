package Entities;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import helpers.Eat;
import helpers.Move;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;


public class Wolf implements Actor, DynamicDisplayInformationProvider{
    int energy = 100;
    int age = 0;
    int hunger = 20;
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


   


 //Wolf eats rabbit(s)
    public void eat(World world){
        if(Eat.eat(world, this, Rabbit.class)){
            if(hunger > 5){
                hunger = 20;
            } else {
                hunger += 15;
            }
            if(energy > 50){
                energy = 100;
            } else {
                energy += 50;
            }
        }
    }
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
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.gray, "wolf");
    }
}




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
//Methods: move(), eatAnimal(), eatBerries(), breed(), die(), killBear() 

public class Bear implements Actor, DynamicDisplayInformationProvider{
int hunger = 15;
int age = 0;
Location home;
int energy = 100;
    

    @Override
    public void act(World world) {
        if(home == null){
            home = world.getLocation(this);
        } else {
            if(energy > new Random().nextInt(energy)){
                 move(world); 
            }
           
        }
       age++;
       energy = energy - 10;
       

       

    }
    
    
    void move(World world){
        Move.moveAccordingToEnergy(world, this, energy, home);
    }
    void eatRabbits(World world){
        if(Eat.eat(world, this, Rabbit.class)){
            hunger += 5;
            if(energy > 90){
                energy = 100;
            } else {
                energy = energy + 10;
            }
        }
    }
    void eatWolves(World world){
        if(Eat.eat(world, this, Wolf.class)){
            if(hunger > 5){
                hunger = 15;
            } else {
                hunger+=10;
            }
            if(energy > 80){
                energy = 100;
            } else {
                energy +=20;
            }
        }
    }
    void eatBerries(World world){
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           Object o = world.getTile(loc);
           
           
        }
        return false;
            if(hunger > 12){
                hunger = 15;
            } else {
                hunger +=3;
            }
            if(energy > 95){
                energy = 100;
            } else {
                energy += 5;
            }
           Location bush = world.getLocation(BerryBush.class);
           world.setTile(bush, new Bush());
        }
    }

    void die(World world){
        if(hunger == 0 || age >=50){
            world.delete(this);
        }
    }
       







    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "bear");
    }
    
}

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
        die(world);
        if(!world.contains(this)){
            return;
        }
        if(home == null){
            home = world.getLocation(this);
        } else {
            move(world);
           
        }
       age++;
       energy = energy - 10;
       eatBerries(world);
       eatRabbits(world);
       eatWolves(world);
        breed(world);
        killBear(world);
       

    }
    
    
    void move(World world){
        Move.moveAccordingToEnergy(world, this, energy, home);
    }
    void killBear(World world){
        if(age <= 15){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           if(world.getTile(loc) instanceof Bear){
           world.delete(world.getTile(loc));
           world.setTile(loc, new Carcass());
           return;
        } 
    }
}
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
           if(world.getTile(loc) instanceof BerryBush){
           world.delete(world.getTile(loc));
           world.setTile(loc, new Bush());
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
           return;
        }
        
        }

           
           
    }

    void die(World world){
        if(hunger <= 0 || age >=50){
            Location current = world.getLocation(this);
            world.delete(this);
            world.setTile(current, new Carcass());
            
        }
    }
    void breed(World world){   
    if(age >15){            
    Location current = world.getLocation(this);

    // find Bear on the tiles around this rabbit
    Set<Bear> neighbours = world.getAll(Bear.class, world.getSurroundingTiles(current));
    if (neighbours.isEmpty()) return;                  // no partner nearby

    if (new Random().nextInt(100) < 5) {              // 5% chance to breed
        Set<Location> free = world.getEmptySurroundingTiles(current);
        if (free.isEmpty()) return;                    // no room for a baby
        List<Location> options = new ArrayList<>(free);
        Location next = options.get(new Random().nextInt(options.size()));
        world.setTile(next, new Bear());
     }

    }
}     







    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "bear");
    }
    
}

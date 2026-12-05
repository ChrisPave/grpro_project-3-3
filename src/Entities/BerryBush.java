package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
import helpers.Spread;
import java.awt.Color;
import java.util.Random;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;

//Methods: spread(), dropBerries()

public class BerryBush extends Plants {
    
    
   @Override 
    Object newObject(){
        return new Bush();
    }
    @Override
    void spread(World world, Object newObject){
        Location current = world.getLocation(this);
        if(age > 15){
            world.delete(this);
            world.setTile(current , new Bush());
        } else if(age <= 15){
            if(new Random().nextInt(100) < 8){
                super.spread(world, newObject);
            world.delete(this);
            world.setTile(current, new Bush());
            }
            
        }
        }
    
    
    
    public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "bush-berries");

        }
}

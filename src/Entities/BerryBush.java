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
    public int ageSinceLastBerry;



   public  BerryBush(){
        super(25);
        this.ageSinceLastBerry = 0;
    }
   public  BerryBush(Bush original){
        super(original.maxAge);
        this.ageSinceLastBerry = original.ageSinceLastBerry;
    }
    @Override 
    public void act(World world){
        ageSinceLastBerry++;
        super.act(world);

    }
   @Override 
    Object newObject(){
        return new Bush();
    }
    @Override
    void spread(World world, Object newObject){
        if(ageSinceLastBerry >= 10){
            dropBerries(world);
        }
      
            
        }
        
        void dropBerries(World world){
            Location current = world.getLocation(this);
            world.delete(this);
            world.setTile(current, new Bush(this));
        }
    
    
    
    public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "bush-berries");

        }
}

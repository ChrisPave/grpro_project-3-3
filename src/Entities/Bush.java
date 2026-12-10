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

public class Bush extends Plants {
   public int ageSinceLastBerry = 0;
    Bush(){
        super(25);
        this.ageSinceLastBerry = 0;
    }
    Bush(BerryBush original){
        super(original.maxAge);
        this.ageSinceLastBerry = 0;
        this.age=original.age;
    }
    @Override
    public  void act(World world){
        ageSinceLastBerry++;
        super.act(world);
        if(!world.contains(this)) return;
        if(ageSinceLastBerry >= 10 ){
                growBerries(world);
                ageSinceLastBerry = 0;
        }
    }
    //Spreads a new bush to a surrounding empty tile
    Object newObject(){
        return new Bush();
       
    }
    //Deletes the bush, and places a new berry bush
    void growBerries(World world){
        if(ageSinceLastBerry <= 9) return;
        Location current =world.getLocation(this);
        world.delete(this);
        world.setTile(current, new BerryBush(this));
    }
    public DisplayInformation getInformation(){
            return new DisplayInformation( Color.black,"bush");

        }
    
    
}

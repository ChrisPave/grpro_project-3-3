package Entities;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import java.util.Random;

public abstract class Plants implements Actor, NonBlocking, DynamicDisplayInformationProvider{
    int age = 0;

    public void act(World world){
        age++;
        spread(world, newObject());
    }
    abstract Object newObject();
     void spread(World world, Object newObject){  
        if(new Random().nextInt(100) >= 8) return; // 8% chance to spread
    Location current = world.getLocation(this);
    for (Location tile : world.getEmptySurroundingTiles(current)) {
        if(!world.containsNonBlocking(tile)){
            world.setTile(tile, newObject);                               
            return; // only spread to one tile                           
        }
    }
}
    
}

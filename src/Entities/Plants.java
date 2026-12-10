package Entities;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import java.util.Random;

public abstract class Plants extends Entities {

Plants(int maxAge) {
        super(maxAge);
    }
    @Override
    public void act(World world){
         if(!world.contains(this)){
        return;
    }
        super.act(world);
        if(!world.contains(this)) return;
        spread(world, newObject());
    }
    abstract Object newObject();
     void spread(World world, Object newObject){  
       if(new Random().nextInt(100) < 4) {
         Location current = world.getLocation(this);
    for (Location tile : world.getEmptySurroundingTiles(current)) {
        if(!world.containsNonBlocking(tile)){
            world.setTile(tile, newObject);                               
            return;                         
        }
    }
}
       }
   
    
}

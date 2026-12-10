package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

public class Fungi extends Plants {
  
    public Fungi(){
        super(10);
    }
  @Override 
  public void act(World world){
    incrementAge(world); 
    spread(world, newObject());
    die(world);
  }
    @Override
     void spread(World world, Object newObject){  
         Location current = world.getLocation(this);
         Set<Location> area = world.getSurroundingTiles(current, 5);
        List<Location> surrounding = new ArrayList<Location>(area);
    for (Location tile : surrounding) {
        Object o = world.getTile(tile);
        if(!(o instanceof Carcass || o instanceof SmallCarcass)){                              
            //do nothing                           
        } else if(o instanceof Carcass){
            world.delete(o);
            world.setTile(tile, new FungiCarcass());
            age = 0;
            return;
        } else {
            world.delete(o);
            world.setTile(tile, new SmallFungiCarcass());
            if(age < 7){
                age = 0;
            } else {
                age = age - 3;
            }
            return;
            
        }
    }
}
@Override 
Object newObject(){
    return this;
}

       
public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "fungi");

        }
}

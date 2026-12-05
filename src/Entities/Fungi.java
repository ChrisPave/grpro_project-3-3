package Entities;

import java.awt.Color;
import java.util.Random;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.World;

public class Fungi {
  
   int maxAge = Rabbit.maxAge();
    
    boolean spread(World world, int maxAge, int hunger){
         if(new Random().nextInt(100) < 8) {
         Location current = world.getLocation(this);
    for (Location tile : world.getEmptySurroundingTiles(current)) {
        if(!world.containsNonBlocking(tile) && world.isTileEmpty(tile)){
            world.setTile(tile, new Fungi());
            return true;                       
        } else if(!world.isTileEmpty(tile)){
            Object o = tile;
            if(o instanceof Rabbit){
                Object p =world.getTile(tile);
                int maxAge = Rabbit.maxAge(world);
                //world.setTile(tile, new FungiRabbit());
            } 
        }
    }
}

    }
public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "fungi");

        }
}

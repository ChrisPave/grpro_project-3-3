package helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import itumulator.world.Location;
import itumulator.world.World;

public class Eat {
    public static boolean eat(World world, Object actor, Class<?> food){
        Location current = world.getLocation(actor);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           Object o = world.getTile(loc);
           if(food.isInstance(o)){
            world.delete(o);
            return true;
           } 
           
        }
        return false;
    } 
    
}

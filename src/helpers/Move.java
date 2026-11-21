package helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import Entities.Rabbit;
import itumulator.world.Location;
import itumulator.world.World;

public class Move {
   public static void move(World world, Object actor, Location loc) {
       
    Set<Location> free = world.getEmptySurroundingTiles(loc);
    if (free.isEmpty()) return;                    // nowhere to go
    List<Location> options = new ArrayList<>(free);
    Location next = options.get(new Random().nextInt(options.size()));
    world.move(actor, next);
}
 public static void moveAccordingToEnergy(World world, Object actor, int energy, Location loc){
        if(energy > new Random().nextInt(energy)){
            move(world, actor, loc);
        }
   
    }
     public static void moveTowardsTarget(World world, Object mover, Object target){
        if(!world.isOnTile(mover) || !world.contains(target)){
            return;
        } 
            
            Location current = world.getLocation(mover);
            Location targetLocation = world.getLocation(target);
            if(current.equals(targetLocation)){
                return;
            } else if (!current.equals(target)) {
                Set<Location> freetiles = world.getEmptySurroundingTiles(current);
                int xDistance = Math.abs(current.getX() - targetLocation.getX());
                int yDistance = Math.abs(current.getY() - targetLocation.getY());
                int distance = Math.max(xDistance, yDistance);
                for(Location tile : freetiles){
                    int xDistanceToTarget = Math.abs(tile.getX() - targetLocation.getX());
                    int yDistanceToTarget = Math.abs(tile.getY() - targetLocation.getY());
                    int distanceToTarget = Math.max(xDistanceToTarget, yDistanceToTarget);
                    if(distanceToTarget < distance && world.isTileEmpty(tile)){
                        world.move(mover, tile);
                        break;
                    }
                }
    }

        }
        }


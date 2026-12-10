package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class RaccoonTest {
    @Test 
    public void doesJumpTest(){
        World world = new World(5);
        Location l = new Location(2,2);
        Location loc = new Location(4,2);
        Racoon racoon = new Racoon();
        Bear bear = new Bear();
        world.setTile(l, racoon);
        world.setTile(loc, bear);
        int startDistance = racoon.distance(l, loc);
        world.setNight();

        racoon.moveAccordingToEnergy(world, 100);
        int endDistance = racoon.distance(world.getLocation(racoon), world.getLocation(bear));
        
        assertTrue(world.contains(racoon));
        assertTrue(endDistance > startDistance);

    }
}

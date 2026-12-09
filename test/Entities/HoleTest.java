package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;


public class HoleTest {
    @RepeatedTest(1000)
    public void CanRabbitsBeOnHolesTest(){
        World world = new World(1);
        Location l = new Location(0,0);
        Rabbit r = new Rabbit();
        Hole h = new Hole(null);
        world.setTile(l, r);
        world.setTile(l,h);
        world.setDay();

        r.act(world);

        assertTrue(world.isOnTile(r));
    }
    @Test 
    public void canHolesBeDugByRabbits(){
        int dug = 0;
        for(int i = 0; i < 1000; i++){
            World world = new World(1);
            Location l = new Location(0,0);
            Rabbit r = new Rabbit();
            world.setTile(l, r);
            r.dig(world);
            if(world.getNonBlocking(l) instanceof Hole){
                dug++;
            }
            
        }
        assertTrue(dug>20 && 80 > dug);
    }
}

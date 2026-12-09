package Entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class GrassTest {
    @Test
    public void doesGrassSpredTest(){
        int spreads = 0;
    for (int i = 0; i < 1000; i++) {
        World world = new World(3);
        Grass grass = new Grass();
        world.setTile(new Location(1, 1), grass);
        grass.spread(world, new Grass());
        if (world.getEntities().size() == 2) {   
            spreads++;
        }
    }
  
    assertTrue(spreads > 20 && spreads < 80);
}
@Test 
public void GrassNonBlockingTest(){
    World world = new World(1);
    Location l = new Location(0,0);
    Grass grass = new Grass();
    Rabbit rabbit = new Rabbit();
    world.setTile(l, grass);
    world.setTile(l,rabbit);

    assertTrue(world.contains(rabbit)&&world.contains(grass));

}

}


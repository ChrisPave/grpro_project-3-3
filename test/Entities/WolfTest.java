package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class WolfTest {
    
@Test
public void wolfCanDie(){
Pack pack = new Pack();
World world = new World(3);
Wolf wolf = new Wolf(pack);
wolf.hunger = 0;

world.setTile(new Location(2,2), wolf);

wolf.act(world);
assertTrue(!world.contains(wolf));




}















}

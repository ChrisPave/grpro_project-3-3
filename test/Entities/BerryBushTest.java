package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class BerryBushTest{
    @Test 
    public void doBerriesGrowBackTooSoon(){
        World world = new World(1);
        Location l = new Location(0,0);
        Bush bush = new Bush();
        world.setTile(l, bush);
        bush.ageSinceLastBerry = 5;

        bush.act(world);
       
        Object o = world.getTile(l);
        assertTrue(o instanceof Bush);
        
    }
    @Test 
    public void doBerriesGrowBack(){
         World world = new World(1);
        Location l = new Location(0,0);
        Bush bush = new Bush();
        world.setTile(l, bush);
        bush.age=0;
        bush.ageSinceLastBerry=10;

        bush.changeBerries(world);
        Object o = world.getTile(l);
        assertTrue(o instanceof BerryBush);
    }
    @Test 
    public void doBerryBushesDropBerries(){
        World world = new World(1);
        Location l = new Location(0,0);
        BerryBush berry = new BerryBush();
        world.setTile(l, berry);
        berry.ageSinceLastBerry=9;

        berry.act(world);

        assertFalse(world.getTile(l) instanceof BerryBush);
        assertTrue(world.getTile(l)instanceof Bush);
    }
    @Test 
    public void doBushesDie(){
        World world = new World(1);
        Location l = new Location(0,0);
        Bush bush = new Bush();
        world.setTile(l, bush);
        bush.age=25;

        bush.act(world);

        assertFalse(world.getTile(l)instanceof Bush);
    }
}
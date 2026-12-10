package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;

public class FungiTest {
    @Test 
    public void fungiDiesInAbsenceOfCarcasses(){
        World world = new World(3);
        Fungi fungi = new Fungi();
        Location l = new Location(0,0);
        fungi.age=9;
        world.setTile(l, fungi);

        fungi.act(world);

        assertFalse(world.getTile(l) instanceof Fungi);
    }
    @Test 
    public void fungiSurvivesIfItSpreads(){
        World world = new World(3);
        Fungi fungi = new Fungi();
        Location l = new Location(0,0);
        Location loc = new Location(0,1);
        fungi.age=9;
        world.setTile(l, fungi);
        world.setTile(loc, new Carcass());

        fungi.act(world);

        assertTrue(world.getTile(l) instanceof Fungi);
    }
    @RepeatedTest(100) 
    public void fungiSpreadsToNearbyCarcasses(){
       
        World world = new World(3);
        Fungi fungi = new Fungi();
        Location l = new Location(0,0);
        Location loc = new Location(0,2);
        fungi.age=9;
        world.setTile(l, fungi);
        world.setTile(loc, new Carcass());

        fungi.act(world);

        assertTrue(world.getTile(loc) instanceof FungiCarcass);
    
    }

   
    
}

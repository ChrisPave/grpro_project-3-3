package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;

public class CarcassTest {
    @Test 
    public void CarcassDissapearsWhenEaten(){
        World world = new World(3);
        Location l = new Location(0,0);
        Location loc = new Location(0,1);
        Bear bear = new Bear();
        Carcass carcass = new Carcass();
        world.setTile(l, carcass);
        world.setTile(loc, bear);
        bear.hunger = 5;
        bear.home=loc;

        bear.eat(world, carcass);

        assertTrue(bear.hunger == 25);
        assertFalse(world.getTile(l) instanceof Carcass);

    }
    @Test 
    public void carcassDissapearsWhenOld(){
        World world = new World(1);
        Location loc = new Location(0,0);
        Carcass carcass = new Carcass();
        world.setTile(loc, carcass);
        carcass.age=9;

        carcass.act(world);

        assertFalse(world.getTile(loc) instanceof Carcass);
    }
    @Test 
    public void FungiCarcassLeavesFungiWhenDying(){
         World world = new World(1);
        Location loc = new Location(0,0);
        FungiCarcass carcass = new FungiCarcass();
        world.setTile(loc, carcass);
        carcass.age=3;

        carcass.act(world);

        assertTrue(world.getTile(loc) instanceof Fungi);
    }
    @Test 
   public void CarcassSurvivesLongerThanFungiCarcass(){
    World world = new World(2);
    Location loc = new Location(0,0);
    Location l = new Location(0,1);
    Carcass carcass = new Carcass();
    FungiCarcass fungiCarcass = new FungiCarcass();
    world.setTile(l, carcass);
    world.setTile(loc, fungiCarcass);
    carcass.age=3;
    fungiCarcass.age=3;

    carcass.act(world);
    fungiCarcass.act(world);

    assertTrue(world.getTile(l)instanceof Carcass);
    assertFalse(world.getTile(loc)instanceof FungiCarcass);
   }
}

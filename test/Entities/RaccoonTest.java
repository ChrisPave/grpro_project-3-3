package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class RaccoonTest {
    @Test 
    public void doesJumpTest(){
        World world = new World(5);
        Location l = new Location(2,2);
        Location loc = new Location(4,2);
        Raccoon raccoon = new Raccoon();
        Bear bear = new Bear();
        world.setTile(l, raccoon);
        world.setTile(loc, bear);
        int startDistance = raccoon.distance(l, loc);
        world.setNight();

        raccoon.moveAccordingToEnergy(world, 100);
        int endDistance = raccoon.distance(world.getLocation(raccoon), world.getLocation(bear));
        
        assertTrue(world.contains(raccoon));
        assertTrue(endDistance > startDistance);

    }
    @Test 
    public void raccoonMovesDuringNight(){
        World world = new World(3);
        world.setNight();
        Location l = new Location(1,1);
        Raccoon raccoon = new Raccoon();
        world.setTile(l, raccoon);

        raccoon.moveAccordingToEnergy(world, 100);

        assertFalse(world.getTile(l) instanceof Raccoon);
    }

    @Test void raccoonDoesNotMoveDuringDay(){
         World world = new World(3);
        world.setDay();
        Location l = new Location(1,1);
        Raccoon raccoon = new Raccoon();
        world.setTile(l, raccoon);

        raccoon.moveAccordingToEnergy(world, 100);

        assertTrue(world.getTile(l) instanceof Raccoon);

    }

    @RepeatedTest(1000)
    public void raccoonAlwaysMovesDuringNightWith100Energy(){
         World world = new World(3);
        world.setNight();
        Location l = new Location(1,1);
        Raccoon raccoon = new Raccoon();
        world.setTile(l, raccoon);

        raccoon.moveAccordingToEnergy(world, 100);

        assertFalse(world.getTile(l) instanceof Raccoon);
    }
     @RepeatedTest(1000)
    public void raccoonAlwaysNeverDuringNightWith0Energy(){
         World world = new World(3);
        world.setNight();
        Location l = new Location(1,1);
        Raccoon raccoon = new Raccoon();
        world.setTile(l, raccoon);

        raccoon.moveAccordingToEnergy(world, 0);

        assertTrue(world.getTile(l) instanceof Raccoon);
    }
    @Test 
    public void raccoonMovesTowardBushCloseToMorning(){
        World world = new World(5);
        world.setNight();
        for(int i = 0; i < 6; i++){
            world.step();
        }
        Bush bush = new Bush();
        Raccoon raccoon = new Raccoon();
        Location l = new Location(0,0);
        Location loc = new Location(3,0);
        world.setTile(l, raccoon);
        world.setTile(loc, bush);
        int startdistance = raccoon.distance(l, loc);

        raccoon.moveAccordingToEnergy(world, 100);
        int newDistance = raccoon.distance(world.getLocation(raccoon), loc);

        assertFalse(world.getTile(l) instanceof Raccoon);
        assertTrue(newDistance < startdistance);
    }
    @Test 
    public void raccoonHidesCloseToMorning(){
        World world = new World(5);
        world.setNight();
        for(int i = 0; i < 6; i++){
            world.step();
        }
        Bush bush = new Bush();
        Raccoon raccoon = new Raccoon();
        Location l = new Location(0,0);
        Location loc = new Location(2,0);
        world.setTile(l, raccoon);
        world.setTile(loc, bush);
       

        raccoon.moveAccordingToEnergy(world, 100);
        
       assertTrue(!world.isOnTile(raccoon));
    }
@Test
    public void raccoonDoesNotHideInEarlyNight(){
        World world = new World(5);
        world.setNight();
       
        Bush bush = new Bush();
        Raccoon raccoon = new Raccoon();
        Location l = new Location(0,0);
        Location loc = new Location(2,0);
        world.setTile(l, raccoon);
        world.setTile(loc, bush);
       
        raccoon.moveAccordingToEnergy(world, 100);
       

       
        assertTrue(world.isOnTile(raccoon));
    }

    @RepeatedTest (1000)
    public void raccoonEatsandGainsHunger(){
        World world = new World(3);
        world.setNight();
        Location l = new Location(0,1);
        Location loc = new Location(0,0);
        Raccoon raccoon = new Raccoon();
        Carcass carcass = new Carcass();
        world.setTile(l, raccoon);
        world.setTile(loc, carcass);
        raccoon.hunger=15;

        raccoon.act(world);

        assertFalse(raccoon.hunger <16);
        assertFalse(world.getTile(loc)instanceof Carcass);
        assertTrue(raccoon.hunger==34);
        assertTrue(!world.contains(carcass));
    }
    @Test 
    public void raccoonHuntsTest(){
        World world = new World(5);
        world.setNight();
        Location l = new Location(0,0);
        Location loc = new Location(0,3);
        Raccoon raccoon = new Raccoon();
        Carcass carcass = new Carcass();
        world.setTile(l, raccoon);
        world.setTile(loc, carcass);
        int startdistance=raccoon.distance(l, loc);

        raccoon.hunt(world, world.getSize()*world.getSize());
        int finalDistance = raccoon.distance(world.getLocation(raccoon), loc);


        
        assertTrue(startdistance > finalDistance);

    }

     @Test
public void doRaccoonsBreedTest(){
    int bred = 0;
    for (int i = 0; i < 1000; i++) {
        World world = new World(3);
        world.setNight();
        Raccoon raccoon = new Raccoon();
        Raccoon r2 = new Raccoon();
        world.setTile(new Location(0,0), raccoon);
        world.setTile(new Location(0,1), r2);
        raccoon.breed(world, raccoon.species(world));
        if (world.getEntities().size() == 3) { 
            bred++;
        }
    }
    assertTrue(bred > 100 && bred < 220);
}
  


@Test
public void raccoonHidesInABushThatDies(){
    // Arrange: en vaskebjørn ligger gemt i en gammel busk, om dagen
    World world = new World(3);
    Location bushTile = new Location(0,0);
    Location startTile = new Location(0,1);
    Bush bush = new Bush();
    Raccoon raccoon = new Raccoon();
    world.setTile(bushTile, bush);
    world.setTile(startTile, raccoon);
    raccoon.bushLocation = bushTile;
    world.remove(raccoon);
    bush.age = 27;

    // Tjek at opstillingen er rigtig
    assertTrue(world.isDay());
    assertTrue(world.contains(raccoon));
    assertFalse(world.isOnTile(raccoon));

    bush.act(world);
    assertFalse(world.contains(bush));
    assertTrue(world.isTileEmpty(bushTile));

    raccoon.act(world);

    assertTrue(world.contains(raccoon));
    assertTrue(world.isOnTile(raccoon));
    assertEquals(bushTile, world.getLocation(raccoon));
    assertNull(raccoon.bushLocation);
}

@Test
public void raccoonDiesAndLeavesACarcass(){
    World world = new World(3);
    Raccoon raccoon = new Raccoon();
    Location l = new Location (1,1);

    raccoon.age = 40;

    world.setTile(l,raccoon);

    raccoon.act(world);
    assertTrue(!world.contains(raccoon));
    assertTrue(world.getTile(l)instanceof SmallCarcass);
}
@Test
public void raccoonDiesAndLeavesASmallFungiCarcass(){
    World world = new World(3);
    Raccoon raccoon = new Raccoon();
    Location l = new Location (1,1);

    raccoon.age = 40;
    raccoon.fungi = true;
    world.setTile(l,raccoon);
    raccoon.act(world);

    assertTrue(!world.contains(raccoon));

    assertTrue(world.getTile(l)instanceof SmallFungiCarcass);
}



}

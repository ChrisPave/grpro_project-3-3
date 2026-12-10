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
    @Test 
    public void raccoonMovesDuringNight(){
        World world = new World(3);
        world.setNight();
        Location l = new Location(1,1);
        Racoon racoon = new Racoon();
        world.setTile(l, racoon);

        racoon.moveAccordingToEnergy(world, 100);

        assertFalse(world.getTile(l) instanceof Racoon);
    }

    @Test void raccoonDoesNotMoveDuringDay(){
         World world = new World(3);
        world.setDay();
        Location l = new Location(1,1);
        Racoon racoon = new Racoon();
        world.setTile(l, racoon);

        racoon.moveAccordingToEnergy(world, 100);

        assertTrue(world.getTile(l) instanceof Racoon);

    }

    @RepeatedTest(1000)
    public void raccoonAlwaysMovesDuringNightWith100Energy(){
         World world = new World(3);
        world.setNight();
        Location l = new Location(1,1);
        Racoon racoon = new Racoon();
        world.setTile(l, racoon);

        racoon.moveAccordingToEnergy(world, 100);

        assertFalse(world.getTile(l) instanceof Racoon);
    }
     @RepeatedTest(1000)
    public void raccoonAlwaysNeverDuringNightWith0Energy(){
         World world = new World(3);
        world.setNight();
        Location l = new Location(1,1);
        Racoon racoon = new Racoon();
        world.setTile(l, racoon);

        racoon.moveAccordingToEnergy(world, 0);

        assertTrue(world.getTile(l) instanceof Racoon);
    }
    @Test 
    public void raccoonMovesTowardBushCloseToMorning(){
        World world = new World(5);
        world.setNight();
        for(int i = 0; i < 6; i++){
            world.step();
        }
        Bush bush = new Bush();
        Racoon raccoon = new Racoon();
        Location l = new Location(0,0);
        Location loc = new Location(3,0);
        world.setTile(l, raccoon);
        world.setTile(loc, bush);
        int startdistance = raccoon.distance(l, loc);

        raccoon.moveAccordingToEnergy(world, 100);
        int newDistance = raccoon.distance(world.getLocation(raccoon), loc);

        assertFalse(world.getTile(l) instanceof Racoon);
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
        Racoon raccoon = new Racoon();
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
        Racoon raccoon = new Racoon();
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
        Racoon raccoon = new Racoon();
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
        Racoon raccoon = new Racoon();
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
        Racoon raccoon = new Racoon();
        Racoon r2 = new Racoon();
        Location l = new Location(0,0);
        Location loc = new Location(0,1);
        world.setTile(l, raccoon);
        world.setTile(loc, r2);
        raccoon.breed(world, r2);
        if (world.getEntities().size() == 2) {   
            bred++;
        }
    }
  
    assertTrue(bred > 120 && bred < 500);
}
@Test 
public void raccoonHidesInABushThatDies(){
    World world = new World(3);
    world.isNight();
    for(int i = 0; i<6; i++){
        world.step();
    }
    int x=0;
    Location l = new Location(0,0);
    Location loc=new Location(0,1);
    Bush bush = new Bush();
    Racoon raccoon = new Racoon();
    world.setTile(l, bush);
    world.setTile(loc, raccoon);
    bush.age=27;

    raccoon.bushLocation = l;
    raccoon.act(world);
    //raccoon.flee(world);
    bush.act(world);
    raccoon.act(world);
    

    assertTrue(world.getTile(l)instanceof Racoon);

}

@Test
public void racoonDiesAndLeavesACarcass(){
    World world = new World(3);
    Racoon racoon = new Racoon();
    Location l = new Location (1,1);

    racoon.age = 40;

    world.setTile(l,racoon);

    racoon.act(world);
    assertTrue(!world.contains(racoon));
    assertTrue(world.getTile(l)instanceof SmallCarcass);
}
@Test
public void racoonDiesAndLeavesASmallFungiCarcass(){
    World world = new World(3);
    Racoon racoon = new Racoon();
    Location l = new Location (1,1);

    racoon.age = 40;
    racoon.fungi = true;
    world.setTile(l,racoon);
    racoon.act(world);

    assertTrue(!world.contains(racoon));

    assertTrue(world.getTile(l)instanceof SmallFungiCarcass);
}



}

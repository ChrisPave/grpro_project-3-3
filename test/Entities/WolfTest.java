package Entities;
import org.junit.jupiter.api.Test;

import helpers.FreeBlockingTiles;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import helpers.ScannerHelper;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class WolfTest {
    
@Test
public void wolfCanDieFromHunger(){
Pack pack = new Pack();
World world = new World(3);
Wolf wolf = new Wolf(pack);
wolf.hunger = 0;

world.setTile(new Location(2,2), wolf);


wolf.act(world);
assertTrue(!world.contains(wolf));
assertTrue(!pack.getWolves().contains(wolf));
}
@Test
public void wolfGoesHuntingAndEatsRabbit(){
    Pack pack = new Pack();
    World world = new World(8);
    Wolf wolf = new Wolf(pack);
    Rabbit rabbit = new Rabbit();
    Location l = new Location(6,6);
    Location ll = new Location(0, 0);
    world.setTile(l, wolf);
    world.setTile(ll, rabbit);
    int before = wolf.distance(world.getLocation(wolf), world.getLocation(rabbit));

    for(int i = 0; i < 10; i++){
    if(!world.contains(rabbit)){
      break;                       
    }
    wolf.hunt(world, 0);   
    if(world.contains(rabbit)){
        int after = wolf.distance(world.getLocation(wolf), world.getLocation(rabbit));
        assertTrue(after < before); 
             before = after;
            }
        }
        assertFalse(world.contains(rabbit));
    }
@Test
public void wolfGoesHuntingAndEatsRaccoon(){
    Pack pack = new Pack();
    World world = new World(8);
    Wolf wolf = new Wolf(pack);
    Raccoon raccoon = new Raccoon();
    Location l = new Location(6,6);
    Location ll = new Location(0, 0);
    world.setTile(l, wolf);
    world.setTile(ll, raccoon);
    int before = wolf.distance(world.getLocation(wolf), world.getLocation(raccoon));

    for(int i = 0; i < 10; i++){
    if(!world.contains(raccoon)){
      break;                       
    }
    wolf.hunt(world, 0);   
    if(world.contains(raccoon)){
        int after = wolf.distance(world.getLocation(wolf), world.getLocation(raccoon));
        assertTrue(after < before); 
             before = after;
            }
        }
        assertFalse(world.contains(raccoon));
    }

    @Test
    public void wolfGoesHuntingFailsBecauseItsPackSizeIsTooSmallToHuntABear(){
        Pack pack = new Pack();
        World world = new World(8);
        Location l = new Location(0,0);
        Location ll = new Location(6, 6);
        Wolf wolf = new Wolf(pack);
        Bear bear = new Bear();
        world.setTile(l,wolf);
        world.setTile(ll, bear);
        
        

        int before = wolf.distance(world.getLocation(wolf), world.getLocation(bear));
        for(int i = 0; i < 10; i++){
            if(!world.contains(wolf)){
                break;
            }
            wolf.hunt(world, 0);
            int after = wolf.distance(world.getLocation(wolf), world.getLocation(bear));
            assertFalse(after < before);
        }
        assertTrue(world.contains(wolf));
    }
     @Test
    public void wolfPackAbove5GoesHuntingAndKillsBear(){
        Pack pack = new Pack();
        World world = new World(8);
        Location l = new Location(0,0);
        Location ll = new Location(5 , 6);
        Location lll = new Location(7 , 6);
        Location llll = new Location(7 , 7);
        Location lllll = new Location(6 , 7);
        Location llllll = new Location(6 , 5);
              
        Wolf wolf = new Wolf(pack);
        Wolf wolf1 = new Wolf(pack);
        Wolf wolf2 = new Wolf(pack);
        Wolf wolf3 = new Wolf(pack);
        Wolf wolf4 = new Wolf(pack);

        Bear bear = new Bear();

        world.setTile(ll,wolf);
        world.setTile(lll,wolf1);
        world.setTile(llll,wolf2);
        world.setTile(lllll,wolf3);
        world.setTile(llllll,wolf4);
        
        world.setTile(l, bear);
        
        int before = wolf.distance(world.getLocation(wolf), world.getLocation(bear));
        for(int i = 0; i < 10; i++){
            if(!world.contains(bear)){
                break;
            }
            wolf.hunt(world, 0);
            if(world.contains(bear)){
            
            int after = wolf.distance(world.getLocation(wolf), world.getLocation(bear));
            assertTrue(after < before);
        }
    }
        assertTrue(!world.contains(bear));
    }
    @Test
    public void wolfKillsTargetAndLeavesCarcass(){
        World world = new World(2);
        Pack pack = new Pack();
        Wolf a = new Wolf(pack);
        Rabbit rabbit = new Rabbit();
        Location l = new Location(1,1);
        Location ll = new Location(0,0);
        world.setTile(l, a);
        world.setTile(ll, rabbit);

        a.eat(world, rabbit);

        assertFalse(world.contains(rabbit));
    }
    @Test
    public void wolfEatsCarcassAndAllWolfsInPackGetsFed(){
        World world = new World(3);
        Pack pack = new Pack();
        Wolf a = new Wolf(pack);
        Wolf b = new Wolf(pack);
        Wolf c = new Wolf(pack);
        
        b.hunger = 10;
        c.hunger = 30;

        Carcass car = new Carcass();
        Location l = new Location(2,1);
        Location ll = new Location(1, 2);
        Location lll = new Location(2,2);
        Location llll = new Location(1,1);

        world.setTile(l,a);
        world.setTile(ll,b);
        world.setTile(lll, c);
        world.setTile(llll,car);

        a.eat(world, car);
        assertFalse(world.contains(car));
        assertEquals(30, b.hunger);
        assertEquals(35, c.hunger);
    }
    @Test
    public void wolfPackGoesInDenAtNightWithADen(){
        World world = new World(3);
        Pack pack = new Pack();
        Wolf a = new Wolf(pack);
        Wolf b = new Wolf(pack);

        WolfDen den = new WolfDen(pack);
        Location l = new Location(1,1);
        Location ll = new Location(0,0);
        Location lll = new Location(2, 2);
        world.setTile(l, den);
        world.setTile(ll, a);
        world.setTile(lll, b);
        pack.setDen(den);
        world.setNight();

        a.enterDen(world);
        b.enterDen(world);


        assertTrue(!world.isOnTile(a));
        assertTrue(!world.isOnTile(b));
        assertFalse(!world.contains(a) && !world.contains(b));
    }
    @Test
    public void wolfPackGoesInDenAtNightWithoutADen(){
        World world = new World(3);
        Pack pack = new Pack();
        Wolf a = new Wolf(pack);
        Wolf b = new Wolf(pack);
        Location l = new Location(0,0);
        Location ll = new Location(1, 1);
        world.setTile(l, a);
        world.setTile(ll, b);

        world.setNight();

        a.moveAccordingToEnergy(world, 100);
        b.moveAccordingToEnergy(world, 100);
       
        int s = 0;
        
        Location current = world.getLocation(a);
        Set<Location> surroundings = world.getSurroundingTiles(current);
        surroundings.add(l);
            for(Location loc : surroundings){
            Object o = world.getTile(loc);

            if(o instanceof WolfDen){
                s++;
            }
        }
            assertNotNull(pack.getDen());
            assertTrue(world.contains(pack.getDen()));
    }

    @Test
    public void wolfBreeds(){
        World world = new World(3);
        Pack pack = new Pack();
        Wolf a = new Wolf(pack);
        Wolf b = new Wolf(pack);
        WolfDen den = new WolfDen(pack);
        Location l = new Location(1,1);
        Location ll = new Location(0,0);
        Location lll = new Location(2, 2);
        world.setTile(l, den);
        world.setTile(ll, a);
        world.setTile(lll, b);
        pack.setDen(den);
        world.setNight();
        
        a.enterDen(world);
        b.enterDen(world);
        int babies = 0;
        for(int i = 0; i < 200; i++){
            if(a.breed(world, b.species(world))){
            babies++;
        }
        }
        assertTrue(babies > 0 && babies < 20);
    }
    @Test
    public void wolfpackGoesToLeader(){
        World world = new World(8);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(pack);
        Wolf wolf1 = new Wolf(pack);
        Wolf wolf2 = new Wolf(pack);

        Location l = new Location(7,7);
        Location ll = new Location(0,1);
        Location lll = new Location(1,0);

        world.setTile(l, wolf);
        world.setTile(ll, wolf1);
        world.setTile(lll, wolf2);

        int before1 = wolf1.distance(world.getLocation(wolf1), world.getLocation(wolf)); 
        int before2 = wolf2.distance(world.getLocation(wolf2), world.getLocation(wolf));


        assertFalse(wolf.isPackTogether(world));
       for(int i = 0; i < 10; i++){
            if(wolf.isPackTogether(world)){
                break;                                
            }
            wolf1.moveAccordingToEnergy(world, 100);
            wolf2.moveAccordingToEnergy(world, 100);

            int after1 = wolf1.distance(world.getLocation(wolf1), world.getLocation(wolf));
            int after2 = wolf2.distance(world.getLocation(wolf2), world.getLocation(wolf));
                assertTrue(after1 < before1);             
                assertTrue(after2 < before2);
                before1 = after1;
                before2 = after2;
        }

        assertTrue(wolf.isPackTogether(world));                  
        assertEquals(new Location(7,7), world.getLocation(wolf)); 
    }

    @Test
    public void wolfFightsWolfFromOtherPack(){
        World world = new World(2);
        Pack a = new Pack();
        Pack b = new Pack();
        Wolf aa = new Wolf(a);
        Wolf  bb = new Wolf(b);

        world.setTile(new Location(1,1),aa);
        world.setTile(new Location(0,0), bb);

        aa.wolfFight(world);
        
        Location current = world.getLocation(aa);
        Set<Location> surrounding = world.getSurroundingTiles(current);
        surrounding.add(world.getLocation(aa));
        int wolvesInWorld = 0;
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
            if(o instanceof Wolf){
                wolvesInWorld++;
            }

        }
        assertEquals(1, wolvesInWorld);
    }

    @Test
    public void WolfDiesAndBecomesACarcass(){
        World world = new World(3);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(pack);
        Location l = new Location(1,1);
       
        wolf.age=45;
        world.setTile(l,wolf);
        wolf.die(world, wolf);

        assertTrue(!world.contains(wolf));
        assertTrue(world.getTile(l) instanceof Carcass);
    }
    @Test
    public void WolfDiesAndBecomesAFungiCarcass(){
        World world = new World(3);
        Pack pack = new Pack();
        Wolf wolf = new Wolf(pack);
        Location l = new Location(1,1);
       wolf.fungi = true;
        wolf.age=45;
        world.setTile(l,wolf);
        wolf.die(world, wolf);

        assertTrue(!world.contains(wolf));
        assertTrue(world.getTile(l) instanceof FungiCarcass);


    }
    @Test
    public void twoFungiWolvesBreedAndGetANewFungiPup(){

        World world = new World(3);
        Pack pack = new Pack();
        FungiWolf a = new FungiWolf(pack);
        FungiWolf b = new FungiWolf(pack);
        world.setTile(new Location(0,0), a);
        world.setTile(new Location(1,0), b);
        world.remove(a);  
        world.remove(b);
        world.setNight();

        boolean bred = false;
        for(int i = 0; i < 200 && !bred; i++){
            bred = a.breed(world, a.species(world));
        }
        assertTrue(bred);

        Object newWolf = null;
        for(Object o : world.getEntities().keySet()){
            if(o != a && o != b){
                newWolf = o;
            }
        }
        assertNotNull(newWolf);
        assertTrue(newWolf instanceof FungiWolf);
        assertEquals(3, world.getEntities().size());
    }
    
    
       @Test
    public void wolvesFromSameLineAreInSamePack(){
        World world = new World(10);
        ArrayList<Integer> wolfLines = new ArrayList<>();
        wolfLines.add(3);
        wolfLines.add(2);
        ArrayList<Pack> packs = new ArrayList<>();

        
        for(int amount : wolfLines){
            Pack pack = new Pack();
            packs.add(pack);
            for(int i = 0; i < amount; i++){
                Location l = FreeBlockingTiles.randomBlockingTile(world);
                world.setTile(l, new Wolf(pack));
            }
        }

        
        int wolvesInPack1 = 0;
        int wolvesInPack2 = 0;
        for(Object o : world.getEntities().keySet()){
            if(o instanceof Wolf){
                Wolf wolf = (Wolf) o;
                if(wolf.pack == packs.get(0)){
                    wolvesInPack1++;
                } else if(wolf.pack == packs.get(1)){
                    wolvesInPack2++;
                }
            }
        }

        assertEquals(3, wolvesInPack1);
        assertEquals(2, wolvesInPack2);
        assertNotSame(packs.get(0), packs.get(1));
    }
}
      
       


    


















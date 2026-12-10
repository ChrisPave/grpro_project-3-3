
import org.junit.jupiter.api.Test;

import Entities.Bear;
import Entities.FungiCarcass;
import Entities.Grass;
import Entities.Hole;
import Entities.Pack;
import Entities.Rabbit;
import Entities.Wolf;
import helpers.FreeBlockingTiles;
import helpers.FreeNonBlockingTiles;
import helpers.ScannerHelper;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import itumulator.world.World;
import itumulator.world.Location;

public class ScannerTest {
    @Test 
    public void tooManyEntitiesTestOneKind(){
        //Insert too many entities from one input
        int size = 3;
        World world = new World(size);
        int amountOfRabbits = 10;
         for(int i = 0; i < amountOfRabbits; i++){
        if(amountOfRabbits>size *size){
            throw new IllegalArgumentException("Too many rabbits for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(world);
            if(l!=null){
                world.setTile(l, new Rabbit());
            }
            }
             assertEquals(9, world.getEntities().size());


    }

    private Location placeOneGrass(int size) {
        World world = new World(size);
        Location l = FreeNonBlockingTiles.randomNonBlockingTile(world);
        world.setTile(l, new Grass());
        return world.getLocation(world.getTile(l));
    }
    

@Test
    public void placementIsNotAlwaysTheSameTileGrass() {
        // 200 placements in a 10x10 world. With random placement about 86 of the
        // 100 tiles get used. A fixed placement would use 1 tile.
        Set<Location> used = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            used.add(placeOneGrass(10));
        }
        assertTrue(used.size() > 50);
}

private Location placeOneRabbit(int size) {
        World world = new World(size);
        Location l = FreeBlockingTiles.randomBlockingTile(world);
        world.setTile(l, new Rabbit());
        return world.getLocation(world.getTile(l));
    }
    

@Test
    public void placementIsNotAlwaysTheSameTileRabbit() {
        // 200 placements in a 10x10 world. With random placement about 86 of the
        // 100 tiles get used. A fixed placement would use 1 tile.
        Set<Location> used = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            used.add(placeOneRabbit(10));
        }
        assertTrue(used.size() > 50);
}


private Location placeOneWolf(int size) {
        World world = new World(size);
        Pack pack = new Pack();  
        Location l = FreeBlockingTiles.randomBlockingTile(world);
        world.setTile(l, new Wolf(pack));
        return world.getLocation(world.getTile(l));
    }
    

@Test
    public void placementIsNotAlwaysTheSameTileWolf() {
        // 200 placements in a 10x10 world. With random placement about 86 of the
        // 100 tiles get used. A fixed placement would use 1 tile.
        Set<Location> used = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            used.add(placeOneWolf(10));
        }
        assertTrue(used.size() > 50);
}

private Location placeOneHole(int size) {
        World world = new World(size);
        Location l = FreeNonBlockingTiles.randomNonBlockingTile(world);
        world.setTile(l, new Hole(null));
        return world.getLocation(world.getTile(l));
    }
    

@Test
    public void placementIsNotAlwaysTheSameTileHole() {
        // 200 placements in a 10x10 world. With random placement about 86 of the
        // 100 tiles get used. A fixed placement would use 1 tile.
        Set<Location> used = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            used.add(placeOneHole(10));
        }
        assertTrue(used.size() > 50);
}

private Location placeOneBear(int size) {
        World world = new World(size);
        Location l = FreeBlockingTiles.randomBlockingTile(world);
        world.setTile(l, new Bear());
        return world.getLocation(world.getTile(l));
    }
    

@Test
    public void placementIsNotAlwaysTheSameTileBear() {
        // 200 placements in a 10x10 world. With random placement about 86 of the
        // 100 tiles get used. A fixed placement would use 1 tile.
        Set<Location> used = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            used.add(placeOneBear(10));
        }
        assertTrue(used.size() > 50);
}
@Test 
public void BearCanBePlacedOnSetTileTest(){
    World world = new World(10);
    ArrayList<Location> bearLocation = new ArrayList<Location>();
    Location l = new Location (8,3);
    bearLocation.add(l);
    for(Location loc : bearLocation){
      world.setTile(loc, new Bear());
    }
    Object o = world.getTile(l);
    assertTrue(o instanceof Bear);
}
@Test 
public void carcassesCanBeLoadedWithFungi(){
    World world = new World(1);
    Location loc = new Location(0,0);
    int amountOfFungusCarcasses =1;
     for(int i = 0; i < amountOfFungusCarcasses; i++){
        if(amountOfFungusCarcasses>world.getSize() *world.getSize()){
            throw new IllegalArgumentException("Too many carcasses for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(world);
            if(l!=null){
                world.setTile(l, new FungiCarcass());
            }
            }
          
            assertTrue( world.getTile(loc) instanceof FungiCarcass);
}

}



import org.junit.jupiter.api.Test;

import Entities.Rabbit;
import helpers.FreeBlockingTiles;

import static org.junit.jupiter.api.Assertions.*;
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
}

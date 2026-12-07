package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import itumulator.world.World;
import itumulator.world.Location;
public class RabbitTest {


// all tests for the Rabbit class are implemented here.

    //rabbit eats grass on 5 hunger.
    @Test

    public void rabbitEat() {
        // Arrange: stil situationen op
        World world = new World(3);
        Location l = new Location(1, 1);
        Rabbit rabbit = new Rabbit();
        Grass grass = new Grass();
        world.setTile(l, rabbit);
        world.setTile(l, grass);
        rabbit.hunger = 5;

        
        rabbit.eat(world, grass);
        //assumption
        assertEquals(15, rabbit.hunger);
        assertFalse(world.contains(grass));
    }
    @Test 
    public void rabbitDieOfHunger() {
        World world = new World(3);
        Location l = new Location(1, 1);
        Rabbit rabbit = new Rabbit();
        world.setTile(l, rabbit);
        rabbit.hunger = 0;


        rabbit.die(world, rabbit);

        assertTrue(world.getTile(l) instanceof SmallCarcass);
        assertFalse(world.contains(rabbit));
        
    }
    @Test 
    public void rabbitDieOfOldAge() {
        World world = new World(3);
        Location l = new Location(1, 1);
        Rabbit rabbit = new Rabbit();
        world.setTile(l, rabbit);
        rabbit.age = 35;


        rabbit.die(world, rabbit);

        assertTrue(world.getTile(l) instanceof SmallCarcass);
        assertFalse(world.contains(rabbit));
}
}


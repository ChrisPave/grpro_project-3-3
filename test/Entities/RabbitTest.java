package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class RabbitTest {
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

    @Test
    public void rabbitBecomesFungiRabbitCarcass(){
        World world = new World (3);
        Location l = new Location(1,1);
        FungiRabbit fungiRabbit = new FungiRabbit();
        world.setTile(l, fungiRabbit);
        fungiRabbit.age = 35;

        fungiRabbit.die(world, fungiRabbit);

        assertTrue(world.getTile(l) instanceof SmallFungiCarcass);
        assertFalse(world.contains(fungiRabbit)|| world.getTile(l) instanceof SmallCarcass);
}

    @Test
    public void rabbitHidesInHole(){
        World world = new World(3);
        Location l = new Location(1,1);
        Location ll = new Location(1,2);
        Rabbit rabbit = new Rabbit();
        Hole hole = new Hole(rabbit);
        world.setTile(l, rabbit);
        world.setTile(ll, hole);
        world.setNight();
        rabbit.flee(world);

        assertTrue(world.contains(rabbit));
        assertFalse(world.isOnTile(rabbit));
    }
    @Test
    public void rabbitReapersFromHole(){
        World world = new World(3);
        Location l = new Location( 1,1);
        Rabbit rabbit = new Rabbit();
        Hole hole = new Hole(rabbit);
        
        world.setTile(l, rabbit);
        world.setTile(l, hole);
        
        rabbit.myHole = hole;
        world.remove(rabbit);
        world.setDay();


        rabbit.reappear(world);

        assertTrue(world.contains(rabbit));
        assertTrue(world.isOnTile(rabbit));   
        assertEquals(l, world.getLocation(rabbit)); 

    }
    
    @Test
    public void rabbitMovesAccordingToEnergy(){
        World world = new World(3);
        Location l = new Location(1,1);
        Rabbit rabbit = new Rabbit();
        world.setTile(l, rabbit);
        
        


        rabbit.moveAccordingToEnergy(world, 0);

        assertTrue(world.getLocation(rabbit)==l);

    }
    @Test
    public  boolean rabbitMovesDuringDay(int energy){
        World world = new World(3);
        Location l = new Location ( 1, 1 );
        Rabbit rabbit = new Rabbit();
        world.setTile(l, rabbit);

        rabbit.moveAccordingToEnergy(world, energy);
        return !world.getLocation(rabbit).equals(l);
    }
    @RepeatedTest(1000)
    public void doesRabbitMoveWith0Energy(){
        assertFalse(rabbitMovesDuringDay(0));

    }
    @RepeatedTest(1000)
    public void doesRabbitMoveWith100Energy(){
    assertTrue(rabbitMovesDuringDay(100));
    }
    @Test
    public  void rabbitMovesDuringNightWithoutHole(){
        World world = new World(3);
        Location l = new Location (1, 1);
        Rabbit rabbit = new Rabbit();
        world.setTile(l, rabbit);
        world.setNight();
        rabbit.moveAccordingToEnergy(world, 100);

        assertTrue(world.getLocation(rabbit) == l);
        
    }
    @Test
    public void rabbitMovesDuringNightWithHole(){
        World world = new World(6);
        Location l = new Location(1,1);
        Location ll = new Location(5, 5);
        Rabbit rabbit = new Rabbit();
        Hole hole = new Hole(rabbit);
        world.setTile(l, rabbit);
        world.setTile(ll, hole);
        rabbit.myHole = hole;
        world.setNight();
        int beforeMove = rabbit.distance(world.getLocation(rabbit), world.getLocation(hole));
        
        rabbit.moveAccordingToEnergy(world, 100);
        int afterMove = rabbit.distance(world.getLocation(rabbit), world.getLocation(hole));

        assertTrue(!world.getLocation(rabbit).equals(l));
        assertFalse(beforeMove < afterMove);
    }
    
    @Test
    public void energiDeterminedByAge(){
        World world = new World(3);
        Location l = new Location (2,2);
        Rabbit rabbit = new Rabbit();
        rabbit.age = 0;
        rabbit.energy = 100;

        rabbit.incrementAge();


    }
    incrementAge






    }
  




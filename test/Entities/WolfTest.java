package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    Racoon racoon = new Racoon();
    Location l = new Location(6,6);
    Location ll = new Location(0, 0);
    world.setTile(l, wolf);
    world.setTile(ll, racoon);
    int before = wolf.distance(world.getLocation(wolf), world.getLocation(racoon));

    for(int i = 0; i < 10; i++){
    if(!world.contains(racoon)){
      break;                       
    }
    wolf.hunt(world, 0);   
    if(world.contains(racoon)){
        int after = wolf.distance(world.getLocation(wolf), world.getLocation(racoon));
        assertTrue(after < before); 
             before = after;
            }
        }
        assertFalse(world.contains(racoon));
    }


}

















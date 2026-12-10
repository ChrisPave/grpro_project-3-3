package Entities;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;

import itumulator.world.World;
import itumulator.world.Location;
public class BearTest {
  
        @RepeatedTest(100)
public void bearEatCarcass() {
    // Arrange
    World world = new World(3);
    Bear bear = new Bear();
    Carcass carcass = new Carcass();
    world.setTile(new Location(1, 1), bear);
    world.setTile(new Location(1, 2), carcass); // next to the bear
    bear.hunger = 5;

    // Act
    //bear.eat(world, carcass);
    bear.act(world);

    // Assert
    assertEquals(24, bear.hunger);
    assertFalse(world.contains(carcass));
}
@Test
public void bearEatSmallCarcass() {
    // Arrange
    World world = new World(3);
    Bear bear = new Bear();
    Carcass carcass = new SmallCarcass();
    world.setTile(new Location(1, 1), bear);
    world.setTile(new Location(1, 2), carcass); // next to the bear
    bear.hunger = 5;

    // Act
    bear.eat(world, carcass);

    // Assert
    assertEquals(15, bear.hunger);
    assertFalse(world.contains(carcass));
}
@Test
public void bearEatBerry() {
    // Arrange
    World world = new World(3);
    Bear bear = new Bear();
  BerryBush berry= new BerryBush();
    world.setTile(new Location(1, 1), bear);
    world.setTile(new Location(1, 2), berry); // next to the bear
    bear.hunger = 5;

    // Act
    bear.eat(world, berry);

    // Assert
    assertEquals(10, bear.hunger);
    assertFalse(world.contains(berry));
}
    @Test 
    public void bearDieOfHunger() {
        World world = new World(3);
        Location l = new Location(1, 1);
        Bear bear = new Bear();
        world.setTile(l, bear);
        bear.hunger = 0;



        bear.die(world, bear);

        assertTrue(world.getTile(l) instanceof Carcass);
        assertFalse(world.contains(bear));
        
    }
    @Test 
    public void bearBecomesFungiBearLargeCarcass(){
        World world = new World(3);
        Location l = new Location(1,1);
        Location ll = new Location(1,2);
        Bear bear = new Bear();
        FungiCarcass carcass = new FungiCarcass();
        world.setTile(l, bear);
        world.setTile(ll, carcass);

        bear.eat(world, carcass);

        assertTrue(world.getTile(l) instanceof FungiBear);
        assertFalse(world.contains(bear));
    }

    @Test 
    public void bearBecomesFungiBearSmallCarcass(){
        World world = new World(3);
        Location l = new Location(1,1);
        Location ll = new Location(1,2);
        Bear bear = new Bear();
        SmallFungiCarcass carcass = new SmallFungiCarcass();
        world.setTile(l, bear);
        world.setTile(ll, carcass);

        bear.eat(world, carcass);
        
        assertTrue(world.getTile(l) instanceof FungiBear);
        assertFalse(world.contains(bear));
    }
   

   

    
    private boolean bearMoves(int energy){
        World world = new World(3);
        Location l = new Location(1,1);
        Bear bear = new Bear();
        world.setTile(l, bear);
        bear.home = l;
        bear.moveAccordingToEnergy(world, energy);
        return !world.getLocation(bear).equals(l);

    }
    @RepeatedTest(1000)
    //Rykker bjørnen sig med 0 energi?
    public void bearNeverMovesWithZeroEnergy(){
        assertFalse(bearMoves(0));
    }
    @RepeatedTest(1000)
    //Rykker bjørnen sig med 100 energi?
    public void bearAlwaysMovesWithHundredEnergy(){
        assertTrue(bearMoves(100));
    }
    @Test 
    public void bearNoFreeTilesMove(){
        //Tests if the bear moves, and if the program crashes, when there is no free tiles
        World world = new World(2);
        Location x = new Location(0, 0);
        Location y = new Location(0,1);
        Location z = new Location(1,0);
        Location l = new Location(1,1);
        Bear bear = new Bear();
        Bear bear2 = new Bear();
        Bear bear3 = new Bear();
        Bear bear4 = new Bear();
        bear.home = x;
        world.setTile(x, bear);
        world.setTile(y, bear2);
        world.setTile(z, bear3);
        world.setTile(l, bear4);

        bear.moveAccordingToEnergy(world, 100);

        assertTrue(world.getLocation(bear).equals(x));

    }

    @Test 
    public void doesBearMoveOutSideOfTerretory(){
        World world = new World(5);
        Bear bear = new Bear();
        
        Location l = new Location(1,1);
        world.setTile(l, bear);
        bear.home = l;
        for(int i = 0; i<100; i++){
            bear.moveAccordingToEnergy(world, 100);
        }
        assertTrue(bear.distance(bear.home, world.getLocation(bear)) < 2);
    }

    @Test 
    public void isBearPlacementHomeTest(){
        World world = new World(3);
        Bear bear = new Bear();
        Location l = new Location(1,1);
        world.setTile(l, bear);
        for(int i = 0; i < 100; i++){
            bear.act(world);

        }
       
        assertTrue(bear.home == l);
    }

  


    @Test 
    public void bearBreedTest(){
        //Tests the breed method
        World world = new World(3);
        Location l = new Location(1,1);
        Location loc = new Location(1,2);
        Bear bear = new Bear();
        Bear bear2 = new Bear();
        bear.age = 20;
        bear.mateRecently=10;
        world.setTile(l, bear);
        world.setTile(loc, bear2);

        bear.breed(world, bear2);

       assertEquals(3, world.getEntities().size());

    }
    @Test 
    public void bearBreedTestFullWorld(){
        //Test how many entities are in the world, when a bear calls breed in a full world
         World world = new World(2);
        Location x = new Location(0, 0);
        Location y = new Location(0,1);
        Location z = new Location(1,0);
        Location l = new Location(1,1);
        Bear bear = new Bear();
        Bear bear2 = new Bear();
        Bear bear3 = new Bear();
        Bear bear4 = new Bear();
        bear.age=20;
        bear.mateRecently=10;

        world.setTile(x, bear);
        world.setTile(y, bear2);
        world.setTile(z, bear3);
        world.setTile(l, bear4);

        bear.breed(world, bear4);

       assertEquals(4, world.getEntities().size());


    }
    @Test
    public void bearKillBear(){
        World world = new World(3);
        Location l = new Location(1,1);
        Location loc = new Location(1,2);
        Bear x = new Bear();
        Bear y = new Bear();
        world.setTile(l, x);
        world.setTile(loc, y);
        x.age = 10;

        x.killBear(world);

        assertFalse(world.getTile(loc) instanceof Bear);
    }
    @Test 
    public void bearLeavesCarcassWhenKilled(){
         World world = new World(3);
        Location l = new Location(1,1);
        Location loc = new Location(1,2);
        Bear x = new Bear();
        Bear y = new Bear();
        world.setTile(l, x);
        world.setTile(loc, y);
        x.age = 10;

        x.killBear(world);

        assertTrue(world.getTile(loc) instanceof Carcass);

    }

    @Test 
    public void fungiBearLeavesFungiCarcassWhenKilled(){
         World world = new World(3);
        Location l = new Location(1,1);
        Location loc = new Location(1,2);
        Bear x = new Bear();
        Bear y = new FungiBear();
        world.setTile(l, x);
        world.setTile(loc, y);
        x.age = 10;

        x.killBear(world);

        assertTrue(world.getTile(loc) instanceof FungiCarcass);
    }
   

    @Test 
    public void doesBearHuntTest(){
        World world = new World(5);
        world.setDay();
        Bear bear = new Bear();
        bear.energy=100;
        FungiRabbit r = new FungiRabbit();
        Location bl = new Location(1,1);
        Location rl = new Location(1,3);
        world.setTile(bl, bear);
        world.setTile(rl, r);
        int currentDistance = bear.distance(bl, rl);
        bear.home=bl;

        bear.hunt(world, 2);
        Location newBearLocation = world.getLocation(bear);

        assertTrue(bear.distance(newBearLocation, rl) < currentDistance);


    }
    @Test 
    public void bearLeavesCarcassWhenDying(){
        World world = new World(1);
        Location l = new Location(0,0);
        Bear bear = new Bear();
        world.setTile(l, bear);
        bear.hunger=0;

        bear.act(world);
        Object o = world.getTile(l);
        assertTrue(o instanceof Carcass);
    }
    @Test public void fungiBearLeavesFungiCarcassWhenDying(){
         World world = new World(1);
        Location l = new Location(0,0);
        Bear bear = new FungiBear();
        world.setTile(l, bear);
        bear.hunger=0;

        bear.act(world);
        Object o = world.getTile(l);

        assertTrue(o instanceof FungiCarcass);
    }
    @Test
    public void twoFungiBearsBreedAndMakeANewFungiBear(){
        World world = new World(5);
        Location l = new Location(2,2);
        Location ll = new Location(2,3);
        Location lll = new Location(3,3);
        FungiBear a = new FungiBear();
        FungiBear b = new FungiBear();
        
        a.home=l;
        b.home=l;
        a.mateRecently = 5;
        b.mateRecently = 5;
        a.age = 16;
        b.age = 16;
        world.setTile(ll, a);
        world.setTile(lll, b);
        boolean bred = false;
        for(int i = 0; i < 200 && !bred; i++){
            bred = a.breed(world, a.species(world));
        }
        assertTrue(bred);

        Object newFungiBear = null;
        for(Object o : world.getEntities().keySet()){
            if(o != a && o != b){
                newFungiBear = o;
            }
        }
        assertNotNull(newFungiBear);
        assertTrue(newFungiBear instanceof FungiBear);
        assertEquals(3, world.getEntities().size());
    }




    }






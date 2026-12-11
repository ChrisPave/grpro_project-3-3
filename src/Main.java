import java.awt.Color;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import helpers.FreeNonBlockingTiles;
import helpers.FreeBlockingTiles;
import helpers.ScannerHelper;
import Entities.Grass;
import Entities.Hole;
import Entities.Rabbit;
import Entities.Raccoon;
import Entities.Wolf;
import Entities.Pack;
import itumulator.executable.DisplayInformation;
import itumulator.executable.Program;
import itumulator.world.Location;
import itumulator.world.World;
import Entities.Bear;
import Entities.BerryBush;
import Entities.Carcass;
import Entities.Carcasses;
import Entities.FungiCarcass;
import Entities.FungiRabbit;
import Entities.FungiRaccoon;
import Entities.FungiWolf;

/**
 * Starter simulationen. Programmet læser en inputfil, opretter verden og
 * placerer dyr, planter og ådsler på tilfældige ledige felter.
 */
public class Main {
    //Remember to test the code b4 handing in assignment!!!!

    /**
     * Læser inputfilen, opretter verden i den angivne størrelse, placerer alle
     * objekter og viser simulationen.
     *
     * @param args bruges ikke
     * @throws FileNotFoundException hvis inputfilen ikke findes
     */
    public static void main(String[] args)throws FileNotFoundException {
   //Uses the ScannerHelper helper class, to read the files, and insert
   //The right amount of enteties, and set the world size
    ScannerHelper input = new ScannerHelper("data/tf4-4a.txt");
    int size = input.size();
    int amountOfRabbits = input.amountOf("rabbit");
    ArrayList<Integer> wolfLines = input.amountsOf("wolf");
    int amountOfHoles   = input.amountOf("burrow");
    int amountOfGrass   = input.amountOf("grass");
    int amountOfBears = input.amountOf("bear");
    int amountOfBerryBushes = input.amountOf("berry");
    int amountOfCarcasses = input.amountOf("carcass");
    int amountOfFungusCarcasses = input.amountOfFungi("carcass fungi");
    ArrayList<Integer> fungiwolfLines = input.amountsOfF("cordyceps wolf");
    int amountOfFungiRabbits = input.amountOfFungi("cordyceps rabbit");
    int amountOfRaccoons = input.amountOf("raccoon");
    int amountOfFungiRaccoons = input.amountOfFungi("cordyceps raccoon");
    ArrayList<Location> bearLocation = input.locationOf("bear");
        //Parameters for the simulation
       
        
        
        int delay = 1000;
        int display_size = 800;
        Program p = new Program(size, delay, display_size);

        World w = p.getWorld();
        if(amountOfBears>0 && bearLocation.size() > 0){
                for(int i = 0; i < amountOfBears; i++){
                if(amountOfBears>size*size){
            throw new IllegalArgumentException("Too many bears for this size");

                }
                Location l = FreeBlockingTiles.randomBlockingTile(w);
                w.setTile(l, new Bear());
                
            }
            for(Location loc : bearLocation){
                    w.setTile(loc, new Bear());
                }
        } else if(amountOfBears == 0 && bearLocation.size() > 0){
            for(Location loc : bearLocation){
                    w.setTile(loc, new Bear());
                }
        } else if(amountOfBears > 0 && bearLocation.size() == 0){
             for(int i = 0; i < amountOfBears; i++){
                if(amountOfBears>size*size){
            throw new IllegalArgumentException("Too many bears for this size");

                }
                Location l = FreeBlockingTiles.randomBlockingTile(w);
                w.setTile(l, new Bear());
                
            }
        }
        for(int i = 0; i < amountOfFungusCarcasses; i++){
        if(amountOfFungusCarcasses>size *size){
            throw new IllegalArgumentException("Too many carcasses for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new FungiCarcass());
            }
            }
             for(int i = 0; i < amountOfRaccoons; i++){
        if(amountOfRaccoons>size *size){
            throw new IllegalArgumentException("Too many Raccoons for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new Raccoon());
            }
            }
             for(int i = 0; i < amountOfFungiRaccoons; i++){
        if(amountOfFungiRaccoons>size *size){
            throw new IllegalArgumentException("Too many FungiRaccoons for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new FungiRaccoon());
            }
            }
            for(int i = 0; i < amountOfCarcasses; i++){
        if(amountOfRabbits>size *size){
            throw new IllegalArgumentException("Too many carcasses for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new Carcass());
            }
            }

            for(int i = 0; i < amountOfFungiRabbits; i++){
        if(amountOfRabbits>size *size){
            throw new IllegalArgumentException("Too many rabbits for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new FungiRabbit());
            }
            }
       
       for (int amount : fungiwolfLines) {             
            Pack pack = new Pack();                 
            for (int i = 0; i < amount; i++) {
                if (amount > size * size) {
                    throw new IllegalArgumentException("Too many wolfs for this size");
                }
                Location l = FreeBlockingTiles.randomBlockingTile(w);
                if (l != null) {
                    w.setTile(l, new FungiWolf(pack));   // all wolves from this line share this pack
                }
            }
        }
        
   
      
//Places the rabbits from the scanner in the simulation @Random
for(int i = 0; i < amountOfBerryBushes; i++){
    if(amountOfBerryBushes > size*size){
        throw new IllegalArgumentException("Too many bushes for this size");
    }
    Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new BerryBush());
            }

}
      for(int i = 0; i < amountOfRabbits; i++){
        if(amountOfRabbits>size *size){
            throw new IllegalArgumentException("Too many rabbits for this size");
        }
            Location l = FreeBlockingTiles.randomBlockingTile(w);
            if(l!=null){
                w.setTile(l, new Rabbit());
            }
            }

        //Places the wolves. Each "wolf" line in the file becomes its own pack
        for (int amount : wolfLines) {             
            Pack pack = new Pack();                 
            for (int i = 0; i < amount; i++) {
                if (amount > size * size) {
                    throw new IllegalArgumentException("Too many wolfs for this size");
                }
                Location l = FreeBlockingTiles.randomBlockingTile(w);
                if (l != null) {
                    w.setTile(l, new Wolf(pack));   // all wolves from this line share this pack
                }
            }
        }







            //If a Bear isn't given a location from the file, it is placed randomly
            //If a Bear IS given a location from the file, place it on said location
            
            
            
            

      //Places the holes from the scanner in the simulation @Random
      for(int i = 0; i < amountOfHoles; i++){
        if(amountOfHoles>size *size){
            throw new IllegalArgumentException("Too many holes for this size");
        }
             Location l = FreeNonBlockingTiles.randomNonBlockingTile(w);
            if(l!=null){
                w.setTile(l, new Hole(null));
            }
            
      } 
      //Places amount of 
      for(int i = 0; i < amountOfGrass; i++){
        if(amountOfGrass>size *size){
            throw new IllegalArgumentException("Too much grass for this size");
        }
            Location l = FreeNonBlockingTiles.randomNonBlockingTile(w);
            if(l!=null){
                w.setTile(l, new Grass());
            }
           
      } 
    
      
         
        p.show();
       
        
    }
}

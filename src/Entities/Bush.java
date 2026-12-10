package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
import helpers.Spread;
import java.awt.Color;
import java.util.Random;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
/**
 En busk er en plante, som kan sprede sig, dø og gro bær
 * Bush
 */

public class Bush extends Plants {
    //* Hvor mange ticks siden har busken groet bær */
   public int ageSinceLastBerry = 0;
   //* bruges når buske placeres */
    Bush(){
        super(25);
        this.ageSinceLastBerry = 0;
    }
    //* bruges når en BerryBush mister sinde bær */
    Bush(BerryBush original){
        super(original.maxAge);
        this.ageSinceLastBerry = 0;
        this.age=original.age;
    }
    @Override
    public  void act(World world){
        ageSinceLastBerry++;
        super.act(world);
        die(world);
        if(ageSinceLastBerry >= 10 ){
                growBerries(world);
                ageSinceLastBerry = 0;
        }
    }
    
    Object newObject(){
        return new Bush();
       
    }
   //*
   // Busken erstattes af en BerryBush efter 9 tick */
    void growBerries(World world){
        if(ageSinceLastBerry <= 9) return;
        Location current =world.getLocation(this);
        world.delete(this);
        world.setTile(current, new BerryBush(this));
    }
    public DisplayInformation getInformation(){
            return new DisplayInformation( Color.black,"bush");

        }
    
    
}

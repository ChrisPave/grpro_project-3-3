package Entities;
import helpers.Spread;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.simulator.Actor;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.awt.Color;




public class Grass extends Plants implements NonBlocking{
    public Grass(){
        super(15);
    }
    
@Override
Object newObject(){
        return new Grass();
    }
   
     public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "grass");

        }

   }
    


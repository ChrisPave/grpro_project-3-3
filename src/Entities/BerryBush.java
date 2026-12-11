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


/** En bærbusk er en plante, som kan sprede sig, miste sine bær og dø af alderdom */


public class BerryBush extends Bush {




/** bruges når en Bærbusk placeres */
   public  BerryBush(){
        super();
        this.maxAge=25;
        this.ageSinceLastBerry = 0;
    }
    //* bruges når en busk gror bær. Bærbusken husker den originale busks felter */
   /**
    * Opretter en bærbusk ud fra en busk, der har groet bær. Bærbusken
    * overtager buskens alder og maksimale alder, og tælleren for bær starter forfra.
    *
    * @param original den busk, der har groet bær
    */
   public  BerryBush(Bush original){
        super();
        this.maxAge=original.maxAge;
        this.ageSinceLastBerry = 0;
        this.age=original.age;
    }
   
    
    /**Fortæller hvilken slags objekt busken er
     * @return returnerer et objekt new Bush().
     */
   @Override 
    Object newObject(){
        return new Bush();
    }
    
            
        
        /** Bærbusken mister sine bær
         * @param world verdenen, som Bærbusken lever i
         */
        @Override
        void changeBerries(World world){
            Location current = world.getLocation(this);
            world.delete(this);
            world.setTile(current, new Bush(this));
        }
    
    
    /** bestemmer buskens udseende
     * @return visningsinformation, med billedet bush-berries
     */
    public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "bush-berries");


       }
}










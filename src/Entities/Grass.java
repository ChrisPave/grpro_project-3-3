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




/**
 * Græs er en ikke-blokerende plante, som dyr kan gå hen over. Græs kan
 * sprede sig til et ledigt nabofelt og dør, når det er 15 ticks gammelt.
 * Kaniner spiser græs.
 */
public class Grass extends Plants implements NonBlocking{
    /**
     * Opretter nyt græs med en maksimal alder på 15 ticks.
     */
    public Grass(){
        super(15);
    }
    
/**
 * Opretter det græs, der placeres, når græsset spreder sig.
 *
 * @return nyt {@link Grass}
 */
@Override
Object newObject(){
        return new Grass();
    }
   
     /**
      * Returnerer hvordan græsset vises i simulationen.
      *
      * @return visningsinformation med billedet "grass"
      */
     public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "grass");

        }

   }
    


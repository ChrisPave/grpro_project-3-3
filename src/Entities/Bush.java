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
/** En busk er en plante, som kan sprede sig, gro bær og dø */
public class Bush extends Plants {
    /** Hvor mange ticks siden har busken groet bær */
   public int ageSinceLastBerry = 0;
   /** bruges når buske placeres */
    Bush(){
        super(25);
        this.ageSinceLastBerry = 0;
    }
    /** bruges når en BerryBush mister sine bær, og derved bliver erstattet af en Bush 
     * @Param original, De felter en busk overtager fra en BerryBush, når den mister sine bær
    */
    Bush(BerryBush original){
        super(original.maxAge);
        this.ageSinceLastBerry = 0;
        this.age=original.age;
    }
    /**Bestemmer hvordan en busk agerer i verdenen
     * @Param world, som er verdenen busken lever i
     */
   @Override
public void act(World world){
    super.act(world);                 // ages, dies of old age, spreads
    if(!world.contains(this)) return; // died this tick
    ageSinceLastBerry++;
    if(ageSinceLastBerry >= 10){
        changeBerries(world);         // Bush grows berries, BerryBush drops them
    }
}

    /**Fortæller hvilken slags objekt busken er
     * @Return returnerer new Bush(), hvilket bruges i spread() til at bestemme hvad der skal placeres, når busken spreder sig
     */
    Object newObject(){
        return new Bush();
       
    }
   /** Busken gror bær efter 10 tick 
    * @Param world, som er verdenen busken lever i
   */
    void changeBerries(World world){
        Location current =world.getLocation(this);
        world.delete(this);
        world.setTile(current, new BerryBush(this));
    }
    /** bestemmer buskens udseende
     * @Return visningsinformation, med billedet bush
     */
    public DisplayInformation getInformation(){
            return new DisplayInformation( Color.black,"bush");

        }
    
    
}

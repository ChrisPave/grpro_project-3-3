package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

/**
 * En svamp, der vokser op af et dødt dyr, som var smittet med svamp.
 * Svampen spreder sig ved at smitte ådsler i nærheden, så de bliver til
 * svampeådsler. Hver gang den smitter et ådsel, får den ny næring og lever
 * længere. Finder den ikke noget ådsel, dør den efter {@code maxAge} ticks.
 *
 * @see FungiCarcass
 * @see FungiSmall
 */
public class Fungi extends Plants {
  
    /**
     * Opretter en ny svamp med en maksimal alder på 10 ticks.
     */
    public Fungi(){
        super(10);
    }
  /**
   * Bestemmer hvordan svampen agerer i hvert tick. Svampen ældes, forsøger at
   * smitte et ådsel i nærheden og dør, hvis den har nået sin maksimale alder.
   *
   * @param world den verden, svampen lever i
   */
  @Override 
  public void act(World world){
    incrementAge(world); 
    spread(world, newObject());
    die(world);
  }
     /**
      * Smitter det første ådsel, der findes inden for en radius af 5 felter.
      * Et {@link SmallCarcass} erstattes af et {@link SmallFungiCarcass}, og et
      * {@link Carcass} erstattes af et {@link FungiCarcass}. Et lille ådsel tjekkes
      * først, fordi {@code SmallCarcass} er en underklasse af {@code Carcass}.
      * <p>
      * Når svampen smitter et ådsel, får den ny næring: efter et stort ådsel
      * nulstilles dens alder, og efter et lille ådsel gøres den 3 ticks yngre
      * (eller nulstilles, hvis den er yngre end 7). Svampen smitter højst ét ådsel
      * pr. tick.
      *
      * @param world den verden, svampen lever i
      * @param newObject bruges ikke af svampen, da den ikke spreder sig til tomme felter
      */
    @Override
     void spread(World world, Object newObject){  
         Location current = world.getLocation(this);
         Set<Location> area = world.getSurroundingTiles(current, 5);
        List<Location> surrounding = new ArrayList<Location>(area);
    for (Location tile : surrounding) {
        Object o = world.getTile(tile);
        if(o instanceof SmallCarcass){
            world.delete(o);
            world.setTile(tile, new SmallFungiCarcass());
            if(age < 7){
                age = 0;
            } else {
                age = age - 3;
            }
            return;
        } else if(o instanceof Carcass){
            world.delete(o);
            world.setTile(tile, new FungiCarcass());
            age = 0;
            return;
        }
    }
}
    

/**
 * Returnerer den plante, svampen spreder sig som. Svampen spreder sig ikke
 * til tomme felter, men ved at smitte ådsler, så metoden findes kun fordi
 * {@link Plants} kræver den.
 *
 * @return svampen selv
 */
@Override 
Object newObject(){
    return this;
}

       
/**
 * Returnerer hvordan svampen vises i simulationen.
 *
 * @return visningsinformation med billedet "fungi"
 */
public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "fungi");

        }
}

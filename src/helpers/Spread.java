package helpers;


import itumulator.world.Location;
import itumulator.world.World;

/**
 * Hjælpeklasse til at sprede et objekt til et ledigt nabofelt.
 */
public class Spread {
    /**
     * Placerer et nyt objekt på det første nabofelt, som hverken har et
     * blokerende eller et ikke-blokerende objekt.
     *
     * @param world den verden, objektet lever i
     * @param actor det objekt, der spreder sig
     * @param newObject det objekt, der skal placeres
     */
    public static void spread(World world, Object actor, Object newObject){   
    Location current = world.getLocation(actor);
    for (Location tile : world.getEmptySurroundingTiles(current)) {
        if(!world.containsNonBlocking(tile)){
            world.setTile(tile, newObject);                               
            return; // only spread to one tile                           
        }
    }
}
}

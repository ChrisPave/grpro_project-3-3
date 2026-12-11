package helpers;
import java.util.*;
import itumulator.world.Location;
import itumulator.world.World;

   /**
    * Hjælpeklasse til at finde felter uden ikke-blokerende objekter, fx græs
    * og huller. Bruges når objekter placeres i verden.
    */
   public class FreeNonBlockingTiles {

    // Returns all tiles that are not occupied by Blocking Objects
    /**
     * Finder alle felter i verden, hvor der ikke ligger et ikke-blokerende objekt.
     *
     * @param world den verden, der søges i
     * @return mængden af felter uden ikke-blokerende objekt
     */
    public static Set<Location> getFreeTiles(World world) {
        Set<Location> free = new HashSet<>();
        int size = world.getSize();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Location l = new Location(x, y);
                if (!world.containsNonBlocking(l)) {
                    free.add(l);
                }
            }
        }
        return free;
    }

    // Chooses a random free tile
    /**
     * Vælger et tilfældigt felt uden ikke-blokerende objekt. Alle ledige felter
     * har lige stor sandsynlighed for at blive valgt.
     *
     * @param world den verden, der søges i
     * @return et tilfældigt ledigt felt, eller {@code null} hvis der ikke er nogen
     */
    public static Location randomNonBlockingTile(World world) {
        List<Location> free = new ArrayList<>(getFreeTiles(world));
        if (free.isEmpty()) return null;
        Random r = new Random();
        int index = r.nextInt(free.size());   // random index, 0 to size-1
        Location chosen = free.get(index);    // the tile at that index
        return chosen;
    }

}

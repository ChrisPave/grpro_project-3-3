package Entities;

import java.awt.Color;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

/**
 * En hule, som en ulveflok deler. Hulen er ikke-blokerende. Om natten går
 * ulvene ind i hulen, hvor de kan få unger.
 */
public class WolfDen implements NonBlocking, DynamicDisplayInformationProvider {
    /**
     * Den flok, der ejer hulen.
     */
    private Pack pack;

    /**
     * Opretter en hule, der tilhører den givne flok.
     *
     * @param pack den flok, hulen tilhører
     */
    public WolfDen(Pack pack) {
        this.pack = pack;
    }

    /**
     * Returnerer den flok, der ejer hulen.
     *
     * @return den flok, hulen tilhører
     */
    public Pack getPack() {
        return pack; 
    }
    /**
     * Returnerer hulens placering i verden.
     *
     * @param world den verden, hulen ligger i
     * @return hulens placering
     */
    public Location DenLocaion(World world){
        return world.getLocation(this);
    }
    
    /**
     * Returnerer hvordan hulen vises i simulationen.
     *
     * @return visningsinformation med billedet "hole"
     */
    @Override
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.darkGray, "hole");
    }
}
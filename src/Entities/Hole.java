package Entities;
import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.NonBlocking;
import itumulator.world.World;

/**
 * Et hul, som en kanin har gravet. Hullet er ikke-blokerende, så dyr kan gå
 * hen over det. Om natten gemmer kaninen sig i sit hul.
 */
public class Hole implements NonBlocking, DynamicDisplayInformationProvider {
    /**
     * Den kanin, der ejer hullet, eller {@code null} hvis ingen ejer det.
     */
    Rabbit owner;
    // Hole is a non-blocking actor that can be placed in the world
        /**
         * Opretter et hul, der ejes af den givne kanin.
         *
         * @param owner den kanin, der har gravet hullet, eller {@code null}
         */
        public Hole(Rabbit owner){

            this.owner = owner;
        }
        /**
         * Returnerer hvordan hullet vises i simulationen.
         *
         * @return visningsinformation med billedet "hole-small"
         */
        public DisplayInformation getInformation(){
            return new DisplayInformation(Color.black, "hole-small");
 
        }
    }

    

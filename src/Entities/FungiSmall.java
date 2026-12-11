package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

/**
 * En lille svamp, der vokser op af et lille dødt dyr, som var smittet med
 * svamp. Den opfører sig som en {@link Fungi}, men har kun nok næring til at
 * leve i 5 ticks.
 *
 * @see SmallFungiCarcass
 */
public class FungiSmall extends Fungi {
    /**
     * Opretter en lille svamp med en maksimal alder på 5 ticks.
     */
    FungiSmall(){
    this.maxAge = 5;

    }
    /**
     * Returnerer hvordan den lille svamp vises i simulationen.
     *
     * @return visningsinformation med billedet "fungi-small"
     */
    @Override
    public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "fungi-small");

        }
}

package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

/**
 * Et lille ådsel, som efterlades når en kanin eller en vaskebjørn dør. Det
 * opfører sig som et {@link Carcass}, men mætter mindre, og der vokser en lille
 * svamp op, hvis det bliver smittet.
 */
public class SmallCarcass extends Carcass{
    /**
     * Opretter et nyt lille ådsel uden svamp.
     */
    SmallCarcass(){
        fungi=false;
    }
    /**
     * Returnerer hvordan det lille ådsel vises i simulationen.
     *
     * @return visningsinformation med billedet "carcass-small"
     */
    @Override 
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
    
}

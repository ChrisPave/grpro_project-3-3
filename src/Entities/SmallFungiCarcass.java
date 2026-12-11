package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

/**
 * Et lille ådsel, som er smittet med svamp. Det forsvinder efter 3 ticks, og
 * der vokser en {@link FungiSmall} op i stedet.
 */
public class SmallFungiCarcass extends FungiCarcass{
    /**
     * Opretter et nyt lille ådsel med svamp.
     */
    SmallFungiCarcass(){
       
        fungi=true;
    }
   /**
    * Opretter den lille svamp, der vokser op, når ådslet forsvinder.
    *
    * @return en ny {@link FungiSmall}
    */
@Override
   Fungi newFungi(){
    return new FungiSmall();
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

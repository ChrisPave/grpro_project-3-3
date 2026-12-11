package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.simulator.Actor;
import itumulator.world.World;

/**
 * Et stort ådsel, som efterlades når en bjørn eller en ulv dør.
 * Ådslet kan spises af rovdyr og forsvinder efter 10 ticks. Hvis en svamp er i
 * nærheden, kan ådslet blive smittet og erstattes af et {@link FungiCarcass}.
 *
 * @see SmallCarcass
 */
public class Carcass extends Carcasses{
/**
 * Opretter et nyt ådsel uden svamp.
 */
public Carcass(){

    super(false);
    this.age=super.age;
}
/**
 * Ådslet ældes ét tick og forsvinder, hvis det er 10 ticks gammelt.
 *
 * @param world den verden, ådslet ligger i
 */
@Override 
public void act(World world){
    super.act(world);
}


 /**
  * Returnerer hvordan ådslet vises i simulationen.
  *
  * @return visningsinformation med billedet "carcass"
  */
 public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    }
    
}
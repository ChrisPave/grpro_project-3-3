package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.World;

/**
 * Et stort ådsel, som er smittet med svamp. Det forsvinder efter 3 ticks, og
 * der vokser en {@link Fungi} op i stedet. Rovdyr, der spiser det, bliver selv
 * smittet.
 *
 * @see SmallFungiCarcass
 */
public class FungiCarcass extends Carcasses{
   /**
    * Opretter et nyt ådsel med svamp.
    */
   public FungiCarcass(){
       super(true);
       this.age=0;
        
    }
  
   /**
    * Fjerner ådslet efter 3 ticks og placerer en svamp på samme felt. Hvilken
    * svamp der vokser op, bestemmes af {@link #newFungi()}.
    *
    * @param world den verden, ådslet ligger i
    */
   @Override
   void dissapear(World world){
    Location current = world.getLocation(this);
    super.dissapear(world);
    if(!world.contains(this)){                 
        world.setTile(current, newFungi());
    }
   }

   /**
    * Opretter den svamp, der vokser op, når ådslet forsvinder. Underklasser kan
    * overskrive metoden for at give en anden slags svamp.
    *
    * @return en ny {@link Fungi}
    */
   Fungi newFungi(){
    return new Fungi();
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
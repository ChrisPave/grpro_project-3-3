package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

/**
 * En kanin, som er smittet med svamp. Den opfører sig som en {@link Rabbit},
 * men efterlader et {@link SmallFungiCarcass}, når den dør.
 */
public class FungiRabbit extends Rabbit {
   /**
    * Opretter en ny kanin med svamp.
    */
   public FungiRabbit(){
       super();
       this.fungi = true; 
    }
    
    /**
     * Opretter en svampekanin ud fra en rask kanin, der er blevet smittet.
     * Svampekaninen overtager kaninens sult, alder, maksimale alder og hul, og
     * bliver selv ejer af hullet.
     *
     * @param original den kanin, der er blevet smittet
     */
    public FungiRabbit(Rabbit original){
        this();
        this.hunger = original.hunger;
        this.age=original.age;
        this.maxAge=original.maxAge;
        this.myHole = original.myHole;
        if(myHole!=null){
            myHole.owner=this;
        }
    }
    
    /**
     * Returnerer hvordan kaninen vises i simulationen, afhængigt af dens alder:
     * <ul>
     *   <li>"rabbit-fungi-small": 5 ticks eller yngre</li>
     *   <li>"rabbit-large-fungi": ældre end 5 ticks</li>
     * </ul>
     *
     * @return visningsinformation med det billede, der passer til kaninens alder
     */
    public DisplayInformation getInformation(){
   
     if (age <= 5){
            return new DisplayInformation(Color.white, "rabbit-fungi-small");

    } else {
             return new DisplayInformation(Color.white, "rabbit-large-fungi");

    }
}
   
   
}
    

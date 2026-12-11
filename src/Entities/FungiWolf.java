package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

/**
 * En ulv, som er smittet med svamp. Den opfører sig som en {@link Wolf} og
 * bliver i sin flok, men efterlader et {@link FungiCarcass}, når den dør.
 */
public class FungiWolf extends Wolf{
    /**
     * Opretter en ny ulv med svamp i den givne flok.
     *
     * @param pack den flok, ulven tilhører
     */
    public FungiWolf(Pack pack){
        super(pack);
        fungi = true;
    }
    /**
     * Opretter en svampeulv ud fra en rask ulv, der er blevet smittet. Den kommer
     * i samme flok og overtager ulvens sult, alder, maksimale alder og energi.
     *
     * @param original den ulv, der er blevet smittet
     */
    public FungiWolf(Wolf original){
         this(original.pack);
        this.hunger = original.hunger;
        this.age=original.age;
        this.maxAge=original.maxAge;
        this.energy=original.energy;
       
    }
    /**
     * Returnerer hvordan ulven vises i simulationen:
     * <ul>
     *   <li>"wolf-fungi-leader": ulven er flokkens leder</li>
     *   <li>"wolf-fungi-small": ulven er 10 ticks eller yngre</li>
     *   <li>"wolf-fungi": alle andre ulve med svamp</li>
     * </ul>
     *
     * @return visningsinformation med det billede, der passer til ulvens tilstand
     */
    public DisplayInformation getInformation(){
   
     if (isLeader() == true){
            return new DisplayInformation(Color.white, "wolf-fungi-leader");

    } else if(age <= 10 && isLeader() == false){
             return new DisplayInformation(Color.white, "wolf-fungi-small");

    } else {
         return new DisplayInformation(Color.white, "wolf-fungi");

    }

}

}

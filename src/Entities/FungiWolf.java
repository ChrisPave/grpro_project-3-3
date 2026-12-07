package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

public class FungiWolf extends Wolf{
    public FungiWolf(Pack pack){
        super(pack);
        fungi = true;
    }
    public FungiWolf(Wolf original){
         this(original.pack);
        this.hunger = original.hunger;
        this.age=original.age;
        this.maxAge=original.maxAge;
        this.energy=original.energy;
       
    }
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

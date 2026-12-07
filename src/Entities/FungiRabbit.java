package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class FungiRabbit extends Rabbit {
   public FungiRabbit(){
       super();
       this.fungi = true; 
    }
    Hole myHole;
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
    
    public DisplayInformation getInformation(){
   
     if (age <= 5){
            return new DisplayInformation(Color.white, "rabbit-fungi-small");

    } else {
             return new DisplayInformation(Color.white, "rabbit-large-fungi");

    }
}
   
   
}
    

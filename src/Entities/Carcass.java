package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.simulator.Actor;
import itumulator.world.World;

class Carcass extends Carcasses{
Carcass(){
    super(false);
    this.age=0;
}


 public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    }
    
}
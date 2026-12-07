package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.simulator.Actor;
import itumulator.world.World;

public class Carcass extends Carcasses{
public Carcass(){
    super(false);
}


 public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    }
    
}
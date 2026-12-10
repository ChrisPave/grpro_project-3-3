package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.simulator.Actor;
import itumulator.world.World;

public class Carcass extends Carcasses{
public Carcass(){

    super(false);
    this.age=super.age;
}
@Override 
public void act(World world){
    super.act(world);
}


 public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    }
    
}
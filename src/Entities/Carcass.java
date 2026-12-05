package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.simulator.Actor;
import itumulator.world.World;

class Carcass extends Carcasses{
int age = 0;
@Override
public  void act(World world){
    age++;
    if(age > 10){
        dissapear(world);
    }
}
void dissapear(World world){
    world.delete(this);
}

 public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    }
    
}
package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class SmallFungiCarcass extends FungiCarcass{
    SmallFungiCarcass(){
       
        fungi=true;
    }
@Override
   Fungi newFungi(){
    return new FungiSmall();
   }
    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
}

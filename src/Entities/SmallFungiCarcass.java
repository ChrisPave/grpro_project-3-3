package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

public class SmallFungiCarcass extends FungiCarcass{
    SmallFungiCarcass(){
       
        fungi=true;
    }

    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
}

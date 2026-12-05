package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

class SmallFungiCarcass extends FungiCarcass{
    

    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
}

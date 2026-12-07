package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

class SmallFungiCarcass extends FungiCarcass{
    SmallFungiCarcass(){
        this.age=0;
        fungi=true;
    }

    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
}

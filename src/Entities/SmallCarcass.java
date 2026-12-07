package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

public class SmallCarcass extends Carcass{
    SmallCarcass(){
        this.age=0;
        fungi=false;
    }
    @Override 
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
    
}

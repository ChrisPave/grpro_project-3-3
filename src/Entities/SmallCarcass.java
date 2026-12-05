package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

public class SmallCarcass extends Carcass{
    @Override 
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass-small");
    }
    
}

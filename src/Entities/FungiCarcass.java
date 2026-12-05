package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.World;

class FungiCarcass extends Carcasses{
    int age = 0;
    boolean hasFungi = true;
    @Override
    public void act(World world){

    }
    
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    } 
}
package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.World;

public class FungiCarcass extends Carcasses{
   public FungiCarcass(){
       super(true);
       this.age=0;
        
    }
   
    
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    } 
}
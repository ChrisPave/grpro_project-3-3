package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.World;

public class FungiCarcass extends Carcasses{
   public FungiCarcass(){
       super(true);
       this.age=0;
        
    }
  
   @Override
   void dissapear(World world){
    Location current = world.getLocation(this);
    super.dissapear(world);
    if(!world.contains(this)){                 
        world.setTile(current, newFungi());
    }
   }

   Fungi newFungi(){
    return new Fungi();
   }
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "carcass");
    } 
}
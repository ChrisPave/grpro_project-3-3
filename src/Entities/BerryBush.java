package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
import helpers.Spread;
import java.awt.Color;
import java.util.Random;

import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;

//* En bærbusk er en plante, som kan sprede sig, miste sine bær og dø */

public class BerryBush extends Bush {
  


//* bruges når en Bærbusk placeres */
   public  BerryBush(){
        super();
        this.maxAge=25;
        this.ageSinceLastBerry = 0;
    }
    //* bruges når en busk gror bær */
   public  BerryBush(Bush original){
        super();
        this.maxAge=original.maxAge;
        this.ageSinceLastBerry = 0;
        this.age=original.age;
    }
    @Override 
    public void act(World world){
        ageSinceLastBerry++;
       if(ageSinceLastBerry>=10){
        dropBerries(world);
       }
       if(age>=maxAge){
        super.act(world);
        
       }
    }
   @Override 
    Object newObject(){
        return new Bush();
    }
    
            
        
        //* En bærbusk mister sine bær, og bliver erstattet af en busk, som husker den originale bærbusks felter */
        void dropBerries(World world){
            Location current = world.getLocation(this);
            world.delete(this);
            world.setTile(current, new Bush(this));
        }
    
    
    //* returnerer udseenet på en bærbusk */
    public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "bush-berries");

        }
}

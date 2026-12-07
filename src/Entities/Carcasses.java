package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Carcasses implements Actor, DynamicDisplayInformationProvider {
    boolean fungi;
    int age = 0;
    public Carcasses(boolean fungi){
        this.fungi=fungi;
    }

    public void act(World world){
        age++;
        dissapear(world);

    }

 

void dissapear(World world){
    if(fungi == true){
        if(age >=6){
            world.delete(this);
            Location current = world.getLocation(this);
            world.setTile(current, new Fungi());
        }
    } else if(fungi == false){
        if(age>=10){
            world.delete(this);
        }
    }
}

    
}

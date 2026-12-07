package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Carcasses implements Actor, DynamicDisplayInformationProvider {
    boolean fungi;
    int age;
    Carcasses(boolean fungi){
        this.age=0;
        this.fungi=fungi;
    }

    public void act(World world){
        age++;
        dissapear(world);

    }

 

void dissapear(World world){
    if(fungi == true){
        if(age >=3){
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

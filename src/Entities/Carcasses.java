package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.World;

public abstract class Carcasses implements Actor, DynamicDisplayInformationProvider {
    int age = 0;
    boolean fungi;
    public void act(World world){
        age++;
        dissapear(world);

    }

 

void dissapear(World world){
    if(fungi == true){
        if(age >=10){
            world.delete(this);
        }
    } else if(fungi == false){
        if(age>=6){
            world.delete(this);
        }
    }
}
boolean spreadFungi(World world){
    
}
    
}

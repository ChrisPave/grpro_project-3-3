package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Carcasses extends Entities {
    boolean fungi;
    public Carcasses(boolean fungi){
        super(0);
        
        this.fungi=fungi;
    }

    public void act(World world){
        super.act(world);
        
    }

    @Override
    public void die(World world){
    dissapear(world);
    }

void dissapear(World world){
    if(fungi == true){
        
        if(age >=3){
            world.delete(this);
           
        }
    } else if(fungi == false){
        if(age>=10){
            world.delete(this);
        }
    }
}

    
}

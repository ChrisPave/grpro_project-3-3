package Entities;

import java.awt.Color;
import itumulator.executable.DisplayInformation;
import itumulator.world.World;
public class RabbitFungi extends Rabbit {
    public RabbitFungi() {
        super();                     
    }
    

    @Override
    Rabbit RabbitType(){
        return new RabbitFungi();
    }
    @Override
Object species(World world) {
    return this;
}

    

    @Override
    public DisplayInformation getInformation() {
        if(age < 10){
            return new DisplayInformation(Color.green, "rabbit-fungi-small");
        } else{ 
        return new DisplayInformation(Color.green, "rabbit-large-fungi");
    }
}
}
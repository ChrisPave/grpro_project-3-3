package Entities;

import java.awt.Color;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;

public class WolfDen implements NonBlocking, DynamicDisplayInformationProvider {
    private Pack pack;

    public WolfDen(Pack pack) {
        this.pack = pack;
    }

    public Pack getPack() {
        return pack; 
    }
    public Location DenLocaion(World world){
        return world.getLocation(this);
    }
    
    @Override
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.darkGray, "hole");
    }
}
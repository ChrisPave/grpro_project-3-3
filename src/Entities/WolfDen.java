package Entities;

import java.awt.Color;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.world.NonBlocking;

public class WolfDen implements NonBlocking, DynamicDisplayInformationProvider {
    private Pack pack;

    public WolfDen(Pack pack) {
        this.pack = pack;
    }

    public Pack getPack() {
        return pack;
    }

    @Override
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.darkGray, "hole");
    }
}
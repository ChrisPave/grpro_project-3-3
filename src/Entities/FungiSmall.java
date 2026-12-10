package Entities;

import java.awt.Color;

import itumulator.executable.DisplayInformation;

public class FungiSmall extends Fungi {
    FungiSmall(){
    this.maxAge = 5;

    }
    @Override
    public DisplayInformation getInformation(){
            return new DisplayInformation(Color.green, "fungi-small");

        }
}

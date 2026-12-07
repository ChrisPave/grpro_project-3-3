package Entities;

public class FungiBear extends Bear {
    FungiBear(){
        this.hunger = super.hunger;
       this.maxAge = 35;
       this.fungi = true; 
    }
    public FungiBear(Bear original){
        this();
        this.hunger = original.hunger;
        this.age=original.age;
        this.maxAge=original.maxAge;
        this.home = original.home;
        this.mateRecently = original.mateRecently;
        
    }
}

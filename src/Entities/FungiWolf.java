package Entities;

public class FungiWolf extends Wolf{
    public FungiWolf(Pack pack){
        super(pack);
        fungi = true;
    }
    public FungiWolf(Wolf original){
         this(original.pack);
        this.hunger = original.hunger;
        this.age=original.age;
        this.maxAge=original.maxAge;
        this.energy=original.energy;
       
    }

}

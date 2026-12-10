package Entities;
public class FungiRaccoon extends Raccoon{
    public FungiRaccoon(){
      this.hunger = super.hunger;
       this.maxAge = 35;
       this.fungi = true; 
      
    }
    public FungiRaccoon(Raccoon original){
        this.hunger = original.hunger;
        this.maxAge = original.maxAge;
        this.age = original.age;
        this.bushLocation=original.bushLocation;
        this.fungi = true;
    }
}
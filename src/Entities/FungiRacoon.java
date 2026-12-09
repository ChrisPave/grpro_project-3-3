package Entities;
public class FungiRacoon extends Racoon{
    public FungiRacoon(){
      this.hunger = super.hunger;
       this.maxAge = 35;
       this.fungi = true; 
      
    }
    public FungiRacoon(Racoon original){
        this.hunger = original.hunger;
        this.maxAge = original.maxAge;
        this.age = original.age;
        this.bushLocation=original.bushLocation;
    }
}
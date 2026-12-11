package Entities;
/**
 * En vaskebjørn, som er smittet med svamp. Den opfører sig som en
 * {@link Raccoon}, men efterlader et {@link SmallFungiCarcass}, når den dør.
 */
public class FungiRaccoon extends Raccoon{
    /**
     * Opretter en ny vaskebjørn med svamp og en maksimal alder på 35 ticks.
     */
    public FungiRaccoon(){
      this.hunger = super.hunger;
       this.maxAge = 35;
       this.fungi = true; 
      
    }
    /**
     * Opretter en svampevaskebjørn ud fra en rask vaskebjørn, der er blevet
     * smittet. Den overtager vaskebjørnens sult, alder, maksimale alder og busk.
     *
     * @param original den vaskebjørn, der er blevet smittet
     */
    public FungiRaccoon(Raccoon original){
        this.hunger = original.hunger;
        this.maxAge = original.maxAge;
        this.age = original.age;
        this.bushLocation=original.bushLocation;
        this.fungi = true;
    }
}
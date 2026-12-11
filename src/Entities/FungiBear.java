package Entities;

/**
 * En bjørn, som er smittet med svamp. Den opfører sig som en {@link Bear}, men
 * efterlader et {@link FungiCarcass}, når den dør. En ny svampebjørn dør af
 * alderdom, når den er 35 ticks gammel.
 */
public class FungiBear extends Bear {
    /**
     * Opretter en ny bjørn med svamp og en maksimal alder på 35 ticks.
     */
    FungiBear(){
        this.hunger = super.hunger;
       this.maxAge = 35;
       this.fungi = true; 
    }
    /**
     * Opretter en svampebjørn ud fra en rask bjørn, der er blevet smittet.
     * Svampebjørnen overtager bjørnens sult, alder, maksimale alder, hjem og
     * {@code mateRecently}.
     *
     * @param original den bjørn, der er blevet smittet
     */
    public FungiBear(Bear original){
        this();
        this.hunger = original.hunger;
        this.age=original.age;
        this.maxAge=original.maxAge;
        this.home = original.home;
        this.mateRecently = original.mateRecently;
        
    }
}

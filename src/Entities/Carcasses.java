package Entities;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

/**
 * Fælles abstrakt superklasse for alle ådsler. Et ådsel ældes hvert tick og
 * forsvinder efter et bestemt antal ticks: et ådsel med svamp forsvinder efter
 * 3 ticks, og et ådsel uden svamp efter 10 ticks.
 *
 * @see Carcass
 * @see FungiCarcass
 */
public abstract class Carcasses extends Entities {
    /**
     * Om ådslet er smittet med svamp. Bestemmer hvor hurtigt ådslet forsvinder.
     */
    boolean fungi;
    /**
     * Opretter et ådsel. Den maksimale alder sættes til 0, fordi ådsler i stedet
     * forsvinder efter reglerne i {@link #dissapear(World)}.
     *
     * @param fungi om ådslet er smittet med svamp
     */
    public Carcasses(boolean fungi){
        super(0);
        
        this.fungi=fungi;
    }

    /**
     * Ådslet ældes ét tick og forsvinder, hvis det er gammelt nok.
     *
     * @param world den verden, ådslet ligger i
     */
    public void act(World world){
        super.act(world);
        
    }

    /**
     * Erstatter den almindelige død fra {@link Entities} med ådslets egne regler
     * for, hvornår det forsvinder.
     *
     * @param world den verden, ådslet ligger i
     */
    @Override
    public void die(World world){
    dissapear(world);
    }

/**
 * Fjerner ådslet fra verden, når det er gammelt nok: efter 3 ticks hvis det
 * har svamp, og efter 10 ticks hvis ikke.
 *
 * @param world den verden, ådslet ligger i
 */
void dissapear(World world){
    if(fungi == true){
        
        if(age >=3){
            world.delete(this);
           
        }
    } else if(fungi == false){
        if(age>=10){
            world.delete(this);
        }
    }
}

    
}

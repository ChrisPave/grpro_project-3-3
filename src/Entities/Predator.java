package Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.world.Location;
import itumulator.world.World;

/**
 * Fælles abstrakt superklasse for rovdyr: bjørne, ulve og vaskebjørne. Et
 * rovdyr leder efter bytte omkring sig, går mod det nærmeste og spiser det,
 * når det står ved siden af. Et rovdyr, der spiser et ådsel med svamp, bliver
 * selv smittet.
 */
public abstract class Predator extends Animal{
    

    /**
     * Opretter et rovdyr.
     *
     * @param hunger antal ticks rovdyret kan gå uden at spise
     * @param maxAge den alder, hvor rovdyret dør af alderdom
     * @param fungi om rovdyret er smittet med svamp
     */
    protected Predator(int hunger, int maxAge, boolean fungi) {
        super(hunger, maxAge, fungi);
       
    }

   
    /**
     * Bevæger rovdyret, hvis dets energi er højere end et tilfældigt tal fra 0
     * til 99. 
     * Hvis der er bytte indenfor rækkevidde, går dyret på jagt
     * Ellers Bevæger den sig tilfældigt rundt, baseret på energu
     *
     * @param world den verden, rovdyret lever i
     * @param energy rovdyrets energi, som er chancen i procent for at det bevæger sig
     */
    @Override 
    public void moveAccordingToEnergy(World world, int energy){
        if(energy <= new Random().nextInt(100)) return;
        if(targets(world).isEmpty()){
            super.moveAccordingToEnergy(world, energy);
        } else {
            hunt(world, energy);
        }
    }
    
    /**
     * Finder det nærmeste bytte inden for rovdyrets radius. Står byttet ved
     * siden af rovdyret, spises det. Ellers går rovdyret ét felt tættere på.
     * Radius bestemmes af RadiusReturn.
     *
     * @param world den verden, rovdyret lever i
     * @param radius Den radius et dyr søger i
     */
    public void hunt(World world, int radius){
           radius = radiusReturn(world);
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, radius);
        int best = Integer.MAX_VALUE;
        Object nearest = null;
        if(targets(world).isEmpty()) return; 
            for (Location l : surrounding) {
                Object o = world.getTile(l);
                if(!targets(world).contains(o)){
                   //Do nothing
                } else {
                    int d = distance(l, current);
                    if (d < best) {
                        best = d;
                        nearest = o;
                }
                    
                    }
                }
                if(nearest == null) return;
                Location nearestLocation = world.getLocation(nearest);
                if(distance(current, nearestLocation) > 1){
                    moveTowardsTarget(world, nearest);
                } else {
                    eat(world, nearest);
                }
            }
            
    
  
     /**
      * Finder alt det, rovdyret kan spise, inden for sin rækkevidde. Hvert rovdyr
      * bestemmer selv, hvad det spiser.
      *
      * @param world den verden, rovdyret lever i
      * @return en liste med de spiselige objekter
      */
     abstract List<Object> targets(World world);
        
     /**
      * Rovdyret spiser et objekt, der står ved siden af det:
      * <ol>
      *   <li>et lille ådsel giver 10 i sult, men højst op til 35</li>
      *   <li>et stort ådsel giver 20 i sult, men højst op til 35</li>
      *   <li>en bærbusk giver 5 i sult og bliver til en busk uden bær</li>
      *   <li>andre dyr fra listen af targets bliver spist og efterlader et ådsel</li>
      * </ol>
      * Spiser rovdyret et ådsel med svamp, bliver det selv smittet.
      *
      * @param world den verden, rovdyret lever i
      * @param target det objekt, rovdyret forsøger at spise
      * @return sand hvis rovdyret spiste et dyr eller blev smittet. falsk hvis ingen handling fandt sted
      */
     @Override 
     boolean eat(World world, Object target){
        if(target == null) return false; 
        Location current = world.getLocation(this);
        Location targetLocation = world.getLocation(target);
        if(distance(current, targetLocation) > 1) return false; 
        if(target instanceof SmallCarcass || target instanceof SmallFungiCarcass){
            super.eat(world, target);
            if(hunger > 25){
                hunger = 35;
            } else {
                hunger = hunger + 10;
            }
            if(target instanceof SmallFungiCarcass){
                if(fungi == true) return true; 
                     turn(world); 
                     fungi = true;
                    return true;
            }
        } else if(target instanceof Carcass || target instanceof FungiCarcass){
            super.eat(world, target);
            if(hunger > 15){
                hunger = 35;
            } else {
                hunger = hunger +20;
            }
            if(target instanceof FungiCarcass){
                if(fungi==true) return true; 
                turn(world);
                fungi=true;
                return true;
            }
        }else if(target instanceof BerryBush){
            Location bushLocation = world.getLocation(target);
            super.eat(world, target);
            world.setTile(bushLocation, new Bush());
            if(hunger > 30){
                hunger = 30;
            } else {
                hunger = hunger +5;
            }
       

             
        }else if(targets(world).contains(target)){
            super.eat(world, target);
            return true;
        }
            return false; // Dyret spiste ikke
     }
      /**
       * Erstatter rovdyret med samme art med svamp.
       *
       * @param world den verden, rovdyret lever i
       */
      abstract void turn(World world);
        
 
     /**
      * Bestemmer hvor langt rovdyret kan se efter bytte: 2 felter for bjørne og
      * 10 felter for andre rovdyr.
      *
      * @param world den verden, rovdyret lever i
      * @return radius i antal felter, eller 0 hvis rovdyret ikke er på et felt
      */
     public int radiusReturn(World world){
        int radius = 0;
        if(!world.isOnTile(this)){
          
            radius = 0;
        } else {
            Location current = world.getLocation(this);
            Object o =world.getTile(current);
            if(o instanceof Bear){
                radius = 2;
            } else {
                radius = 10;
            }
        }
        return radius;
     }
}

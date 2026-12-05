package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.random.*;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;
//Methods: move(), eatAnimal(), eatBerries(), breed(), die(), killBear() 

public class Bear extends Animal{

Location home;
int mateRecently = 0;

public Bear(){
    super(35, 50);
}
    

    @Override
    public void act(World world) {
        if(home == null){
            home = world.getLocation(this);
        }
          age++;
          mateRecently++;
       super.act(world);
        if(!world.contains(this)){
            return;
        }

        
        
    
        killBear(world);
        }

    
    @Override
    Object species(World world){
        return new Bear();
    }
    @Override
    Location actorLocation(World world){
        return home;
    }
    @Override
    Object findTarget(World world){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        for(Location loc: area){
            Object o = world.getTile(loc);
            if(o instanceof Wolf){
                return o;
            } else if(o instanceof Rabbit){
                return o;
            } else if(o instanceof BerryBush){
                return o;
            } 
        }
        return null;
    }
    //Opdater eat så den gør det samme som wolf for de andre dyr
    @Override
    boolean eat(World world, Object target){
        if(findTarget(world) instanceof Wolf){
            super.eat(world, target);
            if(hunger > 15){
                hunger = 35;
            } else {
                hunger = hunger + 20;
            }
            return true;
        } else if(findTarget(world) instanceof Rabbit){
            super.eat(world, target);
            if(hunger > 25){
                hunger = 35;
            } else {
                hunger = hunger + 10;
            }
            return true;
    } else if(findTarget(world) instanceof BerryBush){
          Location bushLocation = world.getLocation(target);
        super.eat(world, target);
        world.setTile(bushLocation, new Bush());
        if(hunger > 30){
            hunger = 35;
        } else {
            hunger = hunger + 5;
        }
        return true;
    } else {
        return false;
    }
    }

    
       
    
    @Override
<<<<<<< Updated upstream
void moveAccordingToEnergy(World world, int energy, Location actorLocation) {
    Location current = world.getLocation(this);
    List<Location> options = new ArrayList<>();
    for (Location loc : world.getEmptySurroundingTiles(current)) {   // one step from the bear
        if (distance(loc, home) <= 1) {                              // stays inside its territory
            options.add(loc);
        }
    }
    if (options.isEmpty()) return;    
    if(energy < new Random().nextInt(100)){
        return;
    }                               // nowhere to go this tick
    world.move(this, options.get(new Random().nextInt(options.size())));
}
=======
    void moveAccordingToEnergy(World world, int energy, Location actorLocation){
        Location current = world.getLocation(this);
        Set<Location> terretory =  world.getSurroundingTiles(home);
        terretory.add(home);
        
        for(Location loc: terretory){
            if(world.getTile(loc) == null){
                if(distance(current, actorLocation) > 5){
                    world.move(this, loc);
                    return;
                } else {
                    world.move(this, actorLocation);
                    return;
                }
            }
        
        

       
        }
        
        
>>>>>>> Stashed changes
       
    

    void killBear(World world){
        if(age <= 15){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           if(world.getTile(loc) instanceof Bear){
           world.delete(world.getTile(loc));
          
           return;
        } 
    }
}
    }
   
    
   

    
    @Override 
    boolean breed(World world, Object species){   
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        if(mateRecently < 5){
            return false; // too soon to breed again
        }
        if(super.breed(world, species )== true) {
            if(age >15){
            if(area.isEmpty()){
                return false; // no room for a baby
            } else {
                List<Location> options = new ArrayList<>(area);
                Location next = options.get(new Random().nextInt(options.size()));
                world.setTile(next, new Bear());
                mateRecently = 0; 
                return true;
            }
        }  else {
            killBear(world);
            
        }      
    

   

    }
    return false;
}     







    @Override
    public DisplayInformation getInformation() {
        if(age <= 15){
            return new DisplayInformation(Color.white, "bear-small");
        } else {
            return new DisplayInformation(Color.white, "bear");
        }
       
    }
    
}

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

public Bear(){
    super(35);
}
    

    @Override
    public void act(World world) {
       super.act(world);
        if(!world.contains(this)){
            return;
        }

        if(home == null){
            home = world.getLocation(this);
        } else {
            moveAccordingToEnergy(world, energy, actorLocation(world));
        }
    
        killBear(world);
       

    }
    @Override
    Location actorLocation(World world){
        if(home == null){
            home = world.getLocation(this);
            return home;
        } else {
            return home;
        }
    }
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

    
       

    
    void killBear(World world){
        if(age <= 15){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           if(world.getTile(loc) instanceof Bear){
           world.delete(world.getTile(loc));
           world.setTile(loc, new Carcass());
           return;
        } 
    }
}
    }
    boolean eatRabbits(World world){
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           Object o = world.getTile(loc);
           if(o instanceof Rabbit){
            world.delete(o);
            if(hunger > 25){
                hunger = 35;
            } else {
                hunger = hunger + 10;
            }
            return true;
            
           } 
           
        }
        return false;
    }
    
    boolean eatWolves(World world){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           Object o = world.getTile(loc);
           if(o instanceof Wolf){
            world.delete(o);
            if(hunger > 15){
                hunger = 35;
            } else {
                hunger = hunger + 20;
            }
            return true;
            
           } 
           
        }
        return false;
    }
    boolean eatBerries(World world){
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           if(world.getTile(loc) instanceof BerryBush){
           world.delete(world.getTile(loc));
           world.setTile(loc, new Bush());
            if(hunger > 30){
                hunger = 35;
            } else {
                hunger = hunger + 5;
            }
            if(energy > 95){
                energy = 100;
            } else {
                energy += 5;
            }
           return true;
        } 
            
    }
          return false;     
    }

    void die(World world){
        if(hunger <= 0 || age >=50){
            Location current = world.getLocation(this);
            world.delete(this);
            world.setTile(current, new Carcass());
            
        }
    }
    void breed(World world){   
    if(age >15){            
    Location current = world.getLocation(this);

    // find Bear on the tiles around this rabbit
    Set<Bear> neighbours = world.getAll(Bear.class, world.getSurroundingTiles(current));
    if (neighbours.isEmpty()) return;                  // no partner nearby

    if (new Random().nextInt(100) < 5) {              // 5% chance to breed
        Set<Location> free = world.getEmptySurroundingTiles(current);
        if (free.isEmpty()) return;                    // no room for a baby
        List<Location> options = new ArrayList<>(free);
        Location next = options.get(new Random().nextInt(options.size()));
        world.setTile(next, new Bear());
     }

    }
}     







    @Override
    public DisplayInformation getInformation() {
        
        return new DisplayInformation(Color.white, "bear");
    }
    
}

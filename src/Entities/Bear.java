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

public class Bear extends Predator{

Location home;
int mateRecently = 0;

public Bear(){
    super(35, 50, false);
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
    void turn(World world){
        Location current = world.getLocation(this);
        world.delete(this);
        world.setTile(current, new FungiBear(this));
    }
    @Override 
    List<Object> targets(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 2);
        List<Object> avalible = new ArrayList<Object>();
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
            if(o instanceof Wolf || o instanceof FungiWolf){
                avalible.add(o);
                } else if(o instanceof Rabbit|| o instanceof FungiRabbit){
                    avalible.add(o);
                    }   else if(o instanceof Carcass || o instanceof FungiCarcass){
                        avalible.add(o);
                        } else if(o instanceof SmallCarcass || o instanceof SmallFungiCarcass){
                            avalible.add(o);
                             } else if(o instanceof BerryBush){
                                avalible.add(o);
                                } else if(o instanceof Raccoon){
                                    avalible.add(o);
                                }
                             
                                
        } 
        return avalible;

    }
    @Override
    Object species(World world){
        if(fungi == false){
            return new Bear();
        } else {
            return new FungiBear();
        }
    }
    
    @Override
    Object findTarget(World world){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        for(Location loc: area){
            
            Object o = world.getTile(loc);
            if(o instanceof Carcass){
                return o;
        } else if(o instanceof SmallCarcass){
            return o;
            } else if(o instanceof FungiCarcass){
                return o;
                } else if(o instanceof SmallFungiCarcass){
                    return o;
                    }else if(o instanceof Wolf){
                        return o;
                        } else if(o instanceof Rabbit){
                            return o;
                            } else if(o instanceof BerryBush){
                                return o;
                                } else if(o instanceof Raccoon){
                                    return o;
                                } 
                }
                return null;
    }

    
    @Override
    void moveTowardsTarget(World world, Object target) {
        //Bear is not allowed to leave terretory
        //If the bear is close to dying, it may leave it's terretory
        if(target == null) return; // No targets
       Location targetLocation = world.getLocation(target);
        if(distance(home, targetLocation) > 2 ) return;  //Out of reach
        super.moveTowardsTarget(world, target);
    }
   


    
       
    
    @Override
public void moveAccordingToEnergy(World world, int energy) {
    if(world.isNight()) return; // Bears are only active during the day
    Location current = world.getLocation(this);
    List<Location> options = new ArrayList<>();
    for (Location loc : world.getEmptySurroundingTiles(current)) {   // one step from the bear
        if (distance(loc, home) <= 1) {                              // stays inside its territory
            options.add(loc);
        }
    }
    if (options.isEmpty()) return;    
    if(energy <= new Random().nextInt(100)){
        return;
    }                               // nowhere to go this tick
    world.move(this, options.get(new Random().nextInt(options.size())));
}
       
    

    void killBear(World world){
        if(age <= 15){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current);
        
        for(Location loc: area){
           if(world.getTile(loc) instanceof Bear || world.getTile(loc) instanceof FungiBear){
            Object o = world.getTile(loc);
           world.delete(world.getTile(loc));
          if(o instanceof FungiBear){
            world.setTile(loc, new FungiCarcass());
          } else {
            world.setTile(loc, new Carcass());
          }
           return;
        } 
    }
}
    }
   
    
   

    
    @Override 
    boolean breed(World world, Object species){   
        Location current = world.getLocation(this);
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(area.isEmpty()) return false;
        if(mateRecently < 5){
            return false; // too soon to breed again
        }
        if(super.breed(world, species )== true) {
            if(age >15){
            
                List<Location> options = new ArrayList<>(area);
                Location next = options.get(new Random().nextInt(options.size()));
                if(fungi == true){
                world.setTile(next, new FungiBear());
                mateRecently = 0; 
                return true;
                } else {
                     world.setTile(next, new Bear());
                    mateRecently = 0; 
                    return true;
                }
                
            } else {
                killBear(world);
                return true;
            }
        }   
        return false;
}     







    @Override
    public DisplayInformation getInformation() {
        if(age <= 15 && fungi == true){
            return new DisplayInformation(Color.white, "bear-fungi-small");
        } else if(age > 15 && fungi == true){
            return new DisplayInformation(Color.white, "bear-fungi");
        } else if(age <= 15 && fungi == false){
            return new DisplayInformation(Color.white, "bear-small");
        } else {
            return new DisplayInformation(Color.white, "bear");
        }
       
    }
    
}

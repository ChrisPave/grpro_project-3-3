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
                        } else if(o instanceof BerryBush);
                            
        }
        return avalible;

    }
    @Override
    Object species(World world){
        return new Bear();
    }
    
    @Override
    Object findTarget(World world){
         Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 2);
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
                    } 
                }
                return null;
    }

    
    @Override
    void moveTowardsTarget(World world, Object target) {
        //Bear is not allowed to leave terretory
        //If the bear is close to dying, it may leave it's terretory
       Location targetLocation = world.getLocation(target);
        if(distance(home, targetLocation) > 1 && hunger < 30 ) return;  
        super.moveTowardsTarget(world, target);
    }
    //Opdater eat så den gør det samme som wolf for de andre dyr
    @Override
    boolean eat(World world, Object target){
        Location current = world.getLocation(this);
        if(findTarget(world) instanceof Carcass || findTarget(world) instanceof FungiCarcass){
            super.eat(world, target);
            if(hunger > 15){
                hunger = 35;
            } else {
                hunger = hunger + 20;
            }
            if(target instanceof FungiCarcass){
                if(fungi == true) return true;
                fungi = true;
                world.delete(this);
                world.setTile(current, new FungiBear(this));
            }
            return true;
        } else if(findTarget(world) instanceof SmallCarcass || findTarget(world) instanceof SmallFungiCarcass){
            super.eat(world, target);
            if(hunger > 25){
                hunger = 35;
            } else {
                hunger = hunger + 10;
            }
            if(target instanceof SmallFungiCarcass){
                if(fungi == true) return true;
                fungi = true;
                world.delete(this);
                world.setTile(current, new FungiBear(this));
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
    } else if(findTarget(world) instanceof Rabbit || findTarget(world) instanceof Wolf){
        super.eat(world, target);
        return true;
    } else {
         return false;
        }
       
    }
    

    
       
    
    @Override
public void moveAccordingToEnergy(World world, int energy) {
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
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(area.isEmpty()) return false;
        if(mateRecently < 5){
            return false; // too soon to breed again
        }
        if(super.breed(world, species )== true) {
            if(age >15){
            
                List<Location> options = new ArrayList<>(area);
                Location next = options.get(new Random().nextInt(options.size()));
                world.setTile(next, new Bear());
                mateRecently = 0; 
                return true;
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

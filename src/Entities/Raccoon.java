package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class Raccoon extends Predator {
    Location bushLocation;   
       public Raccoon(){
        super(35, 40, false);
    }

 
    @Override
    public void act(World world) {
        if (!world.contains(this)) return;
        age++;
        if (!world.isOnTile(this) && isBush(world.getTile(bushLocation))) {
            int time = world.getCurrentTime();
            if (time >= 10 && time <= 15) {
                reappear(world);
            }
            return;
        } else if(!world.isOnTile(this) && bushLocation != null && world.isTileEmpty(bushLocation)){
            
            world.setTile(bushLocation, this);
            bushLocation = null;
            return;
        } else {
            super.act(world);
        }
       
    }


    @Override
    public void moveAccordingToEnergy(World world, int energy) {
        if (world.isDay()){
            if(isInDanger(world)) return;
            flee(world);
            return;
            }
            if(isInDanger(world)) return; 
        int time = world.getCurrentTime();

        if (time <= 15) {
            if (!targets(world).isEmpty()) {
                super.hunt(world, 10);
                return;
            } else {
                super.moveAccordingToEnergy(world, energy); 
                return;  
            }
        } else { 
            flee(world);
        }
        }
    


    boolean isPredatorNearby(World world){
         Location current = world.getLocation(this);
    Set<Location> surrounding = world.getSurroundingTiles(current, 2);
    for(Location loc : surrounding){
       Object o = world.getTile(loc);
       if(o instanceof Bear || o instanceof Wolf){
        return true;
       }
        }
            return false;
    }
     boolean isInDanger(World world){
        if (isPredatorNearby(world) && distance(world.getLocation(this), jump(world)) > 1) {
            Location current = world.getLocation(this);
            Location safe = jump(world);
            if (safe != null && !safe.equals(current)) {
                world.move(this, safe);
                return true;
            }
        }
        return false;
    }

    @Override 
    void turn(World world){
        Location current =world.getLocation(this);
        world.delete(this);
        world.setTile(current, new FungiRaccoon(this));
    }

    @Override 
    List<Object> targets(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 10);
        List<Object> avalible = new ArrayList<Object>();
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
           if(o instanceof Carcass || o instanceof FungiCarcass){
            avalible.add(o);
           } else if(o instanceof SmallCarcass || o instanceof SmallFungiCarcass){
            avalible.add(o);
           }
                            
        }
        return avalible;

    }
     @Override
    Object species(World world){
        if(fungi == false){
            return new Raccoon();
        } else {
            return new FungiRaccoon();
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
                }
                }
                return null;
    }
    // Go to the nearest bush and hide in it
    void flee(World world){
        Location current = world.getLocation(this);
        if(bushLocation == null || !isBush(world.getTile(bushLocation))){
            bushLocation = findNearestBush(world, current); 
            if(bushLocation == null) return; 
        }
        if(distance(current, bushLocation) > 1){
            super.moveTowardsTarget(world, world.getTile(bushLocation));
            current = world.getLocation(this);
        }
        if(distance(current, bushLocation) <= 1){
            world.remove(this); 
        }
    }

    boolean isBush(Object o){
        return o instanceof Bush || o instanceof BerryBush;
    }
    
    Location findNearestBush(World world, Location current){
        Location nearest = null;
        int best = Integer.MAX_VALUE;
        for(Location loc : world.getSurroundingTiles(current, world.getSize())){
            if(isBush(world.getTile(loc))){
                int d = distance(current, loc);
                if(d < best){
                    best = d;
                    nearest = loc;
                }
            }
        }
        return nearest;
    }

  
    void reappear(World world){
        if(bushLocation == null) return;
        Set<Location> free = world.getEmptySurroundingTiles(bushLocation);
        if(free.isEmpty()) return; 
        List<Location> freeTiles = new ArrayList<>(free);
        Location next = freeTiles.get(new Random().nextInt(freeTiles.size()));
        world.setTile(next, this);
    }
    public Location jump(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 2);
        for(Location loc : surrounding){
            Object o = world.getTile(loc);
            if(o instanceof Bear || o instanceof Wolf){
                Location predator = world.getLocation(o);
                Set<Location> free = world.getSurroundingTiles(current, 2);
                List<Location> freeList = new ArrayList<Location>();
                for(Location location : free){
                    if(world.isTileEmpty(location)){
                        freeList.add(location);
                    }
                }

                int safe = distance(current, predator);
                Location next = current;
                for(Location l : freeList){
                    if(distance(predator, l) > safe){ 
                        safe = distance(predator, l);
                        next = l;
                    }
                }
                return next;
                
            }
            
           
        }
        return null;
    }
   
    @Override
    boolean breed(World world, Object species) {
        if(world.isDay()) return false;
       Location current = world.getLocation(this);
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(area.isEmpty()) return false;
        if(super.breed(world, species)==true){
             if(new Random().nextInt(100) > 15) return false; 
        List<Location> options = new ArrayList<Location>(area);
        Location next = options.get(new Random().nextInt(options.size()));
                world.setTile(next, new Raccoon());
                return true;
        }
        return false;
    }
    @Override
    public DisplayInformation getInformation() {
        if(age <= 10 && fungi == true){
            return new DisplayInformation(Color.white, "raccoon-fungi-small");
        } else if(age > 10 && fungi == true){
            return new DisplayInformation(Color.white, "raccoon-fungi");
        } else if(age <= 10 && fungi == false){
            return new DisplayInformation(Color.white, "raccoon-small");
        } else {
            return new DisplayInformation(Color.white, "raccoon");
        }
       
    }

}
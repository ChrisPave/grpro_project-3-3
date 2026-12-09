package Entities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class Racoon extends Predator {
    Bush myBush;
   public Racoon(){
        super(20, 40, false);
    }

@Override 
public void moveAccordingToEnergy(World world, int energy){
    if(isPredatorNearby(world) == true && jump(world) != null){
        world.move(this, jump(world));
    }
    if(world.getCurrentTime()==10 ){
       if(!world.isOnTile(this)){
            reappear(world);
        } else {
            super.hunt(world, (world.getSize() * world.getSize()));
        } 
            } else if(world.getCurrentTime() > 10 && world.getCurrentTime()< 15){
                super.hunt(world, (world.getSize()*world.getSize()));
                    } else if(world.getCurrentTime() > 15 && world.getCurrentTime() <= 20){
                        flee(world);
                        } else if(world.isDay()){
                                return; //Raccoons are not active during the day
                        }
    }
    boolean isPredatorNearby(World world){
         Location current = world.getLocation(this);
    Set<Location> surrounding = world.getSurroundingTiles(current, 2);
    for(Location loc : surrounding){
       Object o = world.getTile(loc);
       if(o instanceof Bear || o instanceof Wolf){
        return true;
       } else {
        return false;
       }
        }
            return false;
    }

    @Override 
    void turn(World world){
        Location current =world.getLocation(this);
        world.delete(this);
        world.setTile(current, new FungiRacoon(this));
    }

    @Override 
    List<Object> targets(World world){
        Location current = world.getLocation(this);
        Set<Location> surrounding = world.getSurroundingTiles(current, 2);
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
            return new Racoon();
        } else {
            return new FungiRacoon();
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
    void flee(World world){
        Location current = world.getLocation(this);
        if(myBush!=null){
            Location bushLocation=world.getLocation(myBush);
            if(distance(current, bushLocation)>1){
                super.moveTowardsTarget(world, bushLocation);
            } else {
                world.remove(this);
            }
        } else {
           Bush nearest = null;
           int best = Integer.MAX_VALUE;
           for(Location loc : world.getSurroundingTiles(current, (world.getSize() * world.getSize()))){
            Object o = world.getTile(loc);
            if(o instanceof Bush){
               int d = Math.max(Math.abs(loc.getX() - current.getX()),
                             Math.abs(loc.getY() - current.getY()));
            if (d < best) {
                best = d; 
                nearest = (Bush) o;
            }
            
           }
            
        }
        myBush = nearest;
        if(myBush == null){
            return;
        }
    super.moveTowardsTarget(world, myBush);
          Location currentLocation = world.getLocation(this);
             Location currentBushLocation = world.getLocation(myBush);
             Set<Location> surrounding = world.getSurroundingTiles(currentLocation);
             for(Location loc : surrounding){
                if(loc.equals(currentBushLocation) && world.isDay()){
                    world.remove(this);
                }
             }       
       }
    }
    void reappear(World world){
        Location bushLocation = world.getLocation(myBush);
        Set<Location> free = world.getEmptySurroundingTiles(bushLocation);
        List<Location> freeTiles = new ArrayList(free);
        int r = new Random().nextInt(freeTiles.size());
        Location next = freeTiles.get(r);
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

                int safe = 1;
                Location next = current;
                for(Location l : freeList){
                    if(distance(predator, l) > safe){
                        safe = distance(current, l);
                        next = l;
                    }
                } 
                return next;
                
            }
            
           
        }
        return null;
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

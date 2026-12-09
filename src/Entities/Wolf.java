package Entities;
import java.awt.Color;
import java.io.ObjectInput;
import java.io.ObjectInputFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;


public class Wolf extends Animal{
    Pack pack;
    boolean isLeader;
    
    

    public Wolf(Pack pack) {
    super(30, 45, false);
    this.pack = pack;
    pack.addWolf(this);
}


   @Override
public void act(World world) {
      age++;
    if (!world.contains(this)&& Pack.containsWOlf(this)){
        pack.removeWolf(this);
        return;
    }
    isLeader();
    if (!world.isOnTile(this)) {         // is the wolf inside the den?
        if (world.isDay()) {
            leaveDen(world);              // Morning the wolf leaves the den
        } else {
            breed(world, species(world));                 // During the night a puppy has a chance to be born
        }
        return;                           // a wolf in the den does nothing else
    }
    wolfFight(world);
    if (!world.contains(this)) return;    // the wolf died
        
    if(pack.getDen() != null && distance(world.getLocation(this), pack.getDen().DenLocaion(world)) <= 1 && world.isNight()){
        enterDen(world);  // if the wolf is near the den at night, it goes inside
    } else {
       super.act(world);
    }
   
    
       
       
    
       
        
       
}
@Override 
void updateEnergy(World world){
    energy = 70 + hunger;
}
void becomeInfected(World world){
    FungiWolf infected = new FungiWolf(this);
    pack.replaceWolf(this, infected);
    if(world.isOnTile(this)){
         Location l = world.getLocation(this);
         world.delete(this);
         world.setTile(l, infected);
    } else {
        world.delete(this);
        world.add(infected);
    }
   

}
boolean isLeader(){
    if(pack.getLeader() == this){
        return true;
    } else {
        return false;
    }
}
@Override
 Object species(World world){
        if(fungi == false){
            return new Wolf(pack);
        } else {
            return new FungiWolf(pack);
        }
    }
    

   
    @Override
     boolean eat(World world, Object target){
        if(target == null ||!world.contains(target) || !world.isOnTile(target)) return false;
        if(distance(world.getLocation(this), world.getLocation(target)) > 1) return false;  // target is too far away
        if(findTarget(world) instanceof Rabbit || findTarget(world) instanceof FungiRabbit){
            super.eat(world, target);
            return true;   
                } else if(findTarget(world) instanceof Bear || findTarget(world) instanceof FungiBear){
                    if(pack.packSize() > 5){
                        super.eat(world, target);
                        return true;
                    }
                    } else if(findTarget(world) instanceof Carcass || findTarget(world) instanceof FungiCarcass){
                        super.eat(world, target);
                        if(hunger > 10){
                            for(Wolf w : pack.getWolves()){
                                w.hunger = 30;
                            }
                        } else {
                            for(Wolf w : pack.getWolves()){
                                w.hunger = hunger + 20;
                            }
                        }
                        if(findTarget(world) instanceof FungiCarcass){
                            if(fungi == true) return true;
                            fungi = true;
                           int r = new Random().nextInt(pack.packSize());
                           List<Wolf> w = new ArrayList<Wolf>(pack.getWolves());
                          for(int i = 0; i <= r; i++){
                             int random = new Random().nextInt(pack.packSize());
                             Wolf x = w.get(random);
                             x.becomeInfected(world);
                          }

                            return true;
                           }
                          
                        
                    } else if(findTarget(world) instanceof SmallCarcass || findTarget(world) instanceof SmallFungiCarcass){
                        super.eat(world, target);
                        if(hunger > 20){
                            for(Wolf w : pack.getWolves()){
                                w.hunger = 30;
                            }
                        } else {
                            for(Wolf w : pack.getWolves()){
                                w.hunger = hunger + 10;
                            }
                        }
                        if(findTarget(world) instanceof SmallFungiCarcass){
                            if(fungi == true) return true;
                            fungi = true;
                             int r = new Random().nextInt(pack.packSize());
                           List<Wolf> w = new ArrayList<Wolf>(pack.getWolves());
                           for(int i = 0; i<= r; i++){
                             int random = new Random().nextInt(pack.packSize());
                             Wolf x = w.get(random);
                            x. becomeInfected(world);
                        }
                    }

               
        
        return true;
       
    }
     return false;
     }
            


        
     
 

    

    // The leader walks around randomly, the other wolves follow the leader
@Override
void moveAccordingToEnergy(World world, int energy) {
    if (world.isNight() && pack.getDen() != null) {
        super.moveTowardsTarget(world, pack.getDen());   // night: every wolf goes home
        return;
    }
    Wolf leader = pack.getLeader();
    if (leader == null || !world.contains(leader)) return;

    if (leader != this) {
        if(!world.isOnTile(leader)){
            super.moveAccordingToEnergy(world, energy);
            return;
        } 
        super.moveTowardsTarget(world, leader);      // The pack goes to the leader
        return;
    }
    // From here on, this wolf is the leader
    if (!isPackTogether(world)) {
        return;                                // Leader waits for pack
    }
     if (pack.getDen() == null) {               // NEW: no den yet → build one
        buildDen(world);
    }
    Object prey = findTarget(world);            // Hunts for prey if the pack is together
    if (prey != null) {
        super.moveTowardsTarget(world, prey);
    } else {
        super.moveAccordingToEnergy(world, energy);  //Nothing to hunt, move randomly
    }
}
    boolean isPackTogether(World world) {
        Location leaderLocation = world.getLocation(this);
        for (Wolf w : pack.getWolves()) {
            if (world.contains(w) && world.isOnTile(w)) {
                if (distance(world.getLocation(w), leaderLocation) > 2) {
                    return false;                  // one wolf is too far away
                }
            }
        }
    return true;
    }
   
        @Override
        Object findTarget(World world) {
        Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 10);   // all tiles within 10 steps
            Object nearest = null;
            int best = Integer.MAX_VALUE;
            for (Location l : area) {
                Object o = world.getTile(l);
                if (o instanceof Carcass || o instanceof SmallCarcass || o instanceof FungiCarcass || o instanceof SmallFungiCarcass || o instanceof Rabbit || (hunger <= 15 && o instanceof Bear)) {
                    int d = distance(l, current);
                    if (d < best) {
                        best = d;
                        nearest = o;
                    }
                }
            }
            return nearest;
        }

    // Number of steps between two tiles
    

       
        // Wolf loses energy every act / day
        
        // Wolf increases age by 1 each act / day
       
        // Remove the wolf from the world if it has no energy or is too old
       
       @Override
        boolean breed(World world, Object species) {
            int wolvesInDen = 0;
            for (Wolf w : pack.getWolves()) {
            if (world.contains(w) && !world.isOnTile(w)) {
            wolvesInDen++;
        }
    }
            if (wolvesInDen < 2) return false;
            if (new Random().nextInt(100) >= 5) return false;  // 5% chance

            world.add(new Wolf(pack));                   // the pup is born inside the den
            return true;
}
          
       
    void buildDen(World world) {
        Location current = world.getLocation(this);
        if (world.containsNonBlocking(current)) {
            return;                       // grass or a hole is here, try again next step
            }
        WolfDen den = new WolfDen(pack);
            world.setTile(current, den);
            pack.setDen(den);                 // now the whole pack shares this den
    }
            // At night: if the wolf is within the 8 tiles around the den, it goes inside
    void enterDen(World world) {
        WolfDen den = pack.getDen();
        if (den == null || !world.isNight()) return;
        if (distance(world.getLocation(this), world.getLocation(den)) <= 1) {
            world.remove(this);
        }
    }
    void leaveDen(World world) {
        WolfDen den = pack.getDen();
        if (den == null) return;
            Set<Location> free = world.getEmptySurroundingTiles(world.getLocation(den));
        if (free.isEmpty()) return;                // no room, try again next step
            List<Location> options = new ArrayList<>(free);
            world.setTile(options.get(new Random().nextInt(options.size())), this);
    }

    void wolfFight(World world){
        //If there is a wolf from another pack nearby, they fight
        if(world.isDay()==true){
              Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 1);
        for(Location loc: area){
            Object o = world.getTile(loc);
            if(o instanceof Wolf && this.pack != ((Wolf) o).pack){
                Wolf otherWolf = (Wolf) o;
               if(new Random().nextInt(100) < 50){
                
                   world.delete(this);
                   pack.removeWolf(this);
                   world.setTile(current, new Carcass());
                   
                   return;
               } else {
                     world.delete(otherWolf);
                     otherWolf.pack.removeWolf(otherWolf);
                     world.setTile(loc, new Carcass());
               }
            }
               }
            }
                      
        }
        @Override
        void die(World world, Object species){
            if(age >= maxAge || hunger <= 0){
            super.die(world, species);
            pack.removeWolf(this);
            }
        }
      
     @Override
    public DisplayInformation getInformation() {
        if(isLeader() == true){
            return new DisplayInformation(Color.gray, "wolf-leader");
        } else if(age <= 10 && isLeader() == false){
            return new DisplayInformation(Color.gray, "wolf-small");
        } else {
            return new DisplayInformation(Color.gray, "wolf");
        }
        
    }
}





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
    super(30, 45);
    this.pack = pack;
    pack.addWolf(this);
}


   @Override
public void act(World world) {
      age++;
    if (!world.contains(this)) return;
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
boolean isLeader(){
    if(pack.getLeader() == this){
        return true;
    } else {
        return false;
    }
}
@Override
 Object species(World world){
        return this;
    }
    

   
    @Override
     boolean eat(World world, Object target){
        if(target == null ||!world.contains(target) || !world.isOnTile(target)) return false;
        if(distance(world.getLocation(this), world.getLocation(target)) > 1) return false;  // target is too far away
        if(findTarget(world) instanceof Bear){
            super.eat(world, target);
            for(Wolf w : pack.getWolves()){
                if(w.hunger > 15){
                    w.hunger = 30;
                } else {
                    w.hunger = w.hunger + 15;
                }
           
        } 
        return true;
    } else if(findTarget(world) instanceof Rabbit){
            super.eat(world, target);
            for(Wolf w : pack.getWolves()){
                if(w.hunger > 20){
                    w.hunger = 30;
                } else {
                    w.hunger = w.hunger + 10;
                }
           
        }
        return true;
       
    }
     return false;
     }
            


        
     
 

    

    // The leader walks around randomly, the other wolves follow the leader
@Override
void moveAccordingToEnergy(World world, int energy, Location actorLocation) {
    if (world.isNight() && pack.getDen() != null) {
        super.moveTowardsTarget(world, pack.getDen());   // night: every wolf goes home
        return;
    }
    Wolf leader = pack.getLeader();
    if (leader == null || !world.contains(leader)) return;

    if (leader != this) {
        if(!world.isOnTile(leader)){
            super.moveAccordingToEnergy(world, energy, actorLocation(world));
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
        super.moveAccordingToEnergy(world, energy, actorLocation(world));  //Nothing to hunt, move randomly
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
                if (o instanceof Rabbit || (hunger <= 15 && o instanceof Bear)) {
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
        if (pack.getLeader() != this) return false;      // only the leader rolls the dice
            int wolvesInDen = 0;
            for (Wolf w : pack.getWolves()) {
            if (world.contains(w) && !world.isOnTile(w)) {
            wolvesInDen++;
        }
    }
            if (wolvesInDen < 2) return false;
            if (new Random().nextInt(100) >= 50) return false;  // 10% chance

            world.add(new Wolf(pack));                   // the pup is born inside the den
            return true;
}
           @Override
        Location actorLocation(World world) {
            return world.getLocation(this);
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
        //If there is a smaller wolf pack nearby, the wolf pack will attack it and kill the smaller pack
        if(world.isDay()==true){
              Location current = world.getLocation(this);
        Set<Location> area = world.getSurroundingTiles(current, 1);
        for(Location loc: area){
            Object o = world.getTile(loc);
            if(o instanceof Wolf && this.pack != ((Wolf) o).pack){
                Wolf otherWolf = (Wolf) o;
               if(new Random().nextInt(100) < 10){
                   world.delete(this);
                   pack.removeWolf(this);
                   return;
               } else {
                     world.delete(otherWolf);
                     otherWolf.pack.removeWolf(otherWolf);
               }
            }
               }
            }
                      
        }
        @Override
        void die(World world){
            if(age >= maxAge || hunger <= 0){
            super.die(world);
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





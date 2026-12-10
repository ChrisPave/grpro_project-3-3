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

abstract class Entities implements Actor, DynamicDisplayInformationProvider {
    protected int age = 0;
    protected int maxAge;

    public Entities(int maxAge) {
        this.maxAge = maxAge;
         
    }
    

    public void act(World world){
        incrementAge(world);
        die(world);

    }
    public void die(World world){
        if(age >= maxAge){
            world.delete(this);
        }
    }

    public void incrementAge(World world) {
        age++;
    }
    

    





public static Set<Location> getNonBlockingTiles(World world) {
        Set<Location> free = new HashSet<>();
        int size = world.getSize();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Location l = new Location(x, y);
                if (!world.containsNonBlocking(l)) {
                    free.add(l);
                }
            }
        }
        return free;
    }

    // Chooses a random free tile
    public static Location randomNonBlockingTile(World world) {
        List<Location> free = new ArrayList<>(getNonBlockingTiles(world));
        if (free.isEmpty()) return null;
        Random r = new Random();
        int index = r.nextInt(free.size());   // random index, 0 to size-1
        Location chosen = free.get(index);    // the tile at that index
        return chosen;
    }

    public static Set<Location> getBlockingTiles(World world) {
        Set<Location> free = new HashSet<>();
        int size = world.getSize();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Location l = new Location(x, y);
                if (world.isTileEmpty(l)) {
                    free.add(l);
                }
            }
        }
        return free;
    }

    // Chooses a random free tile
    public static Location randomBlockingTile(World world) {
        List<Location> free = new ArrayList<>(getBlockingTiles(world));
        if (free.isEmpty()) return null;
        Random r = new Random();
        int index = r.nextInt(free.size());   // random index, 0 to size-1
        Location chosen = free.get(index);    // the tile at that index
        return chosen;
    }
}






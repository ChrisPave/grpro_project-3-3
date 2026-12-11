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

/**
 * Fælles abstrakt superklasse for alt, der lever i simulationen: dyr, planter
 * og ådsler. Klassen holder styr på alder og maksimal alder og har fælles
 * metoder til at finde ledige felter.
 */
abstract class Entities implements Actor, DynamicDisplayInformationProvider {
    /**
     * Antal ticks objektet har levet.
     */
    protected int age = 0;
    /**
     * Den alder, hvor objektet dør.
     */
    protected int maxAge;

    /**
     * Opretter et objekt med en given maksimal alder.
     *
     * @param maxAge den alder, hvor objektet dør
     */
    public Entities(int maxAge) {
        this.maxAge = maxAge;
         
    }
    

    /**
     * Objektet ældes ét tick og dør, hvis det har nået sin maksimale alder.
     *
     * @param world den verden, objektet lever i
     */
    public void act(World world){
        incrementAge(world);
        die(world);

    }
    /**
     * Fjerner objektet fra verden, hvis det har nået sin maksimale alder.
     *
     * @param world den verden, objektet lever i
     */
    public void die(World world){
        if(age >= maxAge){
            world.delete(this);
        }
    }

    /**
     * Øger objektets alder med 1.
     *
     * @param world den verden, objektet lever i
     */
    public void incrementAge(World world) {
        age++;
    }
    

    





/**
 * Finder alle felter i verden, hvor der ikke ligger et ikke-blokerende
 * objekt, fx græs eller et hul.
 *
 * @param world den verden, der søges i
 * @return mængden af felter uden ikke-blokerende objekt
 */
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
    /**
     * Vælger et tilfældigt felt uden ikke-blokerende objekt. Alle ledige felter
     * har lige stor sandsynlighed for at blive valgt.
     *
     * @param world den verden, der søges i
     * @return et tilfældigt ledigt felt, eller {@code null} hvis der ikke er nogen
     */
    public static Location randomNonBlockingTile(World world) {
        List<Location> free = new ArrayList<>(getNonBlockingTiles(world));
        if (free.isEmpty()) return null;
        Random r = new Random();
        int index = r.nextInt(free.size());   // random index, 0 to size-1
        Location chosen = free.get(index);    // the tile at that index
        return chosen;
    }

    /**
     * Finder alle felter i verden, hvor der ikke står et blokerende objekt,
     * fx et dyr eller en busk.
     *
     * @param world den verden, der søges i
     * @return mængden af felter uden blokerende objekt
     */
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
    /**
     * Vælger et tilfældigt felt uden blokerende objekt. Alle ledige felter har
     * lige stor sandsynlighed for at blive valgt.
     *
     * @param world den verden, der søges i
     * @return et tilfældigt ledigt felt, eller {@code null} hvis der ikke er nogen
     */
    public static Location randomBlockingTile(World world) {
        List<Location> free = new ArrayList<>(getBlockingTiles(world));
        if (free.isEmpty()) return null;
        Random r = new Random();
        int index = r.nextInt(free.size());   // random index, 0 to size-1
        Location chosen = free.get(index);    // the tile at that index
        return chosen;
    }
}






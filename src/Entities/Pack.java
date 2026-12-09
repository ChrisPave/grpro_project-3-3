package Entities;


import java.util.*;


public class Pack {
    private static List<Wolf> wolves;
    private WolfDen den;
    // Constructor to initialize the pack with an empty list of wolves
    public Pack() {
        this.wolves = new ArrayList <>();
    }
    
    // Add a wolf to the pack
    public void addWolf(Wolf wolf) {
        wolves.add(wolf);
    }
    // Remove a wolf from the pack
    public void removeWolf(Wolf wolf) {
        wolves.remove(wolf);
    }
    public void replaceWolf(Wolf newWolf, Wolf oldWolf){

    wolves.remove(newWolf);             
    int i = wolves.indexOf(oldWolf);
    if (i >= 0) wolves.set(i, newWolf);  // same position, so a leader stays leader
    else wolves.add(newWolf);

    }
    public static boolean containsWOlf(Wolf wolf){
        if(wolves.contains(wolf)){
            return true;
        } else {
            return false;
        }
    }
    // Get the list of wolves in the pack
    public List<Wolf> getWolves() {
        return wolves;
    }
    public Wolf getLeader() {
    if (wolves.isEmpty()) return null;
        return wolves.get(0);
    }
     WolfDen getDen() {
    return den;
    }
    public void setDen(WolfDen den) {
    this.den = den;
    }
    protected int packSize(){
        return wolves.size();
    }
}







package Entities;


import java.util.*;

/** Klassen pack holder styr ulves adfærd, som har med deres flok at gøre
 * en flok er en arrayList af ulve
 * Klassen kan følgende
 * <ol>
 * <li> fjerne ulve fra flokke </li>
 * <li> tilføje ulve til flokken</li>
 * <li> rstatte ulve i flokken med andre ulve</li>
 * <li> returnere en liste med ulve i flokken</li>
 * <li>fortælle om en given ulv er leder af flokken </li>
 * <li> bestemme et hul til at være ejet af flokken</li>
 * <li> returnere mængden af ulve i flokken</li>
 * </ol>
 */
public class Pack {
    /**Arrayliste som indeholder alle ulve i flokken */
    private  List<Wolf> wolves;
    private WolfDen den;
    /**Konstruktøren opretter en tom arrayliste af ulve */
    public Pack() {
        this.wolves = new ArrayList <>();
    }
    
    /**Tilføjer en ny ulv til flokken
     * @param wolf ulven som skal tilføjes
     */
    public void addWolf(Wolf wolf) {
        wolves.add(wolf);
    }
    /**Tilføjer en ulv til flokken
     * @param wolf den ulv som skal tilføjes
     */
    public void removeWolf(Wolf wolf) {
        wolves.remove(wolf);
    }
    /**Erstatter en ulv med en anden i flokken
     * @param oldWolf den ulv som skal erstattes
     * @param newWOlf den ulv som bliver indsat på den gamles plads
     */
    public void replaceWolf(Wolf oldWolf, Wolf newWolf){
        wolves.remove(newWolf);
        int i = wolves.indexOf(oldWolf);
        if (i >= 0) wolves.set(i, newWolf); 
        else wolves.add(newWolf);
    }
    
    
    /** Returnerer listen af ulve i flokken
     * @return en liste med alle ulve i flokken
     */
    public List<Wolf> getWolves() {
        return wolves;
    }
    /** Returnerer lederen af flokken
     * @return ingenting, hvis flokken er tom, ellers ulven på index 0, som er lederen
     */
    public Wolf getLeader() {
    if (wolves.isEmpty()) return null;
        return wolves.get(0);
    }
    /** retuerner flokkens hule
     * @return flokkens hule
     */
     WolfDen getDen() {
    return den;
    }
    /**Sætter en hule til at være flokkens egen
     * @param den som er hulen
     */
    public void setDen(WolfDen den) {
    this.den = den;
    }
    /** returnerer størrelsen på flokken
     * @return størrelsen på flokken
     */
    protected int packSize(){
        return wolves.size();
    }
}







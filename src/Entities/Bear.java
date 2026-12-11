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
/**Bjørnen er et territorielt rovdyr, som går på jagt.
 * Bjørnen jager andre dyr og ådsler, samt bær
 * Det er et meget territorielt dyr, og bevæger sig derfor kun indenfor dets territorium
 * Det er kun aktivt om dagen, om natten kan en bjørn ikke bevæge sig
*/
public class Bear extends Predator{
/** home er bjørnens hjem, som er bestemt af hvor på verdenen den er placeret i starten af simulationen
 * Bjørnen kan kun bevæge sig i de omkringliggende felter fra dens hjem
 */
Location home;
/** Feltet bestemmer hvornår bjørnen må parre sig igen */
int mateRecently = 0;
/** Konstruktøren bestemmer bjørnens felter
 * hunger er bjørnens er bjørnens sult, som bestemmer hvor mange ticks en bjørn kan gå uden at spise
 * maxAge er bjørnens maximale levealder på 50 bestemmer. Bjørnen dør når den når denne alder
 * fungi er falsk, og bestemmer om dyret har svamp eller ej
 */ 
public Bear(){
    super(35, 50, false);
}
    
/** Act bestemmer i hvilken rækkefølge bjørnenes metoder eksekveres.
     * <ol>
     * <li> Hvis ikke bjørnen har et hjem, bestemmes dette af feltet bjørnen står på. </li>
     * <li> Sætter bjørnens alder op med 1 </li>
     * <li> Sætter materecently op med 1</li>
     * <li> kalder på Animals metoder </li>
     * </ol>
     * @param world som er verdenen bjørnen lever i
     */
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

        }
/** transformerer bjørnen til en FungiBear
 * Bjørnen slettes, FungiBear sættes på samme plads, og kopierer bjørnens felter
 * @param world verdenen som bjørnen lever i
 */
    @Override 
    void turn(World world){
        Location current = world.getLocation(this);
        world.delete(this);
        world.setTile(current, new FungiBear(this));
    }
    /**Tjekker felterne rundt om bjørnen med en radius på 2, og returnerer en liste med spiselige objekter, som er indenfor rækkevidde af bjørnen, til superklassen Predator
     * @param world som er verdenen bjørnen lever i
     * @return en liste med entities, som ligger indenfor rækkevidde af bjørnen
     */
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
    /** Returnerer bjørnens art, til superklasserne
     * @param world som er verdenen bjørnen lever i
     * @return new Bear(), hvis bjørnen ikke har svamp, new FungiBear, hvis bjørnen har svamp
     */
    @Override
    Object species(World world){
        if(fungi == false){
            return new Bear();
        } else {
            return new FungiBear();
        }
    }
    /** tjekker de omkringliggende felter, og returner det første spiselige objekt bjørnen støder på
     * @param world som er verdenen bjørnen lever i
     * @return objektet som bjørnen skal spise, hvis der er et i de omkringliggende felter, null hvis ikke.
     */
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
                return null; //Ingen mad i området
    }

    /** Rykker bjørnen tættere på et givent mål
     * Metoden bruger superklassens moveTowardsTarget til at finde den korteste distance til målet, og rykke bjørnen mod dette
     * Hvis målet er mere end 2 felter væk fra hjemmet, rykker bjørnen sig ikke, da dette er udenfor dets territorium
     * @param world som er verdenen bjørnen lever i
     * @param target som er målet bjørnen bliver rykket imod
     */
    @Override
    void moveTowardsTarget(World world, Object target) {
        
        if(target == null) return; // Intet mål
       Location targetLocation = world.getLocation(target);
        if(distance(home, targetLocation) > 2 ) return;  //Udenfor rækkevidde
        super.moveTowardsTarget(world, target);
    }
   


    
       
    /** Bjørnen bevæger sig rundt på verdenen
     * Hvis det er nat, eller der ikke er nogle ledige felter bevæger bjørnen sig ikke
     * Bjørnen bevæger sig kun, hvis dens energi er højere end et tilfældigt tal mellem 0-99
     * @param world som er verdenen bjørnen lever i
     * @param energy som er bjørnens energi-niveau(65-100)
     */
    @Override
public void moveAccordingToEnergy(World world, int energy) {
    if(world.isNight()) return; // Bjørne er kun aktive om dagen
    Location current = world.getLocation(this);
    List<Location> options = new ArrayList<>();
    for (Location loc : world.getEmptySurroundingTiles(current)) {   
        if (distance(loc, home) <= 1) {  //Tomme felter som er indenfor bjørnens territorium
            options.add(loc);
        }
    }
    if (options.isEmpty()) return;    //Ingen ledige felter
    if(energy <= new Random().nextInt(100)){
        return;
    }                               
    world.move(this, options.get(new Random().nextInt(options.size())));
}
       
    
/** Hvis bjørnen er 15 ticks eller yngre, kan den ikke formere sig, og dræber derfor bjørne, som trækker sig ind på dets territorium
 * Hvis Bjørnen er 15 ticks eller yngre tjekker de omkringliggende felter. Hvis der er en anden bjørn, dræbes den
 * @param world som er verdenen bjørnen lever i
 */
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
   
    
   

    /** Hvis bjørnen ikke har formeret sig indenfor de sidste 5, og der er ledige pladser rundt om bjørnen , kalder den på super.breed()
     * Hvis ikke der er plads til en ny bjørn, stoppes metoden
     * Hvis super.breed() returnerer sand, er der en anden bjørn i de omkringliggende felter. Hvis bjørnen er over 15 ticks gammel, placerer den en ny bjørn på et omkringliggende felt
     * mateRecently sættes til 0
     * Hvis bjørnen har svamp, placeres en ny FungiBear i stedet
     * Hvis bjørnen er 15 ticks eller yngre, kaldes killBear() i stedet
     * @param world som er verdenen bjørnen lever i
     * @param species Bjørnens egen art
     * @return sand hvis bjørnen formerer sig eller dræber den anden bjørn. falsk hvis ikke
     * 
    */
    @Override 
    boolean breed(World world, Object species){   
        Location current = world.getLocation(this);
        Set<Location> area = world.getEmptySurroundingTiles(current);
        if(area.isEmpty()) return false;
        if(mateRecently < 5){
            return false; // Bjørnen kan ikke formere sig igen endnu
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
                
            } else { //Bjørnen er under 15
                killBear(world);
                return true;
            }
        }   
        return false; //Bjørnen gjorde ikke noget
}     






/** bestemmer bjørnens udseende, afhænigt af dens alder og om den er smittet med svamp
 * <ol>
 * <li> bear-fungi-small hvis bjørnen er under 15 og har svamp </li>
 * <li> bear-fungi hvis bjørnen er over 15 og har svamp </li>
 * <li> bear-small hvis den er under 15 og ikke har svamp </li>
 * <li> bear hvis den er over 15 og ikke har svamp </li>
 * </ol>
     * @return visningsinformation, med billedet, som repræsenterer bjørnens tilstand
     * 
     */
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

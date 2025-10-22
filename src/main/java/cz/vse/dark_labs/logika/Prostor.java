package cz.vse.dark_labs.logika;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Třída Prostor - popisuje jednotlivé prostory (místnosti) hry
 * "Prostor" reprezentuje jedno místo (místnost, prostor, ..) ve scénáři hry.
 * Prostor může mít sousední prostory připojené přes východy. Pro každý východ
 * si prostor ukládá odkaz na sousedící prostor.
 *
 * @author Michael Kolling, Lubos Pavlicek, Jarmila Pavlickova, Jakub Malický
 * @version pro školní rok 2024/2025
 */
public class Prostor {

    private String nazev;
    private String popis;
    private Set<Prostor> vychody;   // obsahuje sousední místnosti
    private Map<String, Vec> veci;

    /**
     * Vytvoření prostoru se zadaným popisem.
     * @param nazev nazev prostoru, jednoznačný identifikátor, jedno slovo nebo víceslovný název bez mezer.
     * @param popis Popis prostoru.
     */
    public Prostor(String nazev, String popis) {
        this.nazev = nazev;
        this.popis = popis;
        vychody = new HashSet<>();
        veci = new HashMap();
    }

    /**
     * Metoda, která do prostoru přidává věc.
     * @param vec Věc, která má být přidána.
     */
    public void pridejVec(Vec vec) {
        veci.put(vec.getNazev(), vec);
    }

    /**
     * Metoda, která říká, zda li se věc v prostoru nachází.
     * @param jmenoVeci název věci
     * @return true/false
     */
    public boolean obsahujeVec (String jmenoVeci) {
        return veci.containsKey(jmenoVeci);
    }

    /**
     * Metoda, která odebere věc z prostoru
     * @param jmenoVeci název věci
     * @return odebraná věc (null)
     */
    public Vec vyberVec (String jmenoVeci) {
        Vec nalezenaVec;
        if (veci.containsKey(jmenoVeci)) {
            nalezenaVec = veci.get(jmenoVeci);
            if (nalezenaVec.isPrenositelna() ) {
                veci.remove(jmenoVeci);
                return nalezenaVec;
            }
            return null;
        }
        return null;
    }

    /**
     * Metoda, která nalézá věc v prostoru
     * @param jmenoVeci název věci
     * @return pointer na nalezenou věc.
     */
    public Vec oznacVec (String jmenoVeci) {
        Vec nalezenaVec;
        if (veci.containsKey(jmenoVeci)) {
            nalezenaVec = veci.get(jmenoVeci);
            return nalezenaVec;
        }
        return null;
    }

    /**
     * Definuje východ z prostoru (sousední/vedlejsi prostor).
     * @param vedlejsi prostor, který sousedi s aktualnim prostorem.
     */
    public void setVychod(Prostor vedlejsi) {
        vychody.add(vedlejsi);
    }

    /**
     * Metoda equals pro porovnání dvou prostorů.
     * @param o object, který se má porovnávat s aktuálním
     * @return hodnotu true, pokud má zadaný prostor stejný název, jinak false
     */  
    @Override
    public boolean equals(Object o) {
        // porovnáváme zda se nejedná o dva odkazy na stejnou instanci
        if (this == o) {
            return true;
        }
        // porovnáváme jakého typu je parametr 
        if (!(o instanceof Prostor)) {
            return false;    // pokud parametr není typu Prostor, vrátíme false
        }
        // přetypujeme parametr na typ Prostor 
        Prostor druhy = (Prostor) o;

        //metoda equals třídy java.util.Objects porovná hodnoty obou názvů. 
        //Vrátí true pro stejné názvy a i v případě, že jsou oba názvy null,
        //jinak vrátí false.

       return (Objects.equals(this.nazev, druhy.nazev));
    }

    /**
     * metoda hashCode vraci ciselny identifikator instance, ktery se pouziva
     * pro optimalizaci ukladani v dynamickych datovych strukturach. Pri
     * prekryti metody equals je potreba prekryt i metodu hashCode. Podrobny
     * popis pravidel pro vytvareni metody hashCode je u metody hashCode ve
     * tride Object
     */
    @Override
    public int hashCode() {
        int vysledek = 3;
        int hashNazvu = Objects.hashCode(this.nazev);
        vysledek = 37 * vysledek + hashNazvu;
        return vysledek;
    }
      

    /**
     * Vrací název prostoru (byl zadán při vytváření prostoru jako parametr
     * konstruktoru)
     * @return název prostoru
     */
    public String getNazev() {
        return nazev;       
    }

    /**
     * Vrací "dlouhý" popis prostoru, který může vypadat následovně: Jsi v
     * mistnosti/prostoru vstupni hala budovy VSE na Jiznim meste. vychody:
     * chodba bufet ucebna
     * @return Dlouhý popis prostoru
     */
    public String dlouhyPopis() {
        return "Jsi v mistnosti/prostoru: " + nazev + " (" + popis + ")" +".\n"
                + popisVychodu() + "\n" + popisVeci();
    }

    /**
     * Vrací textový řetězec, který popisuje sousední východy.
     * @return Popis východů - názvů sousedních prostorů
     */
    private String popisVychodu() {
        String vracenyText = "Východy:";
        for (Prostor sousedni : vychody) {
            vracenyText += " " + sousedni.getNazev() + ",";
        }
        return vracenyText;
    }

    /**
     * Vrací textový řetězec, který popisuje věci, které se v prostoru nachází
     * @return popis věcí
     */
    private String popisVeci() {
        String vracenyText = "Věci:";
        for (Vec vec : veci.values()) {
            vracenyText += " " + vec.getNazev() + ",";
        }
        return vracenyText;
    }

    /**
     * Vrací prostor, který sousedí s aktuálním prostorem a jehož název je zadán
     * jako parametr. Pokud prostor s udaným jménem nesousedí s aktuálním
     * prostorem, vrací se hodnota null.
     * @param nazevSouseda Jméno sousedního prostoru (východu)
     * @return Prostor, který se nachází za příslušným východem, nebo hodnota null, pokud prostor zadaného jména není sousedem.
     */
    public Prostor vratSousedniProstor(String nazevSouseda) {
        List<Prostor>hledaneProstory = 
            vychody.stream()
                   .filter(sousedni -> sousedni.getNazev().equals(nazevSouseda))
                   .collect(Collectors.toList());
        if(hledaneProstory.isEmpty()){
            return null;
        }
        else {
            return hledaneProstory.get(0);
        }
    }

    public Collection<Prostor> getVychody() {
        return vychody;
    }
}

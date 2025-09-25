package cz.vse.dark_labs.logika;

import java.util.*;

/**
 *  Class Batoh - třída představující batoh (inventář) ve hře.
 *  Tato třída inicializuje kapacitu batohu
 *  a seznam věcí, které obsahuje.
 *
 *@author     Jakub Malický
 *@version    pro akademický rok 2024/2025
 */
public class Batoh {
    private int kapacita = 3;
    private Map<String, Vec> obsahBatohu;

    /**
     * Konstruktor třídy, který vytvoří obsah batohu.
     */
    public Batoh() {
        obsahBatohu = new HashMap<>();
    }

    /**
     * Metoda, která kontroluje, zda li se věc do batohu vejde.
     * a podle toho ji přidá nebo ne.
     * @param vec
     * @return true (pokud se věc vejde), false (pokud se nevejde)
     */
    public boolean pridejVec(Vec vec) {
        if (obsahBatohu.size() < kapacita) {
            obsahBatohu.put(vec.getNazev(), vec);
            return true;
        }
        return false;
    }

    /**
     * Metoda, která kontroluje, jestli je věc v batohu.
     * @param jmenoVeci
     * @return seznam věcí
     */
    public boolean jeVecVBatohu(String jmenoVeci) {
        return obsahBatohu.containsKey(jmenoVeci);
    }

    /**
     * Metoda, která vyhledává konkrétní věc v batohu a odstraní ji.
     * @param jmenoVeci
     * @return pointer na danou věc (null, pokud věc v batohu není)
     */
    public Vec vyberVecVBatohu (String jmenoVeci) {
        Vec nalezenaVec;
        if (obsahBatohu.containsKey(jmenoVeci)) {
            nalezenaVec = obsahBatohu.get(jmenoVeci);
            obsahBatohu.remove(jmenoVeci);
            return nalezenaVec;
        }
        return null;
    }

    /**
     * Metoda, která vypíše obsah batohu.
     * @return obsah batohu jako string.
     */
    public String vypisObsah() {
        String text = "Inventář: ";
        for (String jmenoVeci : obsahBatohu.keySet()){
            text += jmenoVeci + ", ";
        }
        return text;
    }
}

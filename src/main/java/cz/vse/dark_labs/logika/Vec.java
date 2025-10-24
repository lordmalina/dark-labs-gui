package cz.vse.dark_labs.logika;

/**
 *  Class Vec - třída představující věc ve hře.
 *  Tato třída inicializuje název věci a to, zda li je přenositelná, a zda se dá použít.
 *@author     Jakub Malický
 *@version    pro akademický rok 2024/2025
 */
public class Vec {
    private String nazev;
    private boolean prenositelna;
    private boolean pouzitelna;

    /**
     * Konstruktor třídy Vec
     * @param nazev název věci.
     * @param prenositelna přenositelnost.
     */
    public Vec(String nazev, boolean prenositelna) {
        this.nazev = nazev;
        this.prenositelna = prenositelna;
        if (!isPrenositelna()) {
            this.pouzitelna = true;
        }
    }

    /**
     * Metoda, která vrací název věci.
     * @return název
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * Metoda kontrolující přenositelnost věci.
     * @return true/false
     */
    public Boolean isPrenositelna() {
        return prenositelna;
    }

    /**
     * Metoda, která kontroluje, jestli je věc přenosná.
     * @return true/false
     */
    public boolean isPouzitelna() {
        return pouzitelna;
    }

    @Override
    public String toString() {
        return nazev;
    }
}

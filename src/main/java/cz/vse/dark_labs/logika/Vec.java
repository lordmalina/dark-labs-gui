package cz.vse.dark_labs.logika;

/**
 * Třída Vec představuje věc ve hře.
 * Uchovává název věci, zda je přenositelná a zda ji lze použít.
 *
 * @author Jakub Malický
 * @version pro akademický rok 2025/2026
 */
public class Vec {
    private String nazev;
    private boolean prenositelna;
    private boolean pouzitelna;

    /**
     * Konstruktor třídy Vec.
     * Inicializuje název věci a přenositelnost.
     * Pokud věc není přenositelná, automaticky se nastaví jako použitelná.
     *
     * @param nazev název věci
     * @param prenositelna true pokud je věc přenositelná, jinak false
     */
    public Vec(String nazev, boolean prenositelna) {
        this.nazev = nazev;
        this.prenositelna = prenositelna;
        if (!isPrenositelna()) {
            this.pouzitelna = true;
        }
    }

    /**
     * Vrátí název věci.
     *
     * @return název věci jako řetězec
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * Ověří, zda je věc přenositelná.
     *
     * @return true pokud je věc přenositelná, jinak false
     */
    public Boolean isPrenositelna() {
        return prenositelna;
    }

    /**
     * Ověří, zda lze věc použít.
     *
     * @return true pokud je věc použitelná, jinak false
     */
    public boolean isPouzitelna() {
        return pouzitelna;
    }

    /**
     * Vrátí textovou reprezentaci věci, což je její název.
     *
     * @return název věci
     */
    @Override
    public String toString() {
        return nazev;
    }
}

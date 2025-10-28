package cz.vse.dark_labs.logika;

/**
 *  Třída PrikazInventar implementuje pro hru příkaz "inventář", který vypíše předměty v inventáři.
 *
 *@author Jakub Malický
 *@version pro školní rok 2025/2026
 */
public class PrikazInventar implements IPrikaz{
    private static final String NAZEV = "inventář";
    private Batoh batoh;

    /**
     * Konstruktor třídy PrikazInventar
     * @param batoh
     */
    public PrikazInventar(Batoh batoh) {
        this.batoh = batoh;
    }

    /**
     *  Metoda vrací název příkazu (slovo které používá hráč pro jeho vyvolání)
     *  @return název příkazu
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }

    /**
     * Metoda, která provádí příkaz "inventář".
     * @param parametry žádné nepřijímá.
     * @return obsah batohu
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return batoh.vypisObsah();
        } else {
            return "Příkaz \"inventář\" žádné parametry nepřijímá.";
        }
    }
}

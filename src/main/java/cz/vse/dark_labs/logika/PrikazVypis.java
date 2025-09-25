package cz.vse.dark_labs.logika;

/**
 *  Třída PrikazVypis implementuje pro hru příkaz "vypiš", který vypíše pouze informace o prostoru,
 *  ve kterém hráč je.
 *
 *@author Jakub Malický
 *@version pro školní rok 2024/2025
 */
public class PrikazVypis implements IPrikaz {
    private static final String NAZEV = "vypiš_info";
    private HerniPlan plan;

    /**
     * Konstruktor třídy PrikazVypis.
     * @param plan odkaz na herní plán.
     */
    public PrikazVypis(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     *
     * @param parametry bez parametru.
     * @return zprávu, kterou hra hráči vypíše.
     */
    @Override
    public String provedPrikaz(String... parametry) {
        return plan.getAktualniProstor().dlouhyPopis();
    }

    /**
     *  Metoda vrací název příkazu (slovo které používá hráč pro jeho vyvolání)
     *  @return název příkazu
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}

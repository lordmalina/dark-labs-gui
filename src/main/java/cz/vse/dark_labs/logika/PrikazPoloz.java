package cz.vse.dark_labs.logika;

/**
 *  Třída PrikazPoloz implementuje pro hru příkaz "polož".
 *
 *@author Jakub Malický
 *@version pro školní rok 2025/2026
 */
public class PrikazPoloz implements IPrikaz{
    private static final String NAZEV = "polož";
    private HerniPlan plan;
    private Batoh batoh;

    /**
     * Konstruktor třídy PrikazPoloz.
     * @param plan odkaz na herní plán.
     * @param batoh odkaz na batoh.
     */
    public PrikazPoloz(HerniPlan plan, Batoh batoh) {
        this.plan = plan;
        this.batoh = batoh;
    }

    /**
     *
     * @param parametry název věci, která se má položit.
     * @return zprávu, kterou hra hráči vypíše.
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Nevím, co mám položit. Musíš zadat název věci!";
        }

        String predmet = parametry[0];
        Prostor aktualniProstor = plan.getAktualniProstor();

        Vec vec = batoh.vyberVecVBatohu(predmet);
        if (vec == null) {
            return "Taková věc v batohu není.";
        } else {
            aktualniProstor.pridejVec(vec);
            return "Položil jsi tu " + predmet;
        }
    }

    /**
     *  Metoda vrací název příkazu (slovo které používá hráč pro jeho vyvolání)
     * @return název příkazu
     */
    @Override
    public String getNazev() {
        return NAZEV;
    }
}

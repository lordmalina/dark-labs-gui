package cz.vse.dark_labs.logika;

/**
 *  Třída PrikazJdi implementuje pro hru příkaz jdi.
 *  
 *@author     Jarmila Pavlickova, Luboš Pavlíček, Jakub Malický
 *@version    pro školní rok 2024/2025
 */
public class PrikazJdi implements IPrikaz {
    public static final String NAZEV = "jdi";
    private HerniPlan plan;
    private Batoh batoh;
    private Hra hra;

    /**
     * Konstruktor třídy PrikazJdi.
     * @param plan odkaz na herní plán.
     * @param batoh odkaz na batoh použitý ve hře.
     * @param hra odkaz na hru, která je hraná.
     */
    public PrikazJdi(HerniPlan plan, Batoh batoh, Hra hra) {
        this.plan = plan;
        this.batoh = batoh;
        this.hra = hra;
    }

    /**
     *  Provádí příkaz "jdi". Zkouší se vyjít do zadaného prostoru. Pokud prostor
     *  existuje, vstoupí se do nového prostoru. Pokud zadaný sousední prostor
     *  (východ) není, vypíše se chybové hlášení.
     *
     *@param parametry jméno prostoru (východu), do kterého se má jít.
     *@return zpráva, kterou vypíše hra hráči.
     */ 
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            // pokud chybí druhé slovo (sousední prostor), tak ....
            return "Kam mám jít? Musíš zadat jméno východu";
        }

        String smer = parametry[0];

        // zkoušíme přejít do sousedního prostoru
        Prostor sousedniProstor = plan.getAktualniProstor().vratSousedniProstor(smer);

        if (sousedniProstor == null) {
            return "Tam se odsud jít nedá!";
        }
        else {
            // Podmínka pro vchod s ochranným oblekem
            if (sousedniProstor.getNazev().equals("sklad_odpadů")) {
                if (batoh.jeVecVBatohu("ochranný_oblek")) {
                    plan.setAktualniProstor(sousedniProstor);
                    return sousedniProstor.dlouhyPopis();
                } else {
                    hra.setKonecHry(true);
                    return "Právě jsi umřel. Šel jsi na kontaminované místo bez ochranného obleku.";
                }
            // Podmínka pro vchod s ochranným oblekem
            } else if (sousedniProstor.getNazev().equals("skleník")) {
                if (batoh.jeVecVBatohu("ochranný_oblek")) {
                    plan.setAktualniProstor(sousedniProstor);
                    return sousedniProstor.dlouhyPopis();
                } else {
                    hra.setKonecHry(true);
                    return "Právě jsi umřel. Šel jsi na kontaminované místo bez ochranného obleku.";
                }
            // Podmínka pro vchod s přístupovou kartou
            } else if (sousedniProstor.getNazev().equals("karanténa") && plan.getAktualniProstor().getNazev().equals("serverovna")) {
                if (batoh.jeVecVBatohu("přístupová_karta")) {
                    plan.setAktualniProstor(sousedniProstor);
                    return sousedniProstor.dlouhyPopis();
                } else {
                    return "Bez přístupové karty to nepůjde.";
                }
            // Podmínka pro vchod s přístupovou kartou
            } else if (sousedniProstor.getNazev().equals("sklad_chemikálií")) {
                if (batoh.jeVecVBatohu("přístupová_karta")) {
                    plan.setAktualniProstor(sousedniProstor);
                    return sousedniProstor.dlouhyPopis();
                } else {
                    return "Bez přístupové karty to nepůjde.";
                }
            // Podmínka kontrolující podmínky pro východ a k výhře
            } else if (sousedniProstor.getNazev().equals("východ")) {
                if (plan.isBylaLatkaZnicena()) {
                    plan.setAktualniProstor(sousedniProstor);
                    hra.setKonecHry(true);
                    return "Vyhrál jsi. Úspěšně jsi unikl ven.";
                } else {
                    hra.setKonecHry(true);
                    return "Právě jsi umřel. Pokoušel ses uniknout před zničením látky X-87.";
                }
            // podmínka kontrolující zda li bylo spuštěno odvětrávání
            } else if (sousedniProstor.getNazev().equals("karanténa") && plan.getAktualniProstor().getNazev().equals("sklad_odpadů")) {
                if (plan.isBylaLatkaZnicena() && !plan.isByloSpustenoOdvetravani()) {
                    hra.setKonecHry(true);
                    return "Právě jsi umřel. Nezapnul jsi odvětrávání a udusil ses.";
                } else {
                    plan.setAktualniProstor(sousedniProstor);
                    return sousedniProstor.dlouhyPopis();
                }
            } else {
                plan.setAktualniProstor(sousedniProstor);
                return sousedniProstor.dlouhyPopis();
            }
        }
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
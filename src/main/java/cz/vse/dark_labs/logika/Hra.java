package cz.vse.dark_labs.logika;

import cz.vse.dark_labs.Pozorovatel;
import cz.vse.dark_labs.ZmenaHry;

import java.util.*;

/**
 * Třída Hra reprezentuje hlavní logiku adventury.
 * Vytváří a spravuje herní plán, seznam příkazů, inventář, a stav hry.
 * Řízení toku hry zpracováním příkazů a notifikacemi pozorovatelů.
 *
 * Obsahuje metody pro zpracování příkazů, ukončení hry,
 * získání aktuálního stavu, a správu pozorovatelů.
 *
 * @author Jakub Malický
 * @version pro školní rok 2025/2026
 */
public class Hra implements IHra {
    private SeznamPrikazu platnePrikazy; // seznam platných příkazů
    private HerniPlan herniPlan;         // herní plán a aktuální místnost
    private Batoh batoh;                 // inventář hráče
    private boolean konecHry = false;     // stav ukončení hry
    private Map<ZmenaHry, Set<Pozorovatel>> seznamPozorovatelu = new HashMap<>();
    private boolean batohUzZaregistrovan = false;

    /**
     * Konstruktor, který vytváří hru, inicializuje herní plán, seznam příkazů a inventář.
     */
    public Hra() {
        herniPlan = new HerniPlan();
        platnePrikazy = new SeznamPrikazu();
        batoh = new Batoh();

        // Přidání jednotlivých příkazů
        platnePrikazy.vlozPrikaz(new PrikazNapoveda(platnePrikazy));
        platnePrikazy.vlozPrikaz(new PrikazJdi(herniPlan, batoh, this));
        platnePrikazy.vlozPrikaz(new PrikazKonec(this));
        platnePrikazy.vlozPrikaz(new PrikazInventar(batoh));
        platnePrikazy.vlozPrikaz(new PrikazSeber(herniPlan, batoh));
        platnePrikazy.vlozPrikaz(new PrikazPoloz(herniPlan, batoh));
        platnePrikazy.vlozPrikaz(new PrikazPouzij(herniPlan, batoh));
        platnePrikazy.vlozPrikaz(new PrikazVypis(herniPlan));

        // Inicializace sledování změn
        for (ZmenaHry zmenaHry : ZmenaHry.values()) {
            seznamPozorovatelu.put(zmenaHry, new HashSet<>());
        }
    }

    /**
     * Vrací úvodní text hry, který popisuje začátek dobrodružství.
     *
     * @return uvítací zpráva jako řetězec
     */
    public String vratUvitani() {
        return "Výchozí situace:\n" +
                "Jsi mladý student chemie, který se probudí ve staré, opuštěné laboratoři hluboko pod školou. \n" +
                "Nepamatuješ si, jak ses tam dostal. Vzduch je těžký a kolem tebe jsou rozbité zkumavky, podivné přístroje a... šepot? \n" +
                "Z rádia zachytíš zprávu: „Experiment byl neúspěšný. Musíš ho najít dřív, než bude pozdě.“\n\n" +
                "Cíl:\n" +
                "Najít tajný vzorek mutagenu X-17, který způsobuje podivné změny u lidí, a zničit ho dříve, než unikne na povrch.\n\n" +
                herniPlan.getAktualniProstor().dlouhyPopis();
    }

    /**
     * Vrací závěrečnou zprávu, která se zobrazí po skončení hry.
     *
     * @return epilog jako řetězec
     */
    public String vratEpilog() {
        return "Díky za hru!";
    }

    /**
     * Vrací informaci, zda je hra ukončena.
     *
     * @return true, pokud je hra ukončena, jinak false
     */
    public boolean konecHry() {
        return konecHry;
    }

    /**
     * Zpracuje příkaz zadaný uživatelem, rozdělí ho na slovo příkazu a parametry,
     * ověří platnost příkazu a vykoná jej.
     *
     * @param radek textový vstup z uživatele
     * @return text, který má být vypísán na obrazovku jako odpověď
     */
    public String zpracujPrikaz(String radek) {
        String[] slova = radek.split("[ \t]+");
        String slovoPrikazu = slova[0];
        String[] parametry = new String[slova.length - 1];
        for (int i = 0; i < parametry.length; i++) {
            parametry[i] = slova[i + 1];
        }
        String textKVypsani = " .... ";
        if (platnePrikazy.jePlatnyPrikaz(slovoPrikazu)) {
            IPrikaz prikaz = platnePrikazy.vratPrikaz(slovoPrikazu);
            textKVypsani = prikaz.provedPrikaz(parametry);
        } else {
            textKVypsani = "Tento příkaz neznám.";
        }
        return textKVypsani;
    }

    /**
     * Nastaví stav ukončení hry a upozorní pozorovatele o změně.
     *
     * @param konecHry boolean hodnota, zda je hra ukončena
     */
    void setKonecHry(boolean konecHry) {
        this.konecHry = konecHry;
        upozorniPozorovatele(ZmenaHry.KONEC_HRY);
    }

    /**
     * Vrací odkaz na herní plán, což je hlavní třída, která obsahuje informace o místnostech.
     *
     * @return odkaz na HerniPlan
     */
    public HerniPlan getHerniPlan() {
        return herniPlan;
    }

    /**
     * Vrací odkaz na inventář (batoh) hráče, zároveň zaručuje registraci posluchačů.
     *
     * @return instance Batohu
     */
    public Batoh getBatoh() {
        if (!batohUzZaregistrovan) {
            batoh.registruj(ZmenaHry.ZMENA_V_BATOHU, () -> upozorniPozorovatele(ZmenaHry.ZMENA_V_BATOHU));
            batohUzZaregistrovan = true;
        }
        return batoh;
    }

    /**
     * Vrací seznam platných příkazů ve hře.
     *
     * @return seznam příkazů
     */
    public SeznamPrikazu getPlatnePrikazy() {
        return platnePrikazy;
    }

    /**
     * Registruje pozorovatele pro změny v herním stavu.
     *
     * @param zmenaHry typ změny (např. místnost, konec hry, změna v batohu)
     * @param pozorovatel instanci pozorovatele
     */
    @Override
    public void registruj(ZmenaHry zmenaHry, Pozorovatel pozorovatel) {
        seznamPozorovatelu.get(zmenaHry).add(pozorovatel);
    }

    /**
     * Upozorní všechny registrované pozorovatele na změnu daného typu.
     *
     * @param zmena typ změny, která nastala
     */
    public void upozorniPozorovatele(ZmenaHry zmena) {
        for (Pozorovatel pozorovatel : seznamPozorovatelu.get(zmena)) {
            pozorovatel.aktualizuj();
        }
    }
}

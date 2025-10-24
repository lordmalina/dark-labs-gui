package cz.vse.dark_labs.logika;

import cz.vse.dark_labs.Pozorovatel;
import cz.vse.dark_labs.ZmenaHry;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *  Třída Hra - třída představující logiku adventury.
 *  Toto je hlavní třída  logiky aplikace.
 *  Tato třída vytváří instanci třídy HerniPlan, která inicializuje mistnosti hry
 *  a vytváří seznam platných příkazů a instance tříd provádějící jednotlivé příkazy.
 *  Vypisuje uvítací a ukončovací text hry.
 *  Také vyhodnocuje jednotlivé příkazy zadané uživatelem.
 *
 *@author     Michael Kolling, Lubos Pavlicek, Jarmila Pavlickova, Jakub Malický
 *@version    pro školní rok 2024/2025
 */

public class Hra implements IHra {
    private SeznamPrikazu platnePrikazy;    // obsahuje seznam přípustných příkazů
    private HerniPlan herniPlan;
    private Batoh batoh;
    private boolean konecHry = false;
    private Map<ZmenaHry, Set<Pozorovatel>> seznamPozorovatelu = new HashMap<>();
    private boolean batohUzZaregistrovan = false;

    /**
     *  Vytváří hru a inicializuje místnosti, batoh a seznam platných příkazů.
     */
    public Hra() {
        herniPlan = new HerniPlan();
        platnePrikazy = new SeznamPrikazu();
        batoh = new Batoh();
        platnePrikazy.vlozPrikaz(new PrikazNapoveda(platnePrikazy));
        platnePrikazy.vlozPrikaz(new PrikazJdi(herniPlan, batoh, this));
        platnePrikazy.vlozPrikaz(new PrikazKonec(this));
        platnePrikazy.vlozPrikaz(new PrikazInventar(batoh));
        platnePrikazy.vlozPrikaz(new PrikazSeber(herniPlan, batoh));
        platnePrikazy.vlozPrikaz(new PrikazPoloz(herniPlan, batoh));
        platnePrikazy.vlozPrikaz(new PrikazPouzij(herniPlan, batoh));
        platnePrikazy.vlozPrikaz(new PrikazVypis(herniPlan));
        for (ZmenaHry zmenaHry : ZmenaHry.values()) {
            seznamPozorovatelu.put(zmenaHry, new HashSet<>());
        }
    }

    /**
     *  Vrátí úvodní zprávu pro hráče.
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
     *  Metoda, upravující závěrečnou zprávu.
     *@return závěrčnou zprávu
     */
    public String vratEpilog() {
        return "Díky za hru!";
    }

    /**
     * Metoda, která ukončuje hru.
     * @return true, pokud hra skončila.
     */
    public boolean konecHry() {
        return konecHry;
    }

    /**
     *  Metoda zpracuje řetězec uvedený jako parametr, rozdělí ho na slovo příkazu a další parametry.
     *  Pak otestuje zda příkaz je klíčovým slovem  např. jdi.
     *  Pokud ano spustí samotné provádění příkazu.
     *@param radek text, který zadal uživatel jako příkaz do hry.
     *@return vrací se řetězec, který se má vypsat na obrazovku
     */
     public String zpracujPrikaz(String radek) {
        String [] slova = radek.split("[ \t]+");
        String slovoPrikazu = slova[0];
        String []parametry = new String[slova.length-1];
        for(int i=0 ;i<parametry.length;i++){
           	parametry[i]= slova[i+1];  	
        }
        String textKVypsani=" .... ";
        if (platnePrikazy.jePlatnyPrikaz(slovoPrikazu)) {
            IPrikaz prikaz = platnePrikazy.vratPrikaz(slovoPrikazu);
            textKVypsani = prikaz.provedPrikaz(parametry);
        }
        else {
            textKVypsani = "Tento příkaz neznám.";
        }
        return textKVypsani;
    }
    
    
     /**
     *  Nastaví, že je konec hry, metodu využívá třída PrikazKonec,
     *  mohou ji použít i další implementace rozhraní Prikaz.
     *  @param konecHry hodnota true = konec hry, false = hra pokračuje
     */
    void setKonecHry(boolean konecHry) {
        this.konecHry = konecHry;
        upozorniPozorovatele(ZmenaHry.KONEC_HRY);
    }
    
     /**
     *  Metoda vrátí odkaz na herní plán, je využita hlavně v testech,
     *  kde se jejím prostřednictvím získává aktualní místnost hry.
     *  @return odkaz na herní plán
     */
     public HerniPlan getHerniPlan(){
        return herniPlan;
     }

    /**
     * Vrací odkaz na instanci třídy Batoh, která reprezentuje inventář hráče.
     *
     * @return instance třídy Batoh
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
     * @return instance třídy SeznamPrikazu obsahující platné příkazy
     */
    public SeznamPrikazu getPlatnePrikazy() {
        return platnePrikazy;
    }

    @Override
    public void registruj(ZmenaHry zmenaHry, Pozorovatel pozorovatel) {
        seznamPozorovatelu.get(zmenaHry).add(pozorovatel);
    }

    public void upozorniPozorovatele(ZmenaHry zmenaHry) {
        for (Pozorovatel pozorovatel : seznamPozorovatelu.get(zmenaHry)) {
            pozorovatel.aktualizuj();
        }
    }
}


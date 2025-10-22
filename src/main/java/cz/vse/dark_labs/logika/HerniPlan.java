package cz.vse.dark_labs.logika;


import cz.vse.dark_labs.Pozorovatel;
import cz.vse.dark_labs.PredmetPozorovani;
import cz.vse.dark_labs.ZmenaHry;

import java.math.BigDecimal;
import java.util.*;

/**
 *  Class HerniPlan - třída představující mapu a stav adventury.
 *  Tato třída inicializuje prvky ze kterých se hra skládá:
 *  vytváří všechny prostory, propojuje je vzájemně pomocí východů
 *  a pamatuje si aktuální prostor, ve kterém se hráč právě nachází.
 *  Zároveň inicializuje veškeré věci nacházející se v prostorech.
 *  Vytváří i PIN a přechovává hodnoty pro zničení látky a spuštění odvětrávání v daném herním plánu
 *
 *@author     Michael Kolling, Lubos Pavlicek, Jarmila Pavlickova, Jakub Malický
 *@version    pro školní rok 2024/2025
 */
public class HerniPlan implements PredmetPozorovani {
    private Prostor aktualniProstor;

    Random random = new Random();
    private final int pin = 1000 + random.nextInt(9000);
    private boolean bylaLatkaZnicena = false;
    private boolean byloSpustenoOdvetravani = false;
    private Map<ZmenaHry, Set<Pozorovatel>> seznamPozorovatelu = new HashMap<>();

    /**
     *  Konstruktor který vytváří jednotlivé prostory a propojuje je pomocí východů.
     *  Jako výchozí aktuální prostor nastaví halu.
     */
    public HerniPlan() {
        zalozProstoryHry();
        for (ZmenaHry zmenaHry : ZmenaHry.values()) {
            seznamPozorovatelu.put(zmenaHry, new HashSet<>());
        }
    }

    /**
     *  Vytváří jednotlivé prostory a propojuje je pomocí východů.
     *  Jako výchozí aktuální prostor nastaví laboratoř.
     *  Vytváří věci a umisťuje je do prostorů.
     */
    private void zalozProstoryHry() {
        // vytvářejí se jednotlivé prostory
        Prostor chemickaLaborator = new Prostor("laboratoř","zničené přístroje, rozlité látky");
        Prostor serverovna = new Prostor("serverovna", "blikající servery, mrtvá obrazovka");
        Prostor skladChemikalii = new Prostor("sklad_chemikálií","regály, označené lahvičky, ticho");
        Prostor karantenniJednotka = new Prostor("karanténa","blikající světla, uzamčený vstup");
        Prostor ventilacniSachta = new Prostor("ventilace", "stísněné, fouká silný vzduch");
        Prostor skladOdpadu = new Prostor("sklad_odpadů", "toxické výpary, varovné cedule");
        Prostor sklenikSMutacemi = new Prostor("skleník", "podivné rostliny, prasklé sklo");
        Prostor kancelarVedouciho = new Prostor("kancelář", "stůl, zápisky, šuplík s pistolí");

        Prostor vychod = new Prostor("východ", "východ");

        // Vytvářejí se jednotlivé věci
        Vec latkaX87 = new Vec("látka", true);
        Vec pristupovaKarta = new Vec("přístupová_karta", true);
        Vec ochrannyOblek = new Vec("ochranný_oblek", true);

        // Vytvářejí se nepřenosné věci
        Vec pin = new Vec("PIN", false);
        Vec infoOZniceni = new Vec("informace", false);
        Vec neutralizacniReaktor = new Vec("reaktor", false);
        Vec odvetravaciSystem = new Vec("odvětrávací_systém", false);
        
        // přiřazují se průchody mezi prostory (sousedící prostory)
        chemickaLaborator.setVychod(skladChemikalii);
        chemickaLaborator.setVychod(sklenikSMutacemi);
        chemickaLaborator.setVychod(serverovna);

        skladChemikalii.setVychod(chemickaLaborator);

        sklenikSMutacemi.setVychod(chemickaLaborator);

        serverovna.setVychod(chemickaLaborator);
        serverovna.setVychod(kancelarVedouciho);
        serverovna.setVychod(karantenniJednotka);

        kancelarVedouciho.setVychod(serverovna);
        kancelarVedouciho.setVychod(vychod);

        karantenniJednotka.setVychod(serverovna);
        karantenniJednotka.setVychod(skladOdpadu);

        skladOdpadu.setVychod(karantenniJednotka);
        skladOdpadu.setVychod(ventilacniSachta);

        ventilacniSachta.setVychod(skladOdpadu);
                
        aktualniProstor = chemickaLaborator;  // hra začíná v chemické laboratoři

        // Přiřazuje věci k prostorům
        sklenikSMutacemi.pridejVec(latkaX87);
        skladChemikalii.pridejVec(ochrannyOblek);
        kancelarVedouciho.pridejVec(pin);
        kancelarVedouciho.pridejVec(pristupovaKarta);
        serverovna.pridejVec(infoOZniceni);
        skladOdpadu.pridejVec(neutralizacniReaktor);
        ventilacniSachta.pridejVec(odvetravaciSystem);
    }
    
    /**
     * Metoda vrací odkaz na aktuální prostor, ve ktetém se hráč právě nachází.
     *@return aktuální prostor
     */
    public Prostor getAktualniProstor() {
        return aktualniProstor;
    }
    
    /**
     * Metoda nastaví aktuální prostor, používá se nejčastěji při přechodu mezi prostory.
     *@param prostor nový aktuální prostor
     */
    public void setAktualniProstor(Prostor prostor) {
       aktualniProstor = prostor;
       upozorniPozorovatele(ZmenaHry.ZMENA_MISTNOSTI);
    }

    /**
     * Metoda, která navrací hodnotu kódu PIN.
     * @return pin (integer)
     */
    public int getPin() {
        return pin;
    }

    /**
     * Metoda, která vrací true, pokud látka byla zničena a false, pokud ne.
     * @return true/false
     */
    public boolean isBylaLatkaZnicena() {
        return bylaLatkaZnicena;
    }

    /**
     * Metoda, která dokáže v herním plánu změnit, zda byla látka zničena
     * @param bylaLatkaZnicena
     */
    public void setBylaLatkaZnicena(boolean bylaLatkaZnicena) {
        this.bylaLatkaZnicena = bylaLatkaZnicena;
    }

    /**
     * Metoda, která vrací true, pokud bylo spuštěno odvětrávání a false, pokud ne.
     * @return true/false
     */
    public boolean isByloSpustenoOdvetravani() {
        return byloSpustenoOdvetravani;
    }

    /**
     * Metoda, která mění v herním plánu, zda je spuštěné odvětrávání nebo ne.
     * @param byloSpustenoOdvetravani
     */
    public void setByloSpustenoOdvetravani(boolean byloSpustenoOdvetravani) {
        this.byloSpustenoOdvetravani = byloSpustenoOdvetravani;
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

package cz.vse.dark_labs.logika;

import cz.vse.dark_labs.Pozorovatel;
import cz.vse.dark_labs.PredmetPozorovani;
import cz.vse.dark_labs.ZmenaHry;

import java.util.*;

/**
 * Třída HerniPlan představuje kompletní model herní mapy a aktuální stav prostředí hry.
 *
 * Vytváří všechny prostory, propojuje je pomocí východů, inicializuje věci
 * a uchovává informaci o aktuálním místě hráče. Dále zodpovídá za uchovávání
 * herního PINu a stavů logických událostí (zničení látky a spuštění odvětrávání).
 *
 * Třída implementuje rozhraní {@link PredmetPozorovani} a umožňuje registraci
 * a upozorňování pozorovatelů o změnách (např. při pohybu hráče).
 *
 * @author Jakub Malický
 * @version pro školní rok 2025/2026
 */
public class HerniPlan implements PredmetPozorovani {

    private Prostor aktualniProstor;
    private final Random random = new Random();
    private final int pin = 1000 + random.nextInt(9000); // náhodně generovaný PIN
    private boolean bylaLatkaZnicena = false;
    private boolean byloSpustenoOdvetravani = false;
    private final Map<ZmenaHry, Set<Pozorovatel>> seznamPozorovatelu = new HashMap<>();

    /**
     * Konstruktor vytváří mapu herních prostorů, přiřazuje mezi nimi východy,
     * inicializuje objekty ve hře a nastavuje výchozí prostor.
     */
    public HerniPlan() {
        zalozProstoryHry();
        for (ZmenaHry zmenaHry : ZmenaHry.values()) {
            seznamPozorovatelu.put(zmenaHry, new HashSet<>());
        }
    }

    /**
     * Inicializuje herní prostředí – vytvoří všechny prostory, propojí je východy,
     * vytvoří herní objekty a umístí je do jednotlivých míst.
     *
     * Pouze metoda třídy, volaná při inicializaci nového herního plánu.
     */
    private void zalozProstoryHry() {
        Prostor chemickaLaborator = new Prostor("laboratoř", "zničené přístroje, rozlité látky");
        Prostor serverovna = new Prostor("serverovna", "blikající servery, mrtvá obrazovka");
        Prostor skladChemikalii = new Prostor("sklad_chemikálií", "regály, označené lahvičky, ticho");
        Prostor karantenniJednotka = new Prostor("karanténa", "blikající světla, uzamčený vstup");
        Prostor ventilacniSachta = new Prostor("ventilace", "stísněné, fouká silný vzduch");
        Prostor skladOdpadu = new Prostor("sklad_odpadů", "toxické výpary, varovné cedule");
        Prostor sklenikSMutacemi = new Prostor("skleník", "podivné rostliny, prasklé sklo");
        Prostor kancelarVedouciho = new Prostor("kancelář", "stůl, zápisky, šuplík s pistolí");
        Prostor vychod = new Prostor("východ", "východ z laboratoře");

        // Přenosné předměty
        Vec latkaX87 = new Vec("látka", true);
        Vec pristupovaKarta = new Vec("přístupová_karta", true);
        Vec ochrannyOblek = new Vec("ochranný_oblek", true);

        // Nepřenosné předměty
        Vec pin = new Vec("PIN", false);
        Vec infoOZniceni = new Vec("informace", false);
        Vec neutralizacniReaktor = new Vec("reaktor", false);
        Vec odvetravaciSystem = new Vec("odvětrávací_systém", false);

        // Vzájemné propojení místností (východy)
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

        // Výchozí poloha hráče
        aktualniProstor = chemickaLaborator;

        // Rozmístění věcí do prostorů
        sklenikSMutacemi.pridejVec(latkaX87);
        skladChemikalii.pridejVec(ochrannyOblek);
        kancelarVedouciho.pridejVec(pin);
        kancelarVedouciho.pridejVec(pristupovaKarta);
        serverovna.pridejVec(infoOZniceni);
        skladOdpadu.pridejVec(neutralizacniReaktor);
        ventilacniSachta.pridejVec(odvetravaciSystem);
    }

    /**
     * Vrací aktuální prostor, ve kterém se hráč právě nachází.
     *
     * @return aktuální prostor
     */
    public Prostor getAktualniProstor() {
        return aktualniProstor;
    }

    /**
     * Nastaví, do jakého prostoru se hráč přesunul.
     * Tato změna vyvolá notifikaci pozorovatelů.
     *
     * @param prostor nový aktuální prostor
     */
    public void setAktualniProstor(Prostor prostor) {
        aktualniProstor = prostor;
        upozorniPozorovatele(ZmenaHry.ZMENA_MISTNOSTI);
    }

    /**
     * Vrací hodnotu čtyřmístného PIN kódu, který je náhodně generován při startu hry.
     *
     * @return PIN kód jako celé číslo
     */
    public int getPin() {
        return pin;
    }

    /**
     * Vrací informaci, zda byla látka zničena.
     *
     * @return true pokud byla látka zničena, jinak false
     */
    public boolean isBylaLatkaZnicena() {
        return bylaLatkaZnicena;
    }

    /**
     * Upraví stav, zda byla látka zničena.
     *
     * @param bylaLatkaZnicena hodnota určující, zda byla látka zničena
     */
    public void setBylaLatkaZnicena(boolean bylaLatkaZnicena) {
        this.bylaLatkaZnicena = bylaLatkaZnicena;
    }

    /**
     * Vrací informaci, zda bylo spuštěno odvětrávání.
     *
     * @return true pokud bylo odvětrávání spuštěno, jinak false
     */
    public boolean isByloSpustenoOdvetravani() {
        return byloSpustenoOdvetravani;
    }

    /**
     * Nastaví, zda bylo spuštěno odvětrávání.
     *
     * @param byloSpustenoOdvetravani hodnota určující, zda je odvětrávání aktivní
     */
    public void setByloSpustenoOdvetravani(boolean byloSpustenoOdvetravani) {
        this.byloSpustenoOdvetravani = byloSpustenoOdvetravani;
    }

    /**
     * Registruje pozorovatele pro sledování specifické změny stavu hry.
     *
     * @param zmenaHry typ sledované změny (např. změna místnosti)
     * @param pozorovatel objekt, který má reagovat na změnu
     */
    @Override
    public void registruj(ZmenaHry zmenaHry, Pozorovatel pozorovatel) {
        seznamPozorovatelu.get(zmenaHry).add(pozorovatel);
    }

    /**
     * Upozorní všechny registrované pozorovatele o zvolené změně v herním plánu.
     *
     * @param zmenaHry typ změny, která nastala
     */
    public void upozorniPozorovatele(ZmenaHry zmenaHry) {
        for (Pozorovatel pozorovatel : seznamPozorovatelu.get(zmenaHry)) {
            pozorovatel.aktualizuj();
        }
    }
}

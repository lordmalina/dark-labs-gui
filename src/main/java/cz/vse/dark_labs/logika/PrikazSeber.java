package cz.vse.dark_labs.logika;

import cz.vse.dark_labs.Pozorovatel;
import cz.vse.dark_labs.PredmetPozorovani;
import cz.vse.dark_labs.ZmenaHry;

import java.util.ArrayList;
import java.util.Map;

/**
 *  Třída PrikazSeber implementuje pro hru příkaz "seber".
 *
 *@author Jakub Malický
 *@version pro školní rok 2024/2025
 */
public class PrikazSeber implements IPrikaz {
    private static final String NAZEV = "seber";
    private HerniPlan plan;
    private Batoh batoh;

    /**
     * Konstruktor třídy PrikazSeber.
     * @param plan odkaz na herní plán.
     * @param batoh odkaz na batoh.
     */
    public PrikazSeber(HerniPlan plan, Batoh batoh) {
        this.plan = plan;
        this.batoh = batoh;
    }

    /**
     *
     * @param parametry věc, která se má sebrat.
     * @return hlášku, kterou hra hráči vypíše.
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Nevím, co mám sebrat. Zadej název věci!";
        }
        String predmet = parametry[0];
        Prostor aktualniProstor = plan.getAktualniProstor();
        if (aktualniProstor.obsahujeVec(predmet)) {
            Vec vec = aktualniProstor.vyberVec(predmet);
            if (vec == null) {
                return "Tohle se sebrat nedá, ale třeba se to dá použít.";
            } else {
                if (batoh.pridejVec(vec)) {
                    return "Sebral jsi " + predmet;
                } else {
                    aktualniProstor.pridejVec(vec);
                    return "Máš plný batoh.";
                }
            }
        }
        return "Taková věc tu není.";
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

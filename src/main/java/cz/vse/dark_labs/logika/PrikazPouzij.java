package cz.vse.dark_labs.logika;
import cz.vse.dark_labs.HomeController;
import cz.vse.dark_labs.Start;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.util.Scanner;

/**
 *  Třída PrikazPouzij implementuje pro hru příkaz "použij".
 *
 *@author Jakub Malický
 *@version pro školní rok 2024/2025
 */
public class PrikazPouzij implements IPrikaz{
    private static final String NAZEV = "použij";
    private HerniPlan plan;
    private Batoh batoh;

    /**
     * Konstruktor třídy PrikazPouzij.
     * @param plan odkaz na herní plán.
     * @param batoh odkaz na batoh.
     */
    public PrikazPouzij(HerniPlan plan, Batoh batoh) {
        this.plan = plan;
        this.batoh = batoh;
    }

    /**
     *
     * @param parametry věc, která má být použita
     * @return zprávu, kterou hra hráči vypíše.
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Nevím, co mám použít. Zadej název věci!";
        }

        String predmet = parametry[0];
        Prostor aktualniProstor = plan.getAktualniProstor();

        if (aktualniProstor.obsahujeVec(predmet)) {
            Vec vec = aktualniProstor.oznacVec(predmet);
            if (vec.isPouzitelna()) {
                if (vec.getNazev().equals("PIN")) {
                    return "PIN k použití neutralizačního reaktoru je. " + plan.getPin() + ".";
                } else if (vec.getNazev().equals("informace")) {
                    return "Odnes látku X-87 k neutralizačnímu rektoru a použij ho ke zničení látky.\n" +
                            "Poté spusť ventilační systém a uteč kanceláří vedoucího pryč!";
                } else if (vec.getNazev().equals("reaktor")) {
                    if (batoh.jeVecVBatohu("látka")) {
                        int pin = 0;
                        if (Start.jeHraTextova()) {
                            Scanner scanner = new Scanner(System.in);
                            System.out.print("Zadejte PIN: ");
                            pin = Integer.parseInt(scanner.nextLine());
                        } else {
                            pin = HomeController.overPIN();
                        }
                        if (pin == plan.getPin()) {
                            plan.setBylaLatkaZnicena(true);
                            batoh.vyberVecVBatohu("látka");
                            return "Látka X-87 byla zničena.";
                        } else {
                            return "Byl zadán špatný PIN.";
                        }
                    } else {
                        return "Nemáš u sebe látku X-87. Vrať se pro ni.";
                    }
                } else if (vec.getNazev().equals("odvětrávací_systém")) {
                    plan.setByloSpustenoOdvetravani(true);
                    return "Odvětrávací sytém byl spuštěn";
                }
            }
        }
        return "Tohle se použít nedá, ale zkus to sebrat!";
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

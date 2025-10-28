package cz.vse.dark_labs.logika;

import cz.vse.dark_labs.Pozorovatel;
import cz.vse.dark_labs.PredmetPozorovani;
import cz.vse.dark_labs.ZmenaHry;

import java.util.*;

/**
 * Třída Batoh reprezentuje inventář hráče ve hře.
 * Umožňuje přidávat, vyjímání a kontrolovat věci v batohu,
 * přičemž omezuje počet věcí na kapacitu batohu.
 * Třída také podporuje pozorovací vzor pro notifikace změn.
 *
 * @author Jakub Malický
 * @version pro akademický rok 2025/2026
 */
public class Batoh implements PredmetPozorovani {
    private int kapacita = 2;
    private Map<String, Vec> obsahBatohu;
    private Map<ZmenaHry, Set<Pozorovatel>> seznamPozorovatelu = new HashMap<>();

    /**
     * Konstruktor vytvoří prázdný batoh a inicializuje seznam pozorovatelů
     * pro všechny typy změn hry.
     */
    public Batoh() {
        obsahBatohu = new HashMap<>();
        for (ZmenaHry zmena : ZmenaHry.values()) {
            seznamPozorovatelu.put(zmena, new HashSet<>());
        }
    }

    /**
     * Pokusí se přidat zadanou věc do batohu pokud není plný.
     * Pokud se věc přidá, pozorovatelé této změny jsou upozorněni.
     *
     * @param vec věc, kterou chceme přidat do batohu
     * @return true pokud byla věc úspěšně přidána, false pokud je batoh plný
     */
    public boolean pridejVec(Vec vec) {
        if (obsahBatohu.size() < kapacita) {
            obsahBatohu.put(vec.getNazev(), vec);
            upozorniPozorovatele(ZmenaHry.ZMENA_V_BATOHU);
            return true;
        }
        return false;
    }

    /**
     * Kontroluje, zda je věc s daným názvem aktuálně v batohu.
     *
     * @param jmenoVeci název věci
     * @return true pokud věc v batohu je, jinak false
     */
    public boolean jeVecVBatohu(String jmenoVeci) {
        return obsahBatohu.containsKey(jmenoVeci);
    }

    /**
     * Odebere věc s daným názvem z batohu a vrátí ji.
     * Pokud věc v batohu není, vrátí null.
     * Po úspěšném odebrání upozorní pozorovatele.
     *
     * @param jmenoVeci název věci, kterou chceme odebrat
     * @return odebraná věc, nebo null pokud neexistuje
     */
    public Vec vyberVecVBatohu(String jmenoVeci) {
        Vec nalezenaVec;
        if (obsahBatohu.containsKey(jmenoVeci)) {
            nalezenaVec = obsahBatohu.get(jmenoVeci);
            obsahBatohu.remove(jmenoVeci);
            upozorniPozorovatele(ZmenaHry.ZMENA_V_BATOHU);
            return nalezenaVec;
        }
        return null;
    }

    /**
     * Vrátí řetězec obsahující textový výpis názvů všech věcí v batohu.
     *
     * @return řetězec s výpisem věcí v batohu
     */
    public String vypisObsah() {
        StringBuilder text = new StringBuilder("Inventář: ");
        for (String jmenoVeci : obsahBatohu.keySet()){
            text.append(jmenoVeci).append(", ");
        }
        return text.toString();
    }

    /**
     * Vrátí mapu obsahující všechny věci v batohu.
     *
     * @return mapa věcí v batohu, kde klíčem je název věci
     */
    public Map<String, Vec> getObsahBatohu() {
        return obsahBatohu;
    }

    /**
     * Registruje pozorovatele pro daný typ změny ve hře.
     *
     * @param zmenaHry typ změny, na kterou se pozorovatel registruje
     * @param pozorovatel pozorovatel, který bude upozorněn na změnu
     */
    @Override
    public void registruj(ZmenaHry zmenaHry, Pozorovatel pozorovatel) {
        seznamPozorovatelu.get(zmenaHry).add(pozorovatel);
    }

    /**
     * Interní metoda upozorní všechny pozorovatele dané změny ve hře.
     *
     * @param zmena typ změny hry, který se stal
     */
    private void upozorniPozorovatele(ZmenaHry zmena) {
        for (Pozorovatel p : seznamPozorovatelu.get(zmena)) {
            p.aktualizuj();
        }
    }
}

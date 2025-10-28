package cz.vse.dark_labs.logika;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Třída Prostor reprezentuje jedno konkrétní místo (např. místnost) ve hře.
 * Každý prostor má svůj název, textový popis, kolekci sousedních prostorů (východů)
 * a kolekci věcí, které se v prostoru nacházejí.
 *
 * Prostory jsou propojeny přes východy, což umožňuje pohyb hráče mezi nimi.
 * Každý prostor může obsahovat libovolný počet věcí a má metody
 * pro manipulaci s nimi (přidávání, odebírání, kontrola výskytu).
 *
 * @author Jakub Malický
 * @version pro školní rok 2025/2026
 */
public class Prostor {

    private String nazev;
    private String popis;
    private Set<Prostor> vychody;   // sousední místnosti
    private Map<String, Vec> veci;  // věci v prostoru

    /**
     * Konstruktor třídy Prostor.
     * Inicializuje prostor s daným názvem a popisem, bez východů a věcí.
     *
     * @param nazev název prostoru – unikátní identifikátor místnosti
     * @param popis popis prostoru – textový popis interiéru nebo okolí
     */
    public Prostor(String nazev, String popis) {
        this.nazev = nazev;
        this.popis = popis;
        vychody = new HashSet<>();
        veci = new HashMap<>();
    }

    /**
     * Přidá do prostoru novou věc.
     *
     * @param vec instance třídy Vec, která má být umístěna do prostoru
     */
    public void pridejVec(Vec vec) {
        veci.put(vec.getNazev(), vec);
    }

    /**
     * Ověří, zda se v prostoru nachází věc se zadaným názvem.
     *
     * @param jmenoVeci název hledané věci
     * @return true pokud se věc v prostoru nachází, jinak false
     */
    public boolean obsahujeVec(String jmenoVeci) {
        return veci.containsKey(jmenoVeci);
    }

    /**
     * Odebere přenositelnou věc z prostoru a vrátí její referenci.
     * Pokud věc není přenositelná nebo se v prostoru nenachází, vrací null.
     *
     * @param jmenoVeci název věci, kterou chceme odebrat
     * @return odebraná věc nebo null, pokud nelze odebrat
     */
    public Vec vyberVec(String jmenoVeci) {
        Vec nalezenaVec;
        if (veci.containsKey(jmenoVeci)) {
            nalezenaVec = veci.get(jmenoVeci);
            if (nalezenaVec.isPrenositelna()) {
                veci.remove(jmenoVeci);
                return nalezenaVec;
            }
        }
        return null;
    }

    /**
     * Vyhledá věc v prostoru podle jejího názvu, aniž by ji odstranila.
     *
     * @param jmenoVeci název hledané věci
     * @return reference na věc nebo null, pokud věc v prostoru není
     */
    public Vec oznacVec(String jmenoVeci) {
        return veci.getOrDefault(jmenoVeci, null);
    }

    /**
     * Definuje sousední (přístupný) prostor z aktuální místnosti.
     *
     * @param vedlejsi sousední prostor, na který vede východ z aktuálního prostoru
     */
    public void setVychod(Prostor vedlejsi) {
        vychody.add(vedlejsi);
    }

    /**
     * Porovná aktuální prostor s jiným podle názvu.
     *
     * @param o objekt, který má být porovnán
     * @return true, pokud má porovnávaný prostor stejný název, jinak false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prostor)) return false;
        Prostor druhy = (Prostor) o;
        return Objects.equals(this.nazev, druhy.nazev);
    }

    /**
     * Vrací hash kód prostoru vypočítaný z názvu.
     *
     * @return hash kód instance
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(this.nazev);
    }

    /**
     * Vrací název prostoru.
     *
     * @return název prostoru
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * Vrací podrobný popis prostoru, včetně seznamu východů a dostupných věcí.
     *
     * @return textový popis prostoru
     */
    public String dlouhyPopis() {
        return "Jsi v místnosti/prostoru: " + nazev + " (" + popis + ").\n"
                + popisVychodu() + "\n" + popisVeci();
    }

    /**
     * Vrací textový popis všech východů z prostoru.
     *
     * @return text obsahující seznam sousedních místností
     */
    private String popisVychodu() {
        String vracenyText = "Východy:";
        for (Prostor sousedni : vychody) {
            vracenyText += " " + sousedni.getNazev() + ",";
        }
        return vracenyText;
    }

    /**
     * Vrací textový popis všech věcí v prostoru.
     *
     * @return text obsahující názvy věcí v prostoru
     */
    private String popisVeci() {
        String vracenyText = "Věci:";
        for (Vec vec : veci.values()) {
            vracenyText += " " + vec.getNazev() + ",";
        }
        return vracenyText;
    }

    /**
     * Vyhledá sousední prostor podle zadaného názvu východu.
     *
     * @param nazevSouseda název sousedního prostoru
     * @return prostor nacházející se za příslušným východem nebo null, pokud neexistuje
     */
    public Prostor vratSousedniProstor(String nazevSouseda) {
        List<Prostor> hledaneProstory =
                vychody.stream()
                        .filter(sousedni -> sousedni.getNazev().equals(nazevSouseda))
                        .collect(Collectors.toList());
        return hledaneProstory.isEmpty() ? null : hledaneProstory.get(0);
    }

    /**
     * Vrací kolekci všech východů z tohoto prostoru.
     *
     * @return kolekce sousedních prostorů
     */
    public Collection<Prostor> getVychody() {
        return vychody;
    }
}

package cz.vse.dark_labs.logika;

import cz.vse.dark_labs.PredmetPozorovani;

/**
 * Rozhraní IHra definuje základní funkce, které musí implementovat každá hra.
 * Představuje smlouvu mezi herní logikou a uživatelským rozhraním.
 *
 * Implementace poskytuje metody pro práci s příkazy, herním plánem,
 * inventářem (batohem) a pro kontrolu stavu hry.
 *
 * Toto rozhraní je rozšiřitelné a lze jej připojit k libovolnému grafickému
 * nebo textovému uživatelskému rozhraní.
 *
 * @author Jakub Malický
 * @version pro školní rok 2025/2026
 */
public interface IHra extends PredmetPozorovani {

    /**
     * Vrátí úvodní text hry, který se zobrazí hráči po spuštění hry.
     *
     * @return úvodní zpráva pro hráče
     */
    String vratUvitani();

    /**
     * Vrátí závěrečný text hry, který se zobrazí po jejím ukončení.
     *
     * @return závěrečná zpráva hry
     */
    String vratEpilog();

    /**
     * Vrací informaci, zda hra již skončila (výhra, prohra, příkaz „konec“ apod.).
     *
     * @return true, pokud hra skončila, jinak false
     */
    boolean konecHry();

    /**
     * Zpracuje textový příkaz zadaný uživatelem, rozdělí jej na klíčové slovo
     * a parametry a spustí odpovídající akci podle herní logiky.
     *
     * @param radek text obsahující celý příkaz zadaný uživatelem
     * @return odpověď hry, která se má vypsat uživateli
     */
    String zpracujPrikaz(String radek);

    /**
     * Vrátí odkaz na herní plán, který reprezentuje aktuální stav hry
     * (místnosti, propojení, předměty apod.).
     *
     * Tato metoda se často využívá v testech nebo pro přístup
     * k aktuálnímu prostoru.
     *
     * @return instance třídy HerniPlan
     */
    HerniPlan getHerniPlan();

    /**
     * Vrátí odkaz na batoh hráče, který slouží jako inventář
     * pro ukládání a správu věcí.
     *
     * @return instance třídy Batoh
     */
    Batoh getBatoh();
}

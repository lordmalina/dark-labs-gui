package cz.vse.dark_labs;

/**
 * Rozhraní PredmetPozorovani definuje metodu pro registraci pozorovatelů
 * na určité změny ve hře. Implementace tohoto rozhraní umožňuje
 * sledování změn a notifikaci registrovaných pozorovatelů.
 *
 * Slouží jako součást pozorovacího vzoru (observer pattern).
 *
 * @author Jakub Malický
 * @version pro akademický rok 2025/2026
 */
public interface PredmetPozorovani {

    /**
     * Registruje pozorovatele, který bude upozorněn při nastání dané změny hry.
     *
     * @param zmenaHry typ změny ve hře, kterou pozorovatel sleduje
     * @param pozorovatel instance pozorovatele, který bude notifikován
     */
    void registruj(ZmenaHry zmenaHry, Pozorovatel pozorovatel);

}

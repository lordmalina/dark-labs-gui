package cz.vse.dark_labs;

/**
 * Rozhraní Pozorovatel definuje metodu, kterou musí implementovat třídy
 * chtějící sledovat změny ve hře (implementují pozorovací vzor).
 *
 * Implementace metody {@code aktualizuj()} budou zavolány při změně sledovaného objektu.
 * Toto rozhraní umožňuje jednoduchý mechanismus notifikace o změnách.
 *
 * @author Jakub Malický
 * @version pro akademický rok 2025/2026
 */
public interface Pozorovatel {
    /**
     * Metoda, která bude volána při notifikaci o změně.
     * Implementace by měla reagovat na tuto událost příslušným způsobem.
     */
    void aktualizuj();
}

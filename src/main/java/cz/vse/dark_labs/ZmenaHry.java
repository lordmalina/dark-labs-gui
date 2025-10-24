package cz.vse.dark_labs;

/**
 * Výčtový typ reprezentující možné změny ve hře,
 * na které se lze registrovat a reagovat v uživatelském rozhraní.
 *
 * - ZMENA_MISTNOSTI: změna aktuální místnosti ve hře
 * - KONEC_HRY: indikace konce hry
 * - ZMENA_V_BATOHU: změna obsahu batohu (inventáře)
 *
 * Tento enum slouží jako typ události pro sledování změn ve hře.
 *
 * @author Jakub Malický
 * @version pro akademický rok 2025/2026
 */
public enum ZmenaHry {
    ZMENA_MISTNOSTI,
    KONEC_HRY,
    ZMENA_V_BATOHU
}

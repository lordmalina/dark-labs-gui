# Chemická laboratoř

## O hře
Jedná se o jednoduchou textovou adventurní hru s vlastním grafickým uživatelským rozhraním (GUI), ve které se hráč ocitne v chemické laboratoři a musí najít cestu ven. Než hráč unikne, musí zničit nebezpečnou mutagen látku X-87.

Hra obsahuje celkem devět prostorů a sedm předmětů, z nichž tři jsou přenosné. Hráč je omezen pravidly, jako je potřeba mít ochranný oblek v kontaminovaných prostorách, nutnost vlastnit přístupové karty pro průchody některými uzamčenými dveřmi, a omezená kapacita batohu. Proto musí hráč často předměty sbírat a odkládat.

Uzamčené průchody jsou jednosměrné, což může vést k situaci, kdy si hráč „zabouchne“ přístupovou kartu a bude muset hru restartovat.

--- 

## Herní příkazy
Ve hře je k dispozici osm příkazů, které hráč může používat k interakci s prostředím:

| Příkaz      | Popis                                                                       |
|-------------|-----------------------------------------------------------------------------|
| inventář    | Vypíše obsah hráčova batohu                                                 |
| jdi [místnost]   | Přesune hráče do sousedního prostoru podle jména                          |
| konec       | Ukončí hru                                                                 |
| nápověda    | Připomene cíl hry a vypíše dostupné příkazy                                |
| polož [věc]        | Položí přenosný předmět do aktuální místnosti                           |
| seber [věc]        | Sebere přenosný předmět do batohu                                      |
| použij [věc]       | Použije nepřenosné předměty nebo aktivuje interakce                      |
| vypiš_info  | Vypíše informace o aktuální místnosti, dostupných předmětech a cestách    |

- V grafické verzi je možné příkazy skládat pomocí tlačítek s příkazy
- Pohyb mezi prostory je možný po kliknutí na sousední prostor v seznamu sousedních prostorů

---

## Cíl hry
Hráč musí zničit látku X-87 pomocí neutralizačního reaktoru a poté spustit odvětrávací systém, aby mohl bezpečně uniknout ven z laboratoře.

---

## Omezení a pravidla
- Kapacita batohu je omezená, není možné nést neomezené množství předmětů.
- Nepřenosné předměty nelze sebrat, ale lze je použít.
- Příkazy musí být zadávány přesně, jinak nejsou rozpoznány.
- Uzamčené dveře mohou být překážkou, proto je potřeba pozorně spravovat přístupové karty.

---

## Tipy pro začátečníky
- Příkazy piš malými písmeny a s diakritikou.
- Pokud nevíš, co dál, použij příkaz „nápověda“ nebo prozkoumej aktuální prostor.
- Sbírej pouze potřebné předměty, pamatuj na omezenou kapacitu batohu.
- Když nevíš kam jít, zkus zkoušet různé směry nebo si vizualizuj mapu.

---

## Jak spustit hru
Stačí naklonovat repozitář na lokální stanici a program spustit ~/src/main/java/cz/vse/dark_labs/Start.java

---

## Ukončení hry
Hru lze kdykoliv ukončit příkazem "konec" nebo tlačítkem "Ukončit" v horním menu


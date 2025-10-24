package cz.vse.dark_labs;

import cz.vse.dark_labs.logika.Prostor;
import javafx.scene.control.ListCell;
import javafx.scene.image.ImageView;

/**
 * Třída ListCellProstor je vlastní implementací buňky seznamu,
 * která zobrazí název prostoru a jeho ikonku.
 * Používá se pro přizpůsobení zobrazení seznamové položky typu {@link Prostor}.
 *
 * V metodě updateItem se nastavuje text a ikona podle aktuálního prostoru.
 * Pokud je položka prázdná, zruší se její text a grafika.
 *
 * Tato třída rozšiřuje {@link ListCell} a je typově specifická pro objekty typu {@link Prostor}.
 *
 * @author Jakub Malický
 * @version pro školní rok 2025/2026
 */
public class ListCellProstor extends ListCell<Prostor> {
    /**
     * Přepisuje metodu updateItem, která aktualizuje obsah buňky v seznamu.
     * Přidává text s názvem prostoru a ikonu obrázku.
     *
     * @param prostor aktuální prostor, který má být zobrazen
     * @param empty  indikátor, zda je buňka prázdná
     */
    @Override
    protected void updateItem(Prostor prostor, boolean empty) {
        super.updateItem(prostor, empty);
        if (empty) {
            setText(null);
            setGraphic(null);
        } else {
            setText(prostor.getNazev());
            ImageView iw = new ImageView(getClass().getResource("prostory/" + prostor.getNazev() + ".png").toExternalForm());
            iw.setFitHeight(100);
            iw.setPreserveRatio(true);
            setGraphic(iw);
        }
    }
}

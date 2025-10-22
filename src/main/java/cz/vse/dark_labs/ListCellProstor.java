package cz.vse.dark_labs;

import cz.vse.dark_labs.logika.Prostor;
import javafx.scene.control.ListCell;
import javafx.scene.image.ImageView;

public class ListCellProstor extends ListCell<Prostor> {
    @Override
    protected void updateItem(Prostor prostor, boolean empty) {
        super.updateItem(prostor, empty);
        if(empty) {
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

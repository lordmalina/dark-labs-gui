package cz.vse.dark_labs;

import cz.vse.dark_labs.logika.Hra;
import cz.vse.dark_labs.logika.IHra;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Optional;

public class HomeController {

    @FXML
    private Button tlacitko;
    @FXML
    private TextArea vystup;
    @FXML
    private TextField vstup;

    private IHra hra = new Hra();

    public static int overPIN() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Ověření PINu");
        dialog.setHeaderText(null);
        dialog.setContentText("Zadejte PIN:");

        Optional<String> result = dialog.showAndWait();

        return result.map(Integer::parseInt).orElse(-1);
    }

    @FXML
    private void initialize() {
        vystup.appendText(hra.vratUvitani() + "\n\n");

        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                vstup.requestFocus();
            }
        });
    }

    @FXML
    private void odesliVstup(ActionEvent actionEvent) {
        String prikaz = vstup.getText();
        vystup.appendText("> " + prikaz+ "\n\n");
        String vysledek = hra.zpracujPrikaz(prikaz);
        vystup.appendText(vysledek + "\n\n");
        vstup.clear();

        if (hra.konecHry()) {
            vystup.appendText(hra.vratEpilog());
            vstup.setDisable(true);
            tlacitko.setDisable(true);
        }
    }

    @FXML
    private void ukoncitHru(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Jste si jisti, že chcete ukončit hru?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            Platform.exit();
        }
    }

    @FXML
    private void restartovatHru(ActionEvent actionEvent) {

    }
}

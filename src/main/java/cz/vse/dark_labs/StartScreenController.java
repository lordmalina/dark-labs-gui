package cz.vse.dark_labs;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import java.io.IOException;
import java.util.Optional;

/**
 * Třída StartScreenController je kontroler pro úvodní obrazovku aplikace.
 * Ovládá tlačítka spuštění hry a ukončení aplikace.
 *
 * Při inicializaci není konkrétně nastavován žádný stav.
 *
 * Metoda openHomeScreen přepíná na hlavní obrazovku hry.
 * Metoda ukoncitHru vyžaduje potvrzení a ukončuje aplikaci.
 *
 * Používá anotaci @FXML k propojení s FXML souborem.
 *
 * @author Jakub Malický
 * @version pro školní rok 2025/2026
 */
public class StartScreenController {

    /**
     * Referenční tlačítko pro spuštění hry.
     */
    @FXML
    private Button startButton;

    /**
     * Inicializační metoda. Momentálně není v ní žádná logika,
     * je zde jen pro případné rozšíření.
     */
    @FXML
    private void initialize() {
        // Místo pro inicializační logiku, pokud bude potřeba
    }

    /**
     * Přesune scénu na hlavní obrazovku hry.
     * Po načtení FXML souboru "home.fxml" a změně scény okna.
     *
     * @param actionEvent událost stisknutí tlačítka
     * @throws IOException pokud dojde k chybě při načítání FXML souboru
     */
    @FXML
    private void openHomeScreen(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("home.fxml"));
        Stage stage = (Stage) startButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    /**
     * Vyvolá potvrzovací okno a po potvrzení ukončí celou aplikaci.
     * Pokud uživatel potvrdí, zavolá Platform.exit().
     *
     * @param actionEvent událost stisknutí tlačítka ukončení
     */
    @FXML
    private void ukoncitHru(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Jste si jisti, že chcete ukončit hru?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            Platform.exit();
        }
    }
}

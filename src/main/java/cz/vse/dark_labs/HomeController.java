package cz.vse.dark_labs;

import cz.vse.dark_labs.logika.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Třída HomeController zajišťuje propojení mezi uživatelským rozhraním
 * (FXML komponenty) a logikou hry. Aktualizuje herní stav, zpracovává vstupy
 * a zobrazuje informace hráči.
 *
 * @author Jakub Malický
 * @version pro akademický rok 2025/2026
 */
public class HomeController {

    @FXML
    private HBox hboxik;
    @FXML
    private HBox hboxik2;
    @FXML
    private ListView<Vec> panelInventare;
    @FXML
    private ImageView hrac;
    @FXML
    private ListView<Prostor> panelVychodu;
    @FXML
    private Button tlacitko;
    @FXML
    private TextArea vystup;
    @FXML
    private TextField vstup;

    private IHra hra = new Hra();

    private ObservableList<Prostor> seznamVychodu = FXCollections.observableArrayList();
    private ObservableList<Vec> seznamVeci = FXCollections.observableArrayList();

    private Map<String, Point2D> souradniceProstoru = new HashMap<>();

    /**
     * Zobrazí dialog pro zadání PINu a vrátí zadanou hodnotu.
     * Pokud uživatel zadání zruší, vrátí -1.
     *
     * @return zadaný PIN jako celé číslo, nebo -1 při zrušení
     */
    public static int overPIN() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Ověření PINu");
        dialog.setHeaderText(null);
        dialog.setContentText("Zadejte PIN:");

        Optional<String> result = dialog.showAndWait();

        return result.map(Integer::parseInt).orElse(-1);
    }

    /**
     * Inicializuje hlavní obrazovku hry po načtení FXML.
     * Nastaví posluchače událostí, připraví výchozí scény a naplní seznamy.
     */
    @FXML
    private void initialize() {
        vystup.appendText(hra.vratUvitani() + "\n\n");

        Platform.runLater(() -> vstup.requestFocus());

        panelVychodu.setItems(seznamVychodu);
        panelInventare.setItems(seznamVeci);

        hra.getHerniPlan().registruj(ZmenaHry.ZMENA_MISTNOSTI, () -> {
            aktualizujSeznamVychodu();
            aktualizujPolohuHrace();
        });
        hra.registruj(ZmenaHry.KONEC_HRY, this::aktualizujKonecHry);
        hra.getBatoh().registruj(ZmenaHry.ZMENA_V_BATOHU, this::aktualizujSeznamVeci);

        aktualizujSeznamVychodu();
        vlozSouradnice();

        panelVychodu.setCellFactory(param -> new ListCellProstor());
    }

    /**
     * Vloží předdefinované souřadnice všech prostorů ve hře.
     */
    private void vlozSouradnice() {
        souradniceProstoru.put("laboratoř", new Point2D(212, 94));
        souradniceProstoru.put("serverovna", new Point2D(56, 94));
        souradniceProstoru.put("sklad_chemikálií", new Point2D(366, 94));
        souradniceProstoru.put("karanténa", new Point2D(56, 183));
        souradniceProstoru.put("ventilace", new Point2D(212, 273));
        souradniceProstoru.put("sklad_odpadů", new Point2D(56, 273));
        souradniceProstoru.put("skleník", new Point2D(212, 183));
        souradniceProstoru.put("kancelář", new Point2D(56, 16));
        souradniceProstoru.put("východ", new Point2D(212, 16));
    }

    /**
     * Aktualizuje zobrazení herního inventáře podle obsahu batohu.
     */
    @FXML
    private void aktualizujSeznamVeci() {
        seznamVeci.clear();
        seznamVeci.addAll(hra.getBatoh().getObsahBatohu().values());
    }

    /**
     * Aktualizuje seznam východů (sousedních místností) v aktuálním prostoru.
     */
    @FXML
    private void aktualizujSeznamVychodu() {
        seznamVychodu.clear();
        seznamVychodu.addAll(hra.getHerniPlan().getAktualniProstor().getVychody());
    }

    /**
     * Změní pozici ikony hráče podle aktuálního prostoru.
     */
    @FXML
    private void aktualizujPolohuHrace() {
        String prostor = hra.getHerniPlan().getAktualniProstor().getNazev();
        hrac.setLayoutX(souradniceProstoru.get(prostor).getX());
        hrac.setLayoutY(souradniceProstoru.get(prostor).getY());
    }

    /**
     * Zpracuje textový vstup z pole a předá ho herní logice.
     *
     * @param actionEvent akce kliknutí na tlačítko odeslání
     */
    @FXML
    private void odesliVstup(ActionEvent actionEvent) {
        String prikaz = vstup.getText();
        vstup.clear();
        zpracujPrikaz(prikaz);
    }

    /**
     * Zpracuje zadaný příkaz a vypíše výsledek do textové oblasti.
     *
     * @param prikaz řetězec s příkazem, který hráč zadal
     */
    private void zpracujPrikaz(String prikaz) {
        vystup.appendText("> " + prikaz + "\n\n");
        String vysledek = hra.zpracujPrikaz(prikaz);
        vystup.appendText(vysledek + "\n\n");
    }

    /**
     * Ukončí hru po potvrzení od uživatele.
     *
     * @param actionEvent událost kliknutí na tlačítko
     */
    @FXML
    private void ukoncitHru(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Jste si jisti, že chcete ukončit hru?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            Platform.exit();
        }
    }

    /**
     * Provádí akce po skončení hry, např. zobrazení epilogu a deaktivaci ovládacích prvků.
     */
    @FXML
    private void aktualizujKonecHry() {
        if (hra.konecHry()) {
            vystup.appendText(hra.vratEpilog());
        }
        vstup.setDisable(hra.konecHry());
        tlacitko.setDisable(hra.konecHry());
        panelVychodu.setDisable(hra.konecHry());
        panelInventare.setDisable(hra.konecHry());
        hboxik.setDisable(hra.konecHry());
        hboxik2.setDisable(hra.konecHry());
    }

    /**
     * Zpracuje kliknutí na položku seznamu východů a provede příkaz "jdi".
     *
     * @param mouseEvent událost kliknutí myši
     */
    @FXML
    private void klikPanelVychodu(MouseEvent mouseEvent) {
        Prostor cil = panelVychodu.getSelectionModel().getSelectedItem();
        if (cil == null) return;
        String prikaz = PrikazJdi.NAZEV + " " + cil.getNazev();
        zpracujPrikaz(prikaz);
    }

    /**
     * Otevře nové okno s nápovědou hry.
     *
     * @param actionEvent událost kliknutí na tlačítko nápovědy
     */
    @FXML
    private void napovedaKlik(ActionEvent actionEvent) {
        Stage napovedaStage = new Stage();
        WebView wv = new WebView();
        Scene napovedaScena = new Scene(wv);
        napovedaStage.setScene(napovedaScena);
        napovedaStage.show();
        wv.getEngine().load(getClass().getResource("napoveda.html").toExternalForm());
    }

    /**
     * Restartuje hru a obnoví výchozí herní stav včetně seznamů a textového výstupu.
     *
     * @param actionEvent událost kliknutí na tlačítko restartu
     */
    @FXML
    private void restartovatHru(ActionEvent actionEvent) {
        hra = new Hra();

        seznamVeci.clear();
        seznamVychodu.clear();

        hra.getHerniPlan().registruj(ZmenaHry.ZMENA_MISTNOSTI, () -> {
            aktualizujSeznamVychodu();
            aktualizujPolohuHrace();
        });
        hra.registruj(ZmenaHry.KONEC_HRY, this::aktualizujKonecHry);
        hra.getBatoh().registruj(ZmenaHry.ZMENA_V_BATOHU, this::aktualizujSeznamVeci);

        aktualizujSeznamVychodu();
        aktualizujSeznamVeci();
        aktualizujPolohuHrace();

        vystup.clear();
        vystup.appendText(hra.vratUvitani() + "\n\n");

        vstup.setDisable(false);
        tlacitko.setDisable(false);
        panelVychodu.setDisable(false);
        panelInventare.setDisable(false);
        hboxik.setDisable(false);
        hboxik2.setDisable(false);

        Platform.runLater(() -> vstup.requestFocus());
    }

    /**
     * Přidá text tlačítka do textového pole příkazu.
     *
     * @param actionEvent událost kliknutí na tlačítko
     */
    @FXML
    private void tlacitkoKlik(ActionEvent actionEvent) {
        Button btn = (Button) actionEvent.getSource();
        String textTlacitka = btn.getText();

        if (!vstup.getText().isEmpty()) {
            vstup.appendText(" ");
        }
        vstup.appendText(textTlacitka);
    }
}

/* Soubor je ulozen v kodovani UTF-8.
 * Kontrola kódování: Příliš žluťoučký kůň úpěl ďábelské ódy. */
package cz.vse.dark_labs;

import cz.vse.dark_labs.logika.Hra;
import cz.vse.dark_labs.logika.IHra;
import cz.vse.dark_labs.uiText.TextoveRozhrani;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

/*******************************************************************************
 * Třída Start je hlavní třídou projektu,
 * který představuje jednoduchou textovou adventuru určenou k dalším úpravám a rozšiřování.
 * Spouští textové nebo grafické uživatelské rozhraní podle parametrů.
 *
 * @author Jarmila Pavlíčková
 * @version ZS 2016/2017
 */
public class Start extends Application
{
    private static String[] programArgs;

    /**
     * Hlavní metoda aplikace, která rozhoduje o způsobu spuštění.
     * Pokud je první argument "text", spustí se textová verze hry v konzoli.
     * Jinak se spustí grafické uživatelské rozhraní JavaFX.
     *
     * @param args Parametry příkazového řádku
     */
    public static void main(String[] args)
    {
        programArgs = args;
        if (args.length > 0 && args[0].equals("text")) {
            IHra hra = new Hra();
            TextoveRozhrani ui = new TextoveRozhrani(hra);
            ui.hraj();
            Platform.exit();
        } else {
            launch();
        }
    }

    /**
     * Kontroluje, zda je hra spuštěna v textovém režimu.
     *
     * @return true pokud první parametr je "text", jinak false
     */
    public static boolean jeHraTextova() {
        return programArgs.length > 0 && programArgs[0].equals("text");
    }

    /**
     * Metoda spuštěná JavaFX, která vytvoří a zobrazí hlavní okno aplikace.
     *
     * @param primaryStage primární okno aplikace poskytované JavaFX
     * @throws Exception Pokud dojde k chybě při načítání rozhraní
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader();
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("start_screen.fxml")));
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setTitle("Dark Labs");
    }
}

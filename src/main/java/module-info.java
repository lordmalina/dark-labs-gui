module cz.vse.dark_labs {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.vse.dark_labs to javafx.fxml;
    exports cz.vse.dark_labs;
}
module cz.vse.dark_labs {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;


    opens cz.vse.dark_labs to javafx.fxml;
    exports cz.vse.dark_labs;
}
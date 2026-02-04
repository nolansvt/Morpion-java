module com.example.morpion {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.morpion to javafx.fxml;
    exports com.example.morpion;
    exports com.example.morpion.Controller;
    opens com.example.morpion.Controller to javafx.fxml;
}
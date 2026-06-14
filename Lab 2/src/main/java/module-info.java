module com.example.lab2 {

    requires javafx.controls;
    requires javafx.fxml;

    opens controller to javafx.fxml;

    exports com.example.lab2;
    exports controller;
    exports model;
}
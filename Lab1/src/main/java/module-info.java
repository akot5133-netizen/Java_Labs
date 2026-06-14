module com.example.lab1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens controller to javafx.fxml;

    exports com.example.lab1;
    exports controller;
    exports model;
}

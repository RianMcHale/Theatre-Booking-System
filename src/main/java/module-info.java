module com.example.theatrebookingsystem2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.theatrebookingsystem2 to javafx.fxml;
    exports com.example.theatrebookingsystem2;
    exports com.example.theatrebookingsystem2.controller;
    opens com.example.theatrebookingsystem2.controller to javafx.fxml;
    exports com.example.theatrebookingsystem2.models;
    opens com.example.theatrebookingsystem2.models to javafx.fxml;
}

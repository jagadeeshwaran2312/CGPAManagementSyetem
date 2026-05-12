module CGPAManagementSystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;
    requires java.sql;
	requires java.desktop;

    // FIX: allow JavaFX to launch Main class
    exports application;

    // Controllers (FXML injection)
    opens application.Controller to javafx.fxml;

    // Entities (TableView reflection)
    opens application.Controller.Entities to javafx.base, javafx.fxml;

    // Optional (safe)
    opens application to javafx.fxml;
}
module com.gestionhotel.gestionhotel {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // Indispensable pour que ton code puisse parler à SQLite !

    opens com.gestionhotel.gestionhotel to javafx.fxml;
    exports com.gestionhotel.gestionhotel;
    opens com.gestionhotel.gestionhotel.model to javafx.fxml;
    exports  com.gestionhotel.gestionhotel.model;
}
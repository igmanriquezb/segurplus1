module com.example.segurplus1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.segurplus1 to javafx.fxml;
    exports com.example.segurplus1;
    exports com.example.segurplus1.dao;
    exports com.example.segurplus1.db;
    exports com.example.segurplus1.model;
}

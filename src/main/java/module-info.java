module com.example.segurplus1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.segurplus1 to javafx.fxml;
    exports com.example.segurplus1;
}
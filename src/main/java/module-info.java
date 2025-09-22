module com.example.togglebutoonejemplo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.togglebutoonejemplo to javafx.fxml;
    exports com.example.togglebutoonejemplo;
}
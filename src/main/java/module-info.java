module com.example.crapsgame2026 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.crapsgame2026 to javafx.fxml;
    exports com.example.crapsgame2026;
}
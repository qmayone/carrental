module com.example.att1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.att1 to javafx.fxml;
    exports com.example.att1;
}
module com.example.telemedicine {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.telemedicine to javafx.fxml;
    exports com.example.telemedicine;
}
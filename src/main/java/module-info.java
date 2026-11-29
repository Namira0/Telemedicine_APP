module com.example.telemedicine_app {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.telemedicine_app to javafx.fxml;
    opens com.example.telemedicine_app.Namira to javafx.fxml, javafx.base;
    exports com.example.telemedicine_app;
}
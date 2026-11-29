package com.example.telemedicine_app;

import com.example.telemedicine_app.Namira.MedicineSellerDashboardController;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        com.example.telemedicine_app.Namira.PhysiotherapistDashboardController.loggedInPhysio =
                new com.example.telemedicine_app.Namira.Physiotherapist("P1", "Dr. Test", "t@mail.com", "Dhaka", "1234", "Female", "01700000000", java.time.LocalDate.of(1995, 1, 1), java.time.LocalDate.now(), true, "LIC-1", "Sports", "BPT", "Clinic", "Bio", "Bangla", 3, 500, false);
        MedicineSellerDashboardController.loggedInSeller =
                new com.example.telemedicine_app.Namira.MedicineSeller("B1","Test seller","n@gmail.com","Dhaka1230","191026","Female","01775028355", java.time.LocalDate.of(2003,7,1), java.time.LocalDate.now(), true, "BTS-19", "LAZFARMA", "UTTARA",9, 9);

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("MedicineSellerDashboardView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}

package com.example.telemedicine_app.Namira;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;

public class MedicineSellerDashboardController {
    public static MedicineSeller loggedInSeller;

    @javafx.fxml.FXML
    public void initialize() {
    }
    private void comingSoon(){
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("This feature is coming soon.");
        a.showAndWait();
    }
    @javafx.fxml.FXML
    public void profileButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void salesReportsButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void trackDeliveryButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void processOrderButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void returnAndRefundsButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void prepareOrdersButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void pricesAndOffersButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void manageInventoryButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void checkAvailabiltyButtonOA(ActionEvent actionEvent) {
    }
}
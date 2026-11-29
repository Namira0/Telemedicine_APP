package com.example.telemedicine_app.Namira;

import com.example.telemedicine_app.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class TreatmentPlanViewController
{
    @javafx.fxml.FXML
    private TextField durationPerWeekTF;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan,String> patientIdTableColumn;
    @javafx.fxml.FXML
    private TextArea diagnosisTA;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan,Integer> sessionPerWeekTableColumn;
    @javafx.fxml.FXML
    private TextField planIDTF;
    @javafx.fxml.FXML
    private TextArea precautionsTA;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, LocalDate> startDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan,Integer> durationPerWeekTableColumn;
    @javafx.fxml.FXML
    private TextField physioIDTF;
    @javafx.fxml.FXML
    private TextArea exerciseTA;
    @javafx.fxml.FXML
    private TextField sessionPerWeekTF;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan,Integer> totalSessionTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan,String> planIdTableColumn;
    @javafx.fxml.FXML
    private TextArea goalsTA;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private TextField patientIDTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("PhysiotherapistDashboardView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("There's error, Dashboard could not open");
            a.showAndWait();

        }
    }

    @javafx.fxml.FXML
    public void addButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void deleteButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateButtonOA(ActionEvent actionEvent) {
    }
}
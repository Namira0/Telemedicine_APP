package com.example.telemedicine_app.Namira;

import com.example.telemedicine_app.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TreatmentPlanViewController {
    @javafx.fxml.FXML
    private TextField durationPerWeekTF;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, String> patientIdTableColumn;
    @javafx.fxml.FXML
    private TextArea diagnosisTA;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, Integer> sessionPerWeekTableColumn;
    @javafx.fxml.FXML
    private TextField planIDTF;
    @javafx.fxml.FXML
    private TextArea precautionsTA;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, LocalDate> startDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, Integer> durationPerWeekTableColumn;
    @javafx.fxml.FXML
    private TextField physioIDTF;
    @javafx.fxml.FXML
    private TextArea exerciseTA;
    @javafx.fxml.FXML
    private TextField sessionPerWeekTF;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, Integer> totalSessionTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TreatmentPlan, String> planIdTableColumn;
    @javafx.fxml.FXML
    private TextArea goalsTA;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private TextField patientIDTF;

    private ArrayList<TreatmentPlan> planList = new ArrayList<>();
    @javafx.fxml.FXML
    private TableView<TreatmentPlan> TreatmentPlanTableView;

    // TreatmentPlan(String planId, String patientId, String physioId,
    // String diagnosis, String goals, String exercises,
    //LocalDate startDate, int sessionperWeek, int durationWeeks, String precautions)

    @javafx.fxml.FXML
    public void initialize() {
        planIdTableColumn.setCellValueFactory(new PropertyValueFactory<TreatmentPlan, String>("planId"));
        patientIdTableColumn.setCellValueFactory(new PropertyValueFactory<TreatmentPlan, String>("patientId"));
        startDateTableColumn.setCellValueFactory(new PropertyValueFactory<TreatmentPlan, LocalDate>("startDate"));
        sessionPerWeekTableColumn.setCellValueFactory(new PropertyValueFactory<TreatmentPlan, Integer>("sessionperWeek"));
        durationPerWeekTableColumn.setCellValueFactory(new PropertyValueFactory<TreatmentPlan, Integer>("durationWeeks"));
        totalSessionTableColumn.setCellValueFactory(new PropertyValueFactory<TreatmentPlan, Integer>("totalSessions"));

        physioIDTF.setText(PhysiotherapistDashboardController.loggedInPhysio.getUserId());
        physioIDTF.setEditable(false);

        readFromFile();
        showPlans();
    }

    private void readFromFile() {
        planList.clear();
        File f = new File("TreatmentPlan.bin");
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                ois = new ObjectInputStream(new FileInputStream(f));
                while (true) {
                    planList.add((TreatmentPlan) ois.readObject());
                }
            }
        } catch (Exception e) {

        }
        try {
            if (ois != null) ois.close();
        } catch (Exception e2) {
        }

    }

    private void saveToFile() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("TreatmentPlan.bin"));
            for (TreatmentPlan TP : planList) {
                oos.writeObject(TP);
            }
            oos.close();
        } catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("File Could not Save");
            a.showAndWait();
        }
    }

    public void showMedicines() {
        TreatmentPlanTableView.getItems().clear();
        for (TreatmentPlan TP : planList) {
            TreatmentPlanTableView.getItems().add(TP);
        }
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void showPlans() {
        TreatmentPlanTableView.getItems().clear();
        for (TreatmentPlan TP : planList) {
            if (TP.getPhysioId().equals(PhysiotherapistDashboardController.loggedInPhysio.getUserId())) {
                TreatmentPlanTableView.getItems().add(TP);
            }
        }
    }

    private boolean isValid() {
        if (physioIDTF.getText().isEmpty() || patientIDTF.getText().isEmpty()
                || diagnosisTA.getText().isEmpty() || goalsTA.getText().isEmpty()
                || exerciseTA.getText().isEmpty() || precautionsTA.getText().isEmpty()
                || sessionPerWeekTF.getText().isEmpty() || durationPerWeekTF.getText().isEmpty()) {
            showError("Please fill all the fields");
            return false;
        }
        if (startDateDP.getValue() == null) {
            showError("Please select an expiry date");
            return false;
        }
        return true;
    }

    private void clearFields() {
        planIDTF.clear();
        patientIDTF.clear();
        diagnosisTA.clear();
        goalsTA.clear();
        exerciseTA.clear();
        precautionsTA.clear();
        sessionPerWeekTF.clear();
        durationPerWeekTF.clear();
        startDateDP.setValue(null);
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
        if (!isValid()) return;
        if (startDateDP.getValue().isBefore(LocalDate.now())) {
            showError("Start Date can not be past date");
        }
        for (TreatmentPlan TP : planList) {
            if (TP.getPlanId().equals(planIDTF.getText())) {
                showError("This plan id already exists");
                return;
            }
        }
        try {
            int perweek = Integer.parseInt(sessionPerWeekTF.getText());
            int durationweek = Integer.parseInt(durationPerWeekTF.getText());
            TreatmentPlan TP = new TreatmentPlan(planIDTF.getText(), patientIDTF.getText(), physioIDTF.getText(),
                    diagnosisTA.getText(), goalsTA.getText(), exerciseTA.getText(),
                    startDateDP.getValue(), perweek, durationweek, precautionsTA.getText());
            planList.add(TP);
            saveToFile();
            showPlans();
            clearFields();
        } catch (Exception e) {
            showError("Sessions per week and duration per week must be numbers");
        }
    }

    @javafx.fxml.FXML
    public void deleteButtonOA(ActionEvent actionEvent) {
        TreatmentPlan selected = TreatmentPlanTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("please select a plan from the table");
            return;
        }
        planList.remove(selected);
        saveToFile();
        showPlans();
    }

    @javafx.fxml.FXML
    public void updateButtonOA(ActionEvent actionEvent) {
        TreatmentPlan selected = TreatmentPlanTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("please select a Treatment Plan from the table");
            return;
        }
        if (!isValid()) return;
        try {
            int perweek = Integer.parseInt(sessionPerWeekTF.getText());
            int durationweek = Integer.parseInt(durationPerWeekTF.getText());

            selected.setPatientId(patientIDTF.getText());
            selected.setDiagnosis(diagnosisTA.getText());
            selected.setGoals(goalsTA.getText());
            selected.setExercises(exerciseTA.getText());
            selected.setStartDate(startDateDP.getValue());
            selected.setSessionperWeek(perweek);
            selected.setDurationWeeks(durationweek);
            selected.setPrecautions(precautionsTA.getText());

            saveToFile();
            showPlans();
            clearFields();
        } catch (Exception e) {
            showError("Sessions and Duration must be numbers");
        }
    }
}
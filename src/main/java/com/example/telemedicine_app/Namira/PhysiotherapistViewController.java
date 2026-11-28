package com.example.telemedicine_app.Namira;

import com.example.telemedicine_app.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class PhysiotherapistViewController
{

    @javafx.fxml.FXML
    private TextField licenseNoTextField;
    @javafx.fxml.FXML
    private TextField languageSpokenTextField;
    @javafx.fxml.FXML
    private TextField consultationFeeTextField;
    @javafx.fxml.FXML
    private TextField specializationTextField;
    @javafx.fxml.FXML
    private TextField yearsOfExperienceTextField;
    @javafx.fxml.FXML
    private TextArea bioTextArea;
    @javafx.fxml.FXML
    private TextField qualificationTextField;
    @javafx.fxml.FXML
    private TextField clinicNameTextField;

    @javafx.fxml.FXML
    public void initialize() {
        Physiotherapist p = PhysiotherapistDashboardController.loggedInPhysio;
        if (p == null) return;
        licenseNoTextField.setText(p.getLicenseNO());
        specializationTextField.setText(p.getSpecialization());
        qualificationTextField.setText(p.getQualification());
        clinicNameTextField.setText(p.getClinicName());
        languageSpokenTextField.setText(p.getLanguageSpoken());
        yearsOfExperienceTextField.setText(String.valueOf(p.getYearsOfExperience()));
        consultationFeeTextField.setText(String.valueOf(p.getConsultationFee()));
        bioTextArea.setText(p.getBio());
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    private boolean isValid() {
        if (specializationTextField.getText().isEmpty()) { showError("Specialization is empty"); return false; }
        if (qualificationTextField.getText().isEmpty()) { showError("Qualification is empty"); return false; }
        if (clinicNameTextField.getText().isEmpty()) { showError("Clinic name is empty"); return false; }
        if (languageSpokenTextField.getText().isEmpty()) { showError("Language is empty"); return false; }
        if (yearsOfExperienceTextField.getText().isEmpty()) { showError("Years of experience is empty"); return false; }
        if (consultationFeeTextField.getText().isEmpty()) { showError("Consultation fee is empty"); return false; }
        if (bioTextArea.getText().isEmpty()) { showError("Bio is empty"); return false; }
        return true;
    }

    private void saveToFile(Physiotherapist updated) {
        ArrayList<Physiotherapist> list = new ArrayList<>();
        try {
            File f = new File("Physiotherapist.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true) {
                list.add((Physiotherapist) ois.readObject());
            }
        } catch (Exception e) {
            // reached end of file
        }
        try {
            File f = new File("Physiotherapist.bin");
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            boolean found = false;
            for (Physiotherapist p : list) {
                if (p.getUserId().equals(updated.getUserId())) {
                    oos.writeObject(updated);
                    found = true;
                } else {
                    oos.writeObject(p);
                }
            }
            if (!found){
                oos.writeObject(updated);
            }
            oos.close();
        } catch (Exception e) {
            showError("Could not save file");
        }
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PhysiotherapistDashboardView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            showError("Could not open the dashboard");
        }
    }

    @javafx.fxml.FXML
    public void saveButtonOA(ActionEvent actionEvent) {
        if (!isValid()) return;
        int years;
        double fee;
        try {
            years =Integer.parseInt(yearsOfExperienceTextField.getText());
            fee = Double.parseDouble(consultationFeeTextField.getText());
        } catch (Exception e){
            showError("Years & Consultation Fess must be numbers");
            return;
        }
        Physiotherapist p = PhysiotherapistDashboardController.loggedInPhysio;
        p.setSpecialization(specializationTextField.getText());
        p.setQualification(qualificationTextField.getText());
        p.setClinicName(clinicNameTextField.getText());
        p.setYearsOfExperience(years);
        p.setLanguageSpoken(languageSpokenTextField.getText());
        p.setConsultationFee(fee);
        p.setBio(bioTextArea.getText());
        saveToFile(p);
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Profile saved");
        a.showAndWait();
    }
}
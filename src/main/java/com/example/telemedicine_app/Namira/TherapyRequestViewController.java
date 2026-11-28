package com.example.telemedicine_app.Namira;

import com.example.telemedicine_app.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TherapyRequestViewController
{
    @javafx.fxml.FXML
    private TableColumn<TherapyRequest,String> requestIdTableColumn;
    @javafx.fxml.FXML
    private TextField patientIdTextField;
    @javafx.fxml.FXML
    private TableColumn<TherapyRequest, String> therapyTypeTableColumn;
    @javafx.fxml.FXML
    private DatePicker prefferedDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> statusCB;
    @javafx.fxml.FXML
    private TextField doctorIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> urgencyCB;
    @javafx.fxml.FXML
    private TableColumn<TherapyRequest, LocalDate> preferredDateTableColumn;
    @javafx.fxml.FXML
    private TextArea declineReasonTextArea;
    @javafx.fxml.FXML
    private TableColumn<TherapyRequest,String> patiendIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TherapyRequest,String> statusTableColumn;
    @javafx.fxml.FXML
    private TextField physioIdTextField;
    @javafx.fxml.FXML
    private TableColumn<TherapyRequest,String> urgencyTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> therapyTypeCB;
    @javafx.fxml.FXML
    private TableView<TherapyRequest> therapyRequestTableView;
    @javafx.fxml.FXML
    private ComboBox<String> affectedBodyAreaCB;
    @javafx.fxml.FXML
    private TextArea requestReasonTextArea;
    @javafx.fxml.FXML
    private TextField requestIdTextField;

    private ArrayList<TherapyRequest> allRequest = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        therapyTypeCB.getItems().addAll("Physical Therapy","Sports Rehab","Post-Surgery Rehab","Back Pain Therapy", "Neck Pain Therapy");
        statusCB.getItems().addAll("All","Pending","Accepted","Declined");
        statusCB.setValue("All");
        affectedBodyAreaCB.getItems().addAll("Neck", "Shoulder", "Back", "Knee", "Ankle", "Hip", "Wrist", "Full Body");
        urgencyCB.getItems().addAll("Low","Medium","High");

        patiendIdTableColumn.setCellValueFactory(new PropertyValueFactory<TherapyRequest,String>("patientId"));
        requestIdTableColumn.setCellValueFactory(new PropertyValueFactory<TherapyRequest,String>("requestId"));
        therapyTypeTableColumn.setCellValueFactory(new PropertyValueFactory<TherapyRequest,String>("therapyType"));
        preferredDateTableColumn.setCellValueFactory(new PropertyValueFactory<TherapyRequest,LocalDate>("preferredDate"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<TherapyRequest,String>("status"));
        urgencyTableColumn.setCellValueFactory(new PropertyValueFactory<TherapyRequest,String>("urgency"));

        physioIdTextField.setText(PhysiotherapistDashboardController.loggedInPhysio.getUserId());
        physioIdTextField.setEditable(false);

        readFromFile();
        showRequests();

    }
    private void readFromFile(){
        allRequest.clear();
        File f = new File("TherapyRequest.bin");
        ObjectInputStream ois = null;
        try {
            if (f.exists()){
                ois = new ObjectInputStream(new FileInputStream(f));
                while (true){
                    allRequest.add((TherapyRequest) ois.readObject());
                }
            }
        } catch (Exception e) {

        }
        try { if( ois != null) ois.close(); }catch (Exception e2){ }

    }
    private void saveToFile(){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("TherapyRequest.bin"));
            for (TherapyRequest r : allRequest){
                oos.writeObject(r);
            }
            oos.close();
        }catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("File Could not Save");
            a.showAndWait();
        }
    }
    private void showRequests(){
        therapyRequestTableView.getItems().clear();
        String selected = statusCB.getValue();
        for (TherapyRequest r : allRequest){
            if (r.getPhysioId().equals(PhysiotherapistDashboardController.loggedInPhysio.getUserId())){
                if (selected.equals("All") || r.getStatus().equals(selected)) {
                    therapyRequestTableView.getItems().add(r);
                }
            }
        }
    }
    private void showError(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }
    private boolean isValid(){
        if (requestIdTextField.getText().isEmpty()){
            showError("Request Id can not be empty");
            return false;
        }
        if (patientIdTextField.getText().isEmpty()){
            showError("Patient Id can not be empty");
            return false;
        }
        if (doctorIdTextField.getText().isEmpty()){
            showError("Doctor Id can not be empty");
            return false;
        }
        if (therapyTypeCB.getValue() == null){
            showError("Select a therapy type");
            return false;
        }
        if (affectedBodyAreaCB.getValue() == null){
            showError("Select affected body area");
            return false;
        }
        if (urgencyCB.getValue() == null){
            showError("Select an urgency");
            return false;
        }
        if (prefferedDateDatePicker.getValue() == null){
            showError("Select a preferred date for the session");
            return false;
        }
        if (requestReasonTextArea.getText().isEmpty()){
            showError("Write a reason for the therapy");
            return false;
        }
        return true;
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
    public void declineButtonOA(ActionEvent actionEvent) {
        TherapyRequest selected = therapyRequestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a request first");
            a.showAndWait();
            return ;
        }
        if (declineReasonTextArea.getText().isEmpty()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("please write a decline reason");
            a.showAndWait();
            return;
        }
        selected.decline(declineReasonTextArea.getText());
        declineReasonTextArea.clear();
        saveToFile();
        showRequests();
    }

    @javafx.fxml.FXML
    public void acceptButtonOA(ActionEvent actionEvent) {
        TherapyRequest selected = therapyRequestTableView.getSelectionModel().getSelectedItem();
        if (selected == null){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a request first");
            a.showAndWait();
            return;
        }
        selected.accept();
        saveToFile();
        showRequests();
    }

    @javafx.fxml.FXML
    public void addRequestButtonOA(ActionEvent actionEvent) {
        if (!isValid()) return;
        for (TherapyRequest r : allRequest){
            if (r.getRequestId().equals(requestIdTextField.getText())){
                showError("This request ID already exists");
                return;
            }
        }
        TherapyRequest newRequest = new TherapyRequest(requestIdTextField.getText(),patientIdTextField.getText(),physioIdTextField.getText(),doctorIdTextField.getText(),therapyTypeCB.getValue(),requestReasonTextArea.getText(),affectedBodyAreaCB.getValue(),urgencyCB.getValue(),prefferedDateDatePicker.getValue(),"Pending", "");
        allRequest.add(newRequest);
        saveToFile();
        showRequests();
        requestIdTextField.clear();
        patientIdTextField.clear();
        doctorIdTextField.clear();
        requestReasonTextArea.clear();
        therapyTypeCB.setValue(null);
        affectedBodyAreaCB.setValue(null);
        urgencyCB.setValue(null);
        prefferedDateDatePicker.setValue(null);
    }

    @javafx.fxml.FXML
    public void statusComboBoxOA(ActionEvent actionEvent) {
        showRequests();
    }
}
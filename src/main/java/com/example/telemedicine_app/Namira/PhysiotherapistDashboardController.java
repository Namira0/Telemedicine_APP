package com.example.telemedicine_app.Namira;

import com.example.telemedicine_app.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class PhysiotherapistDashboardController
{
    public static Physiotherapist loggedInPhysio;
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void sessionrecordsButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("TherapySessionView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void therapysessionsButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("TherapySessionView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }

    }

    @javafx.fxml.FXML
    public void appointmentsButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("TherapySessionView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }
    @javafx.fxml.FXML
    public void patientmedicalReportButtonOA(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("This feature is coming soon.");
        a.showAndWait();
    }

    @javafx.fxml.FXML
    public void threapyrequestButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ThreapyRequestView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void logoutButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void assessconditionButtonOA(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("This feature is coming soon.");
        a.showAndWait();
    }

    @javafx.fxml.FXML
    public void followUpsButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FollowUpView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }

    }

    @javafx.fxml.FXML
    public void exercisesButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ExerciseView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void treatmentplansButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("TreatmentPlanView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void profileButtonOA(ActionEvent actionEvent) {
        try{
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PhysiotherapistView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (Exception e){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not open the screen");
            a.showAndWait();
        }
    }
}
package com.example.telemedicine_app.Namira;

import com.example.telemedicine_app.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class TherapySessionViewController
{
    @javafx.fxml.FXML
    private TextField sessionIDTF;
    @javafx.fxml.FXML
    private TextArea therapyInstructionsTA;
    @javafx.fxml.FXML
    private TableColumn<TherapySession,String> sessionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TherapySession,String> requestIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TherapySession, LocalDate> sessionDateTableColumn;
    @javafx.fxml.FXML
    private TextArea consultationNotesTA;
    @javafx.fxml.FXML
    private TextField meetingLinkTF;
    @javafx.fxml.FXML
    private TextArea cancelReasonTA;
    @javafx.fxml.FXML
    private ComboBox<String> durationInMinCB;
    @javafx.fxml.FXML
    private TableColumn<TherapySession, String> statusTableColumn;
    @javafx.fxml.FXML
    private DatePicker sessionDateDP;
    @javafx.fxml.FXML
    private TableView<TherapySession> therapySessionTableView;
    @javafx.fxml.FXML
    private ComboBox<Integer> startingTimeCB;
    @javafx.fxml.FXML
    private TextField requestIDTF;
    @javafx.fxml.FXML
    private TextField statusTF;
    @javafx.fxml.FXML
    private TableColumn<TherapySession,Integer> startTimeTableColumn;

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
    public void cancelButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void resheduleButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void saveNotesButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void saveButtonOA(ActionEvent actionEvent) {
    }
}
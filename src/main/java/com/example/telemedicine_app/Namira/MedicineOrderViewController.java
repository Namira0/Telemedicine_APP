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

public class MedicineOrderViewController
{
    @javafx.fxml.FXML
    private TextField deliveryPersonNameTextField;
    @javafx.fxml.FXML
    private TextField totalPriceTextField;
    @javafx.fxml.FXML
    private TextField prescriptionIDTextField;
    @javafx.fxml.FXML
    private TextArea rejectionReasonTextArea;
    @javafx.fxml.FXML
    private TableColumn<MedicineOrder,String> patientIDTableColumn;
    @javafx.fxml.FXML
    private TextArea deliveryAddressTextArea;
    @javafx.fxml.FXML
    private TextField patientIDTextField;
    @javafx.fxml.FXML
    private TableColumn<MedicineOrder,String> orderIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MedicineOrder,String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MedicineOrder,Double> totalPriceTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TextField orderIDTextField;
    @javafx.fxml.FXML
    private TextField deliveryPersonPhoneTextField;
    @javafx.fxml.FXML
    private TableColumn<MedicineOrder, LocalDate> orderDateTableColumn;
    @javafx.fxml.FXML
    private TextField selelrIDTextField;
    @javafx.fxml.FXML
    private TableView<MedicineOrder> medicineOrderTableView;

    private ArrayList<MedicineOrder> orderList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("All", "Pending","Accepted","Rejected","Out for delivery","Delivered");
        statusComboBox.setValue("All");

        orderIDTableColumn.setCellValueFactory(new PropertyValueFactory<MedicineOrder,String>("orderId"));
        patientIDTableColumn.setCellValueFactory(new PropertyValueFactory<MedicineOrder,String>("patientId"));
        orderDateTableColumn.setCellValueFactory(new PropertyValueFactory<MedicineOrder,LocalDate>("orderDate"));
        totalPriceTableColumn.setCellValueFactory(new PropertyValueFactory<MedicineOrder,Double>("totalPrice"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<MedicineOrder,String>("status"));

        selelrIDTextField.setText(MedicineSellerDashboardController.loggedInSeller.getUserId());
        selelrIDTextField.setEditable(false);
        orderIDTextField.setEditable(false);
        patientIDTextField.setEditable(false);
        prescriptionIDTextField.setEditable(false);
        totalPriceTextField.setEditable(false);
        deliveryAddressTextArea.setEditable(false);

        readFromFile();

        //Temporary
        if(orderList.isEmpty()){
            orderList.add(new MedicineOrder("77","101",MedicineSellerDashboardController.loggedInSeller.getUserId(),"199",LocalDate.now(),"Uttara",250.0,"Pending","","",""));
            saveToFile();
        }
        showOrders();
    }
    private void readFromFile(){
        orderList.clear();
        File f = new File("MedicineOrder.bin");
        ObjectInputStream ois = null;
        try {
            if (f.exists()){
                ois = new ObjectInputStream(new FileInputStream(f));
                while (true){
                    orderList.add((MedicineOrder) ois.readObject());
                }
            }
        } catch (Exception e) {

        }
        try { if( ois != null) ois.close(); }catch (Exception e2){ }

    }
    private void saveToFile(){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("MedicineOrder.bin"));
            for (MedicineOrder mr : orderList) {
                oos.writeObject(mr);
            }
            oos.close();
        }catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("File Could not Save");
            a.showAndWait();
        }
    }
    public void showMedicines(){
        medicineOrderTableView.getItems().clear();
        for (MedicineOrder mr : orderList){
            medicineOrderTableView.getItems().add(mr);
        }
    }
    private void showError(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }
    private void showOrders(){
        medicineOrderTableView.getItems().clear();
        for (MedicineOrder mr : orderList){
            if (mr.getSellerId().equals(MedicineSellerDashboardController.loggedInSeller.getUserId())){
                if (statusComboBox.getValue().equals("All") || mr.getStatus().equals(statusComboBox.getValue())){
                    medicineOrderTableView.getItems().add(mr);
                }
            }
        }
    }
    private MedicineOrder getSelected(){
        MedicineOrder Selected = medicineOrderTableView.getSelectionModel().getSelectedItem();
        if (Selected == null){
            showError("please select an order from the table");

        }
        return Selected;
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("MedicineSellerDashboardView.fxml"));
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
    public void updateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void rejectButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void assignDeliveryButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void acceptButtonOA(ActionEvent actionEvent) {
    }
}
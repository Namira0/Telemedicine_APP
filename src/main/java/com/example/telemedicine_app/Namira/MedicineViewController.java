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

public class MedicineViewController
{
    @javafx.fxml.FXML
    private TextField stockQuantityTextField;
    @javafx.fxml.FXML
    private TextField strengthTextField;
    @javafx.fxml.FXML
    private TextField reorderLevelTextField;
    @javafx.fxml.FXML
    private TextField discountPercentTextField;
    @javafx.fxml.FXML
    private TextField unitPriceTextField;
    @javafx.fxml.FXML
    private CheckBox prescriptionRequireCheckBox;
    @javafx.fxml.FXML
    private TextField sellerIDTextField;
    @javafx.fxml.FXML
    private TableColumn<Medicine,Double> discountPercentageTableColumn;
    @javafx.fxml.FXML
    private TextField brandNameTextField;
    @javafx.fxml.FXML
    private TableColumn<Medicine, String> brandNameTableColumn;
    @javafx.fxml.FXML
    private DatePicker expiryDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<Medicine,String> medicineIDTableColumn;
    @javafx.fxml.FXML
    private TextField medicineIDTextField;
    @javafx.fxml.FXML
    private TableColumn<Medicine,Integer> stockQuantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Medicine,Double> unitPriceTableColumn;
    @javafx.fxml.FXML
    private TableView<Medicine> medicineTableView;
    @javafx.fxml.FXML
    private TextField genricNameTextField;
    @javafx.fxml.FXML
    private TableColumn<Medicine, LocalDate> expiryDateTableColumn;
    @javafx.fxml.FXML
    private TextField manufacturerTextField;

    private ArrayList <Medicine> medicineList = new ArrayList<>();


    @javafx.fxml.FXML
    public void initialize() {
        medicineIDTableColumn.setCellValueFactory(new PropertyValueFactory<Medicine,String>("medicineId"));
        brandNameTableColumn.setCellValueFactory(new PropertyValueFactory<Medicine,String>("brandName"));
        unitPriceTableColumn.setCellValueFactory(new PropertyValueFactory<Medicine,Double>("unitPrice"));
        stockQuantityTableColumn.setCellValueFactory(new PropertyValueFactory<Medicine,Integer>("stockQuantity"));
        expiryDateTableColumn.setCellValueFactory(new PropertyValueFactory<Medicine,LocalDate>("expiryDate"));
        discountPercentageTableColumn.setCellValueFactory(new PropertyValueFactory<Medicine,Double>("discountPercent"));

        sellerIDTextField.setText(MedicineSellerDashboardController.loggedInSeller.getUserId());
        sellerIDTextField.setEditable(false);

        readFromFile();
        showMedicines();
    }
    private void readFromFile(){
        medicineList.clear();
        File f = new File("Medicine.bin");
        ObjectInputStream ois = null;
        try {
            if (f.exists()){
                ois = new ObjectInputStream(new FileInputStream(f));
                while (true){
                    medicineList.add((Medicine) ois.readObject());
                }
            }
        } catch (Exception e) {

        }
        try { if( ois != null) ois.close(); }catch (Exception e2){ }

    }
    private void saveToFile(){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Medicine.bin"));
            for (Medicine m : medicineList) {
                oos.writeObject(m);
            }
            oos.close();
        }catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("File Could not Save");
            a.showAndWait();
        }
    }
    public void showMedicines(){
        medicineTableView.getItems().clear();
        for (Medicine m : medicineList){
            medicineTableView.getItems().add(m);
        }
    }
    private void showError(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }
    private boolean isValid(){
        if (medicineIDTextField.getText().isEmpty() || brandNameTextField.getText().isEmpty()
                || genricNameTextField.getText().isEmpty() || manufacturerTextField.getText().isEmpty()
                || strengthTextField.getText().isEmpty() || unitPriceTextField.getText().isEmpty()
                || discountPercentTextField.getText().isEmpty() || stockQuantityTextField.getText().isEmpty()
                || reorderLevelTextField.getText().isEmpty()){
            showError("Please fill all the fields");
            return false;
        }
        if (expiryDateDatePicker.getValue()==null){
            showError("Please select an expiry date");
            return false;
        }
        return true;
    }

    private void clearFields(){
        medicineIDTextField.clear();
        brandNameTextField.clear();
        genricNameTextField.clear();
        manufacturerTextField.clear();
        strengthTextField.clear();
        unitPriceTextField.clear();
        discountPercentTextField.clear();
        stockQuantityTextField.clear();
        reorderLevelTextField.clear();
        expiryDateDatePicker.setValue(null);
        prescriptionRequireCheckBox.setSelected(false);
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
    public void addButtonOA(ActionEvent actionEvent) {
        if (!isValid()) return;
        for (Medicine m : medicineList){
            if (m.getMedicineId().equals(medicineIDTextField.getText())){
                showError("This medicine is already exists");
                return;
            }
        }
    try {
        double price = Double.parseDouble(unitPriceTextField.getText());
        double discount = Double.parseDouble(discountPercentTextField.getText());
        int stock = Integer.parseInt(stockQuantityTextField.getText());
        int reorder = Integer.parseInt(reorderLevelTextField.getText());

        Medicine m = new Medicine(medicineIDTextField.getText(),sellerIDTextField.getText(),
        brandNameTextField.getText(), genricNameTextField.getText(),
        manufacturerTextField.getText(),strengthTextField.getText(),
        price,discount,stock,reorder,expiryDateDatePicker.getValue(),prescriptionRequireCheckBox.isSelected());
        medicineList.add(m);
        saveToFile();
        showMedicines();
        clearFields();
} catch (Exception e){
        showError("Price,Discount,Stock,Reorder Level must be numbetrs");
    }
}

    @javafx.fxml.FXML
    public void deleteButtonOA(ActionEvent actionEvent) {
        Medicine selected = medicineTableView.getSelectionModel().getSelectedItem();
        if (selected==null){
            showError("Please select a medicine from the table");
            return;
        }
        medicineList.remove(selected);
        saveToFile();
        showMedicines();
    }

    @javafx.fxml.FXML
    public void updateButtonOA(ActionEvent actionEvent) {
        Medicine selected = medicineTableView.getSelectionModel().getSelectedItem();
        if (selected == null){
            showError("please select a medicine from the table");
            return;
        }
        if (unitPriceTextField.getText().isEmpty() || discountPercentTextField.getText().isEmpty()
            || stockQuantityTextField.getText().isEmpty() || reorderLevelTextField.getText().isEmpty()
            || expiryDateDatePicker.getValue()== null){
            showError("please enter the price,discount,stock,reorder level and expiry date");
            return;
        }
        try {
            double price = Double.parseDouble(unitPriceTextField.getText());
            double discount = Double.parseDouble(discountPercentTextField.getText());
            int stock = Integer.parseInt(stockQuantityTextField.getText());
            int reorder =Integer.parseInt(reorderLevelTextField.getText());

            selected.setUnitPrice(price);
            selected.setDiscountPercent(discount);
            selected.setStockQuantity(stock);
            selected.setReorderLevel(reorder);
            selected.setExpiryDate(expiryDateDatePicker.getValue());
            selected.setPrescriptionRequired(prescriptionRequireCheckBox.isSelected());


            saveToFile();
            showMedicines();
            clearFields();
        } catch (Exception e){
            showError("Price,discount, stock and reorder level must be numbers");
        }
    }
}
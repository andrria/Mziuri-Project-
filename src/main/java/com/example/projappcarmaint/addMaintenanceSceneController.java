package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class addMaintenanceSceneController implements Initializable {

    @FXML
    private Label FuelTypeLabel;

    @FXML
    private TextField IntervalField;

    @FXML
    private TextField LastChangeField;

    @FXML
    private TextField MaintenanceField;

    @FXML
    private Label ManufacturerLabel;

    @FXML
    private Label MileageLabel;

    @FXML
    private Label ModelLabel;

    @FXML
    private Label errorLabel1;

    @FXML
    private Label errorLabel2;

    @FXML
    private Label nameLabel;

    @FXML
    private Label successLabel;

    @FXML
    void onAddButton() {
        if(Utility.currentCarId == 0){
            errorLabel1.setText("Please add a car first");
            return;
        }
        String maintenanceName = MaintenanceField.getText().trim();
        String lastChangeText = LastChangeField.getText().trim();
        String intervalText = IntervalField.getText().trim();
        if (maintenanceName.isEmpty() || lastChangeText.isEmpty() || intervalText.isEmpty()){
            successLabel.setText("");
            errorLabel1.setText("Please fill in all fields");
            errorLabel2.setText("");
            return;
        }
        int lastChange;
        int interval;
        try{
            lastChange = Integer.parseInt(lastChangeText);
            interval = Integer.parseInt(intervalText);
            if(lastChange < 0){
                successLabel.setText("");
                errorLabel1.setText("Last change mileage cannot be ");
                errorLabel2.setText("less than zero");
                return;
            }
            if(interval <= 0){
                successLabel.setText("");
                errorLabel1.setText("Interval must be");
                errorLabel2.setText("more than zero");
                return;
            }
        }catch(NumberFormatException e){
            successLabel.setText("");
            errorLabel1.setText("Mileage and interval");
            errorLabel2.setText("must be numbers");
            return;
        }
        try{
            Connection connection = DriverManager.getConnection(Utility.url, Utility.user,
                    Utility.password);
            PreparedStatement getMileage = connection.prepareStatement(
                    "select current_mileage from cars where id = ?");
            getMileage.setInt(1, Utility.currentCarId);

            ResultSet resultSet = getMileage.executeQuery();
            if(resultSet.next()){
                int currentMileage = resultSet.getInt("current_mileage");

                if(lastChange > currentMileage){
                    successLabel.setText("");
                    errorLabel1.setText("Last change mileage cannot be");
                    errorLabel2.setText("more than current mileage");
                    return;
                }
            }
            PreparedStatement checkMaintenance = connection.prepareStatement(
                    "select id from maintenance where car_id = ? and maintenance_name = ?");
            checkMaintenance.setInt(1, Utility.currentCarId);
            checkMaintenance.setString(2, maintenanceName);

            ResultSet maintenanceResult = checkMaintenance.executeQuery();

            if(maintenanceResult.next()){
                successLabel.setText("");
                errorLabel1.setText("Maintenance already");
                errorLabel2.setText("exists for this car");
                return;
            }
            PreparedStatement insertMaintenance = connection.prepareStatement(
                    "insert into maintenance(car_id, maintenance_name, last_changed, next_change) " +
                            "values(?,?,?,?)");

            insertMaintenance.setInt(1, Utility.currentCarId);
            insertMaintenance.setString(2, maintenanceName);
            insertMaintenance.setInt(3, lastChange);
            insertMaintenance.setInt(4, lastChange + interval);
            insertMaintenance.executeUpdate();

            successLabel.setText("Maintenance added successfully");
            errorLabel1.setText("");
            errorLabel2.setText("");

            MaintenanceField.clear();
            LastChangeField.clear();
            IntervalField.clear();
            connection.close();
        } catch (SQLException e) {
            successLabel.setText("");
            errorLabel1.setText("Database error while");
            errorLabel2.setText("saving maintenance");
            e.printStackTrace();
        }
    }
    @FXML
    void onGoBackButton(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Main/MaintenanceScene.fxml");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        if(Utility.currentUserRole.equals("admin"))
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        else nameLabel.setText("User Name: " + Utility.currentUserFirstName);
        ManufacturerLabel.setText("Manufacturer: " + Utility.currentManufacturer);
        ModelLabel.setText("Model: " + Utility.currentModel);
        FuelTypeLabel.setText("Fuel Type: " + Utility.currentFuelType);
        MileageLabel.setText("Mileage: " + Utility.currentMileage);
    }
}

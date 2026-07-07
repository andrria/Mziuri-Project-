package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class mileageSceneController implements Initializable {

    @FXML
    private Label FuelTypeLabel;

    @FXML
    private Label ManufacturerLabel;

    @FXML
    private Label MileageLabel;

    @FXML
    private Label ModelLabel;

    @FXML
    private Label errorLabel;

    @FXML
    private TextField mileageField;

    @FXML
    private Label nameLabel;

    @FXML
    private Label successLabel;

    @FXML
    void onAddButton() throws SQLException {
        String mileage = mileageField.getText().trim();
        if (mileage.isEmpty()) {
            successLabel.setText("");
            errorLabel.setText("Please enter mileage");
            return;
        }
        int newMileage;
        try {
            newMileage = Integer.parseInt(mileage);
        }catch(NumberFormatException e){
            successLabel.setText("");
            errorLabel.setText("Mileage must be a number");
            return;
        }
        if(newMileage < Utility.currentMileage){
            successLabel.setText("");
            errorLabel.setText("Previous Mileage cannot be less than new mileage");
            return;
        }
        Utility.currentMileage = newMileage;
        Connection connection = DriverManager.getConnection(Utility.url,
                Utility.user, Utility.password);
        PreparedStatement preparedStatement = connection.prepareStatement(
                "update cars set current_mileage = ? where id = ?"
        );
        preparedStatement.setInt(1, newMileage);
        preparedStatement.setInt(2, Utility.currentCarId);
        preparedStatement.executeUpdate();
        errorLabel.setText("");
        successLabel.setText("Mileage updated successfully");
        connection.close();
    }
    @FXML
    void onGoBackButton(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Start/LogInScene.fxml");
    }
    @FXML
    void onContinueButton(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Main/userFunctionScene.fxml");
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        if(Utility.currentUserRole.equals("admin"))
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        else nameLabel.setText("User Name: " + Utility.currentUserFirstName);
        ManufacturerLabel.setText("Manufacturer: " + Utility.currentManufacturer);
        ModelLabel.setText("Model: " + Utility.currentModel);
        FuelTypeLabel.setText("Fuel Type: " + Utility.currentFuelType);
        MileageLabel.setText("Previous Mileage: " + Utility.currentMileage);
    }
}

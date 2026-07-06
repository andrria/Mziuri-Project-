package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ProfileSceneController implements Initializable {

    @FXML
    private Label FNameLabel;

    @FXML
    private Label FuelTypeLabel;

    @FXML
    private Label LNameLabel;

    @FXML
    private Label ManufacturerLabel;

    @FXML
    private Label MileageLabel;

    @FXML
    private Label ModelLabel;

    @FXML
    private Button addCarButton;

    @FXML
    private Label emailLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Button adminButton;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(Utility.currentUserRole.equals("admin"))
        {
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
            FNameLabel.setText("First Name: " + Utility.currentUserFirstName + "(ADMIN)");
        }
        else {
            adminButton.setVisible(false);
            adminButton.setManaged(false);
            nameLabel.setText("User Name: " + Utility.currentUserFirstName);
            FNameLabel.setText("First Name: " + Utility.currentUserFirstName);
        }
        LNameLabel.setText("Last Name: " + Utility.currentUserLastName);
        emailLabel.setText("Email: " + Utility.currentUserEmail);

        if(Utility.currentCarId == 0){
            ManufacturerLabel.setText("You haven't added a car yet");
            ModelLabel.setText("");
            FuelTypeLabel.setText("");
            MileageLabel.setText("");
            addCarButton.setVisible(true);
            addCarButton.setManaged(true);
        }else{

            ManufacturerLabel.setText("Manufacturer: " + Utility.currentManufacturer);
            ModelLabel.setText("Model: " + Utility.currentModel);
            FuelTypeLabel.setText("Fuel Type: " + Utility.currentFuelType);
            MileageLabel.setText("Mileage: " + Utility.currentMileage);
            addCarButton.setVisible(false);
            addCarButton.setManaged(false);
        }

    }
    @FXML
    void onAddCarButton(ActionEvent event) throws IOException {
        Utility.changeScene(event, "User/addCarScene.fxml");
    }
    @FXML
    void onBackToMenu(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Main/userFunctionScene.fxml");
    }
    @FXML
    void onAdminButton(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Main/adminScene.fxml");
    }
    @FXML
    void onLogOutButton(ActionEvent event) throws IOException {
        Utility.currentUserId = 0;
        Utility.currentUserFirstName = null;
        Utility.currentUserLastName = null;
        Utility.currentUserEmail = null;
        Utility.currentUserRole = null;
        Utility.currentCarId = 0;
        Utility.currentManufacturer = null;
        Utility.currentModel = null;
        Utility.currentFuelType = null;
        Utility.currentMileage = 0;
        Utility.changeScene(event, "Start/LogInScene.fxml");
    }

}
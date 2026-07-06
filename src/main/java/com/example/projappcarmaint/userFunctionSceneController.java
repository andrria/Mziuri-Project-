package com.example.projappcarmaint;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class userFunctionSceneController implements Initializable {

    @FXML
    private Label infoLabel;

    @FXML
    private Label nameLabel;

    @FXML
    void onAddCar(MouseEvent event) throws IOException {
        if(Utility.currentCarId != 0){
            infoLabel.setText("You have already added a car");
        }
        else{
            Utility.changeScene(event, "User/addCarScene.fxml");
        }
    }
    @FXML
    void onMaintenanceDetails(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Main/MaintenanceScene.fxml");
    }
    @FXML
    void onProfileIcon(MouseEvent event) throws IOException {
        Utility.changeScene(event, "User/ProfileScene.fxml");
    }

    @FXML
    void onViewFuelPrices(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Main/UserFuelPriceScene.fxml");

    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(Utility.currentUserRole.equals("admin"))
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        else nameLabel.setText("User Name: " + Utility.currentUserFirstName);
    }
}

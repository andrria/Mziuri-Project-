package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class addCarSceneController implements Initializable {
    @FXML
    private TextField airFilterField;

    @FXML
    private TextField brakeFluidField;

    @FXML
    private TextField cabinFilterField;

    @FXML
    private TextField engineOilField;

    @FXML
    private ComboBox<String> fuelTypeComboBox;

    @FXML
    private Label infoLabel;

    @FXML
    private Label errorLabel1;

    @FXML
    private Label errorLabel2;

    @FXML
    private TextField manufacturerField;

    @FXML
    private TextField mileageField;

    @FXML
    private TextField modelField;

    @FXML
    private Label nameLabel;

    @FXML
    public void onAddCarButtonClicked() {
        String manufacturer = manufacturerField.getText().trim();
        String model = modelField.getText().trim();
        String fuelType = fuelTypeComboBox.getValue();
        String mileageText = mileageField.getText().trim();
        String oilText = engineOilField.getText().trim();
        String airText = airFilterField.getText().trim();
        String cabinText = cabinFilterField.getText().trim();
        String brakeText = brakeFluidField.getText().trim();

        if(manufacturer.isEmpty() || model.isEmpty() || fuelType == null ||
                mileageText.isEmpty() || oilText.isEmpty() || airText.isEmpty() ||
                cabinText.isEmpty() || brakeText.isEmpty())
        {
            infoLabel.setText("Please fill in all fields");
            return;
        }
        int mileage;
        int oilMileage;
        int airMileage;
        int cabinMileage;
        int brakeMileage;
        try {
            mileage = Integer.parseInt(mileageText);
            oilMileage = Integer.parseInt(oilText);
            airMileage = Integer.parseInt(airText);
            cabinMileage = Integer.parseInt(cabinText);
            brakeMileage = Integer.parseInt(brakeText);
            if(oilMileage > mileage) {
                errorLabel1.setText("Oil change mileage cannot");
                errorLabel2.setText("be more than current mileage");
                return;
            }
            if(airMileage > mileage) {
                errorLabel1.setText("Air filter mileage cannot");
                errorLabel2.setText("be more than current mileage");
                return;
            }
            if(cabinMileage > mileage) {
                errorLabel1.setText("Cabin filter mileage cannot");
                errorLabel2.setText("be more than current mileage");
                return;
            }
            if(brakeMileage > mileage) {
                errorLabel1.setText("Brake fluid mileage cannot");
                errorLabel2.setText("be more than current mileage");
                return;
            }
        }catch(NumberFormatException e) {
            errorLabel1.setText("Mileage must be a number");
            return;
        }
        try {
            Connection connection = DriverManager.getConnection(Utility.url, Utility.user,
                    Utility.password);
            PreparedStatement insertCar = connection.prepareStatement(
                    "insert into cars(user_id, manufacturer, model, fuel_type, current_mileage) " +
                            "values(?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            insertCar.setInt(1, Utility.currentUserId);
            insertCar.setString(2, manufacturer);
            insertCar.setString(3, model);
            insertCar.setString(4, fuelType);
            insertCar.setInt(5, mileage);

            insertCar.executeUpdate();
            ResultSet generatedKeys = insertCar.getGeneratedKeys();
            generatedKeys.next();
            int carId = generatedKeys.getInt(1);
            Utility.currentCarId = carId;
            Utility.currentManufacturer = manufacturer;
            Utility.currentModel = model;
            Utility.currentFuelType = fuelType;
            Utility.currentMileage = mileage;

            PreparedStatement insertMaintenance = connection.prepareStatement(
                    "insert into maintenance(car_id, maintenance_name, last_changed, next_change) " +
                            "values(?,?,?,?)"
            );
            insertMaintenance.setInt(1, carId);
            insertMaintenance.setString(2, "Engine Oil");
            insertMaintenance.setInt(3, oilMileage);
            insertMaintenance.setInt(4, oilMileage + 10000);
            insertMaintenance.executeUpdate();

            insertMaintenance.setInt(1, carId);
            insertMaintenance.setString(2, "Air Filter");
            insertMaintenance.setInt(3, airMileage);
            insertMaintenance.setInt(4, airMileage + 20000);
            insertMaintenance.executeUpdate();

            insertMaintenance.setInt(1, carId);
            insertMaintenance.setString(2, "Cabin Filter");
            insertMaintenance.setInt(3, cabinMileage);
            insertMaintenance.setInt(4, cabinMileage + 15000);
            insertMaintenance.executeUpdate();

            insertMaintenance.setInt(1, carId);
            insertMaintenance.setString(2, "Brake Fluid");
            insertMaintenance.setInt(3, brakeMileage);
            insertMaintenance.setInt(4, brakeMileage + 40000);
            insertMaintenance.executeUpdate();

            infoLabel.setText("Car added successfully");
            errorLabel1.setText("");
            errorLabel2.setText("");
            connection.close();

        } catch (SQLException e) {
            errorLabel2.setText("");
            errorLabel1.setText("Database error while saving your car");
            e.printStackTrace();
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(Utility.currentUserRole.equals("admin"))
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        else nameLabel.setText("User Name: " + Utility.currentUserFirstName);
        fuelTypeComboBox.getItems().addAll("Super", "Premium",
                "Regular", "Diesel");
    }
    @FXML
    void onProfileIcon(MouseEvent event) throws IOException {
        Utility.changeScene(event, "User/ProfileScene.fxml");
    }
    @FXML
    void onBackButtonClicked(ActionEvent event)throws IOException{
        Utility.changeScene(event, "Main/userFunctionScene.fxml");
    }

}

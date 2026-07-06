package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import java.io.IOException;
import java.sql.*;

public class LogInSceneController {

    @FXML
    private TextField EmailField;

    @FXML
    private Label InfoField;
    @FXML
    private Label successLabel;
    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField passwordTextField;

    @FXML
    private CheckBox showPasswordCheckBox;

    @FXML
    public void onLoginButtonClicked(ActionEvent event) {
        String email = EmailField.getText().trim();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            InfoField.setText("Please enter your email and password");
            return;
        }
        try{
            Connection connection = DriverManager.getConnection(Utility.url,
                    Utility.user, Utility.password);

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select id, first_name, last_name, email, role " +
                            "from users where email = ? and password = ?");
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(!resultSet.next()){
                InfoField.setText("Incorrect email or password");
                connection.close();
                return;
            }
            Utility.currentUserId = resultSet.getInt("id");
            Utility.currentUserFirstName = resultSet.getString("first_name");
            Utility.currentUserLastName = resultSet.getString("last_name");
            Utility.currentUserEmail = resultSet.getString("email");
            Utility.currentUserRole = resultSet.getString("role");

            PreparedStatement updateLastLogin = connection.prepareStatement(
                    "update users set last_login = now() where id = ?");
            updateLastLogin.setInt(1, Utility.currentUserId);
            updateLastLogin.executeUpdate();
            PreparedStatement insertHistory = connection.prepareStatement(
                    "insert into login_history(user_id, login_time) values(?, now())");

            insertHistory.setInt(1, Utility.currentUserId);
            insertHistory.executeUpdate();

            PreparedStatement carStatement = connection.prepareStatement(
                    "select id, manufacturer, model, fuel_type, current_mileage " +
                            "from cars where user_id = ?");
            carStatement.setInt(1, Utility.currentUserId);
            ResultSet carResultSet = carStatement.executeQuery();

            if(carResultSet.next()){
                Utility.currentCarId = carResultSet.getInt("id");
                Utility.currentManufacturer = carResultSet.getString("manufacturer");
                Utility.currentModel = carResultSet.getString("model");
                Utility.currentFuelType = carResultSet.getString("fuel_type");
                Utility.currentMileage = carResultSet.getInt("current_mileage");
                Utility.changeScene(event, "Main/mileageScene.fxml");
            }else{
                Utility.currentCarId = 0;
                Utility.currentManufacturer = null;
                Utility.currentModel = null;
                Utility.currentFuelType = null;
                Utility.currentMileage = 0;
                Utility.changeScene(event, "Main/userFunctionScene.fxml");
            }
            connection.close();
        } catch (SQLException e){
            InfoField.setText("Unable to connect to the database");
        }catch (IOException e){
            InfoField.setText("Unable to load the next page");
        }
    }
    public void setInfoText(String message) {
        successLabel.setText(message);
    }
    @FXML
    public void initialize() {
        passwordTextField.setManaged(false);
        passwordTextField.setVisible(false);
        passwordTextField.textProperty().bindBidirectional(passwordField.textProperty());
    }
    @FXML
    void OnContGuestClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Main/guestFunctionScene.fxml");
    }
    @FXML
    void OnSignUpClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Start/SignUpScene.fxml");
    }
    @FXML
    public void onShowPassword() {
        if (showPasswordCheckBox.isSelected()) {
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            passwordTextField.setVisible(true);
            passwordTextField.setManaged(true);

        }else{
            passwordTextField.setVisible(false);
            passwordTextField.setManaged(false);
            passwordField.setVisible(true);
            passwordField.setManaged(true);

        }
    }

}

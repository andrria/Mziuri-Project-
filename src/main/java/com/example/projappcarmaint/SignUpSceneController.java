package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class SignUpSceneController {
    @FXML
    private Label infoField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField passwordField1;
    @FXML
    private TextField emailField;
    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField passwordTextField;
    @FXML
    private TextField passwordTextField1;
    @FXML
    private CheckBox showPasswordCheckBox;
    @FXML
    private CheckBox showConfirmPasswordCheckBox;

    @FXML
    public void onSignUpButtonClicked(ActionEvent event) {
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = passwordField1.getText();
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {
            infoField.setText("Please complete all fields");
            return;
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            infoField.setText("Please enter a valid email address");
            return;
        }
        if (!password.equals(confirmPassword)){
            infoField.setText("Passwords do not match");
            return;
        }
        if (password.length() < 8){
            infoField.setText("Password must contain at least 8 characters");
            return;
        }
        if (!password.matches(".*[a-zA-Z].*") || !password.matches(".*[0-9].*")) {
            infoField.setText("Password must contain both a letter and a number");
            return;
        }
        try {
            Connection connection = DriverManager.getConnection(Utility.url,
                    Utility.user, Utility.password);
            PreparedStatement checkEmail = connection.
                    prepareStatement("select id from users where email = ?");
            checkEmail.setString(1, email);
            ResultSet resultSet = checkEmail.executeQuery();
            if (resultSet.next()){
                infoField.setText("This email is already registered");
                return;
            }

            PreparedStatement preparedStatement = connection.prepareStatement(
                            "insert into users(first_name,last_name,email,password)" +
                                    " values(?,?,?,?)");
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, password);

            preparedStatement.executeUpdate();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("Start/LoginScene.fxml"));
            Parent root = loader.load();
            LogInSceneController loginController = loader.getController();
            loginController.setInfoText("Account created successfully! please Log in:");
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
            connection.close();
        } catch (SQLException e){
            infoField.setText("Database error while creating your account");

        } catch (IOException e){
            infoField.setText("Unable to open the login page");

        }
    }
    @FXML
    void onContGuestClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Main/guestFunctionScene.fxml");
    }

    @FXML
    void onLoginButtonClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Start/LogInScene.fxml");
    }
    @FXML
    public void initialize() {
        passwordTextField.setVisible(false);
        passwordTextField1.setVisible(false);
        passwordTextField.textProperty().bindBidirectional(passwordField.textProperty());
        passwordTextField1.textProperty().bindBidirectional(passwordField1.textProperty());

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
    @FXML
    public void onShowConfirmPassword() {
        if (showConfirmPasswordCheckBox.isSelected()) {
            passwordField1.setVisible(false);
            passwordField1.setManaged(false);
            passwordTextField1.setVisible(true);
            passwordTextField1.setManaged(true);

        }else{
            passwordTextField1.setVisible(false);
            passwordTextField1.setManaged(false);
            passwordField1.setVisible(true);
            passwordField1.setManaged(true);

        }
    }
}
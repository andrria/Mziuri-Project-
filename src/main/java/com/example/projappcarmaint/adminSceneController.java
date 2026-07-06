package com.example.projappcarmaint;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class adminSceneController implements Initializable {

    @FXML
    private TableView<UserData> userTable;

    @FXML
    private TableColumn<UserData,Integer> idColumn;

    @FXML
    private TableColumn<UserData,String> firstNameColumn;

    @FXML
    private TableColumn<UserData,String> lastNameColumn;

    @FXML
    private TableColumn<UserData,String> emailColumn;

    @FXML
    private TableColumn<UserData,String> lastLoginColumn;

    @FXML
    private Label infoLabel;

    @FXML
    private Label errorLabel;

    @FXML
    private Label nameLabel;

    private ObservableList<UserData> users = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        lastLoginColumn.setCellValueFactory(new PropertyValueFactory<>("lastLogin"));
        loadUsers();
    }
    private void loadUsers(){
        users.clear();
        try{
            Connection connection = DriverManager.getConnection(Utility.url, Utility.user,
                    Utility.password);
            PreparedStatement statement = connection.prepareStatement(
                    "select id, first_name, last_name, email, last_login from users");

            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                users.add(new UserData(resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("email"),
                        resultSet.getString("last_login")
                ));
            }
            userTable.setItems(users);
            connection.close();

        }catch(SQLException e){
            errorLabel.setText("error while loading database");
            e.printStackTrace();
        }
    }
    @FXML
    void onRefreshButton(ActionEvent event){
        loadUsers();
        errorLabel.setText("");
        infoLabel.setText("Table refreshed");
    }
    @FXML
    void onDeleteButton(ActionEvent event){
        UserData selected = userTable.getSelectionModel().getSelectedItem();
        if(selected == null){
            infoLabel.setText("");
            errorLabel.setText("Select a user first");
            return;
        }
        if(selected.getId() == Utility.currentUserId){
            infoLabel.setText("");
            errorLabel.setText("You cannot delete yourself");
            return;
        }
        try{
            Connection connection = DriverManager.getConnection(Utility.url, Utility.user,
                    Utility.password);
            PreparedStatement statement = connection.prepareStatement(
                    "delete from users where id=?"
            );
            statement.setInt(1, selected.getId());
            statement.executeUpdate();

            errorLabel.setText("");
            infoLabel.setText("User deleted");
            connection.close();
        }catch(SQLException e){
            infoLabel.setText("");
            errorLabel.setText("error while loading database");
            e.printStackTrace();
        }
    }
    @FXML
    void onBackButton(ActionEvent event) throws IOException {
        Utility.changeScene(event, "User/ProfileScene.fxml");
    }
    @FXML
    void onProfileClicked(ActionEvent event) throws IOException {
        Utility.changeScene(event, "User/ProfileScene.fxml");
    }

}
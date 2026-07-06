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
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class MaintenanceSceneController implements Initializable {

    @FXML
    private TableView<Maintenance> maintenanceTableView;

    @FXML
    private TableColumn<Maintenance, String> maintenanceColumn;

    @FXML
    private TableColumn<Maintenance, Integer> lastChangedColumn;

    @FXML
    private TableColumn<Maintenance, Integer> nextChangeColumn;

    @FXML
    private TableColumn<Maintenance, String> remainingColumn;

    @FXML
    private Label nameLabel;

    @FXML
    private Label infoLabel;

    public void loadTable() {
        ObservableList<Maintenance> maintenanceList = FXCollections.observableArrayList();
        try {
            Connection connection = DriverManager.getConnection(Utility.url, Utility.user,
                    Utility.password);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select maintenance_name, last_changed, next_change " +
                            "from maintenance where car_id = ?"
            );
            preparedStatement.setInt(1, Utility.currentCarId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                String maintenanceName = resultSet.getString("maintenance_name");
                int lastChanged = resultSet.getInt("last_changed");
                int nextChange = resultSet.getInt("next_change");
                int difference = nextChange - Utility.currentMileage;

                String remaining;
                if(difference < 0){
                    remaining = "Overdue";
                } else if (difference < 100) {
                    remaining = "Due";
                }else {
                    remaining = difference  + " km";
                }
                Maintenance maintenance = new Maintenance(maintenanceName, lastChanged,
                        nextChange, remaining);
                maintenanceList.add(maintenance);
            }
            maintenanceTableView.setItems(maintenanceList);
            connection.close();
        }catch(SQLException e) {
            infoLabel.setText("Unable to load maintenance");
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(Utility.currentUserRole.equals("admin"))
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        else nameLabel.setText("User Name: " + Utility.currentUserFirstName);
        maintenanceColumn.setCellValueFactory(new PropertyValueFactory<>("maintenanceName"));
        lastChangedColumn.setCellValueFactory(new PropertyValueFactory<>("lastChanged"));
        nextChangeColumn.setCellValueFactory(new PropertyValueFactory<>("nextChange"));
        remainingColumn.setCellValueFactory(new PropertyValueFactory<>("remaining"));
        loadTable();
    }
    @FXML
    void onBack(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Main/userFunctionScene.fxml");
    }
    @FXML
    void onProfileClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "User/ProfileScene.fxml");
    }
    @FXML
    void onAddMaintenance(ActionEvent event) throws IOException {
        Utility.changeScene(event, "User/addMaintenanceScene.fxml");
    }
}
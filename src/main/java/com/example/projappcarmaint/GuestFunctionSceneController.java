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
import java.util.ResourceBundle;

public class GuestFunctionSceneController implements Initializable {
    @FXML
    private Label infoLabel;
    @FXML
    private TableView<FuelCompany> companyTableView;

    @FXML
    private TableColumn<FuelCompany, String> companyColumn;

    @FXML
    private TableColumn<FuelCompany, Double> superColumn;

    @FXML
    private TableColumn<FuelCompany, Double> premiumColumn;

    @FXML
    private TableColumn<FuelCompany, Double> regularColumn;

    @FXML
    private TableColumn<FuelCompany, Double> dieselColumn;

    public void loadTable() {
        try {
            String url = "https://sgp.ge/sgp-backend/api/integration/info/current-prices";
            String url1 = "https://api.wissol.ge/fuelpricehistory/?days=30";
            String spgJson = Utility.getJson(url);
            String wissolJson = Utility.getJson(url1);
            ObservableList<FuelCompany> companies = FXCollections.observableArrayList();
            companies.add(Utility.loadSGPPrices(spgJson));
            companies.add(Utility.loadWissolPrices(wissolJson));
            companies.add(Utility.loadRompetrolPrices());
            companies.add(Utility.loadGulfPrices());
            companyTableView.setItems(companies);

        } catch (IOException | InterruptedException e) {
            infoLabel.setText("Connection error");
            e.printStackTrace();
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        companyColumn.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        superColumn.setCellValueFactory(new PropertyValueFactory<>("superPrice"));
        premiumColumn.setCellValueFactory(new PropertyValueFactory<>("premium"));
        regularColumn.setCellValueFactory(new PropertyValueFactory<>("regular"));
        dieselColumn.setCellValueFactory(new PropertyValueFactory<>("diesel"));
        loadTable();
    }
    @FXML
    void OnSignUpButtonClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Start/SignUpScene.fxml");
    }
    @FXML
    void onLoginButtonClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Start/LogInScene.fxml");
    }
    @FXML
    void onProfileClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "Start/SignUpScene.fxml");
    }

}
package com.example.projappcarmaint;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class userFuelPriceSceneController implements Initializable {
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

    @FXML
    private TextField fuelTypeField;
    @FXML
    private Label PriceLabel;
    @FXML
    private Label infoLabel;
    @FXML
    private Label infoLabelF;

    @FXML
    private TextField litersField;

    @FXML
    private Label nameLabel;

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
    @FXML
    void onCalculateFuelPrice() {
        FuelCompany company = companyTableView.getSelectionModel().getSelectedItem();
        double pricePerLiter;
        double liters;
        if(company == null){
            infoLabelF.setText("Select a fuel company");
            return;
        }
        String fuelType;
        if(Utility.currentFuelType != null) {
            fuelType = Utility.currentFuelType;
        } else{
            fuelType = fuelTypeField.getText().trim();
        }
        if(fuelType.isEmpty()) {
            infoLabelF.setText("Enter fuel type or add a car");
            return;
        }
        try {
            liters = Double.parseDouble(litersField.getText().trim());
        } catch(NumberFormatException e){
            infoLabelF.setText("Enter valid number of liters");
            return;
        }
        switch (fuelType.toLowerCase()){
            case "super":
                pricePerLiter = company.getSuperPrice();
                break;

            case "premium":
                pricePerLiter = company.getPremium();
                break;

            case "regular":
                pricePerLiter = company.getRegular();
                break;

            case "diesel":
                pricePerLiter = company.getDiesel();
                break;
            default:
                infoLabelF.setText("Unknown fuel type");
                return;
        }
        double totalPrice = liters * pricePerLiter;
        PriceLabel.setText(String.format("Price: %.2f GEL", totalPrice));
        infoLabelF.setText("");

    }
    @FXML
    void onBack(ActionEvent event) throws IOException {
        Utility.changeScene(event, "Main/userFunctionScene.fxml");
    }

    @FXML
    void onProfileClicked(MouseEvent event) throws IOException {
        Utility.changeScene(event, "User/ProfileScene.fxml");
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(Utility.currentUserRole.equals("admin"))
            nameLabel.setText("Name: " + Utility.currentUserFirstName + "(ADMIN)");
        else nameLabel.setText("User Name: " + Utility.currentUserFirstName);
        companyColumn.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        superColumn.setCellValueFactory(new PropertyValueFactory<>("superPrice"));
        premiumColumn.setCellValueFactory(new PropertyValueFactory<>("premium"));
        regularColumn.setCellValueFactory(new PropertyValueFactory<>("regular"));
        dieselColumn.setCellValueFactory(new PropertyValueFactory<>("diesel"));
        loadTable();
    }
}

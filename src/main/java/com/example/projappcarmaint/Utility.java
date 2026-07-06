package com.example.projappcarmaint;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
public class Utility {
    final static String url = "jdbc:mysql://localhost:3306/CarAppDB1";
    static String user = "";
    static String password = "";
    public static int currentUserId;
    public static String currentUserFirstName;
    public static String currentUserLastName;
    public static String currentUserEmail;
    public static String currentUserRole;

    public static int currentCarId;
    public static String currentManufacturer;
    public static String currentModel;
    public static String currentFuelType;
    public static int currentMileage;
    static void changeScene(Event event, String fxmlName) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Utility.class.getResource(fxmlName));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }
    public static String getJson(String url) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
    public static FuelCompany loadSGPPrices(String json) {
        Double superPrice = 0.0;
        Double premium = 0.0;
        Double regular = 0.0;
        Double diesel = 0.0;
        JSONObject root = new JSONObject(json);
        JSONObject currentPrices = root.getJSONObject("GetCurrentPrices");
        JSONArray results = currentPrices.getJSONArray("Results");

        for (int i = 0; i < results.length(); i++){
            JSONObject fuel = results.getJSONObject(i);

            String code = fuel.getString("FuelCode");
            double price = fuel.getDouble("FuelUnitPrice");
            switch (code) {
                case "SUPER":
                    superPrice = price;
                    break;
                case "PREMIUM":
                    premium = price;
                    break;
                case "EURREG":
                    regular = price;
                    break;
                case "DIESEL":
                    diesel = price;
                    break;
            }
        }
        return new FuelCompany("SGP", superPrice, premium, regular, diesel);
    }
    public static FuelCompany loadRompetrolPrices() throws IOException{
        Double superPrice = null;
        Double premium = null;
        Double regular = null;
        Double diesel = null;
        Document document = Jsoup.connect("https://www.rompetrol.ge/").get();

        Element table = document.selectFirst("table.table-orange");
        Elements rows = table.select("tbody tr");
        for (Element row : rows){

            Elements columns = row.select("td");

            String fuelName = columns.get(0).text().toLowerCase();
            double price = Double.parseDouble(columns.get(1).text());

            if (fuelName.contains("სუპერი")) {
                superPrice = price;

            } else if (fuelName.contains("პრემიუმ")) {
                premium = price;

            } else if (fuelName.contains("რეგულარი")) {
                regular = price;

            } else if (fuelName.equals("ევრო დიზელი")) {
                diesel = price;
            }
        }
        return new FuelCompany("Rompetrol", superPrice, premium, regular, diesel);
    }
    public static FuelCompany loadWissolPrices(String json) {
        Double superPrice = null;
        Double premium = null;
        Double regular = null;
        Double diesel = null;
        JSONObject root = new JSONObject(json);
        JSONArray data = root.getJSONArray("data");

        for (int i = 0; i < data.length(); i++){
            JSONObject fuel = data.getJSONObject(i);

            String fuelName = fuel.getString("name").toLowerCase();
            JSONArray series = fuel.getJSONArray("series");
            JSONObject latest = series.getJSONObject(series.length() - 1);
            double price = latest.getDouble("value");

            if (fuelName.contains("სუპერი")) {
                superPrice = price;

            } else if (fuelName.contains("პრემიუმ")) {
                premium = price;

            } else if (fuelName.contains("რეგულარი")) {
                regular = price;

            } else if (fuelName.equals("ევრო დიზელი")) {
                diesel = price;
            }
        }
        return new FuelCompany("Wissol", superPrice, premium, regular, diesel);
    }
    public static FuelCompany loadGulfPrices() throws IOException{
        Double superPrice = null;
        Double premium = null;
        Double regular = null;
        Double diesel = null;

        Document document = Jsoup.connect("https://gulf.ge/").get();
        Elements entries = document.select(".price_entry");
        for (Element entry : entries){
            String fuelName = entry.selectFirst(".product_name").text().toLowerCase();
            double price = Double.parseDouble(entry.selectFirst(".product_price").text());

            if (fuelName.contains("სუპერი")) {
                superPrice = price;
            } else if (fuelName.contains("პრემიუმ")) {
                premium = price;
            } else if (fuelName.contains("რეგულარი")) {
                regular = price;
            } else if (fuelName.contains("დიზელი")) {
                diesel = price;
            }
        }
        return new FuelCompany("Gulf", superPrice, premium, regular, diesel);
    }
}

package com.example.projappcarmaint;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class StartApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(StartApplication.class.getResource("Start/StartScene0.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("CarApp");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}


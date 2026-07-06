package com.example.projappcarmaint;

import javafx.event.ActionEvent;

public class StartSceneController {

    public void onLogIn(ActionEvent event) throws Exception {
        Utility.changeScene(event, "Start/LogInScene.fxml");
    }
    public void onSignUp(ActionEvent event) throws Exception {
        Utility.changeScene(event, "Start/SignUpScene.fxml");
    }
    public void onContGuest(ActionEvent event) throws Exception {
        Utility.changeScene(event, "Main/guestFunctionScene.fxml");
    }

}

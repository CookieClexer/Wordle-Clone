package com.itproject.itproject;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class IT_controller
{
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick()
    {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
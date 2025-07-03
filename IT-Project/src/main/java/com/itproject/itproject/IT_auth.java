package com.itproject.itproject;

import javafx.geometry.Rectangle2D;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.css.Rect;

import java.util.*;

public class IT_auth
{
    private String username;
    private String password;

    IT_constants constants = new IT_constants();

    public void setUsername(String usn) { username = usn; };

    public String getUsername()
    {
        return username;
    }

    private String getPassword()
    {
        return password;
    }

    private int[] checkInput(String Username, String Password) { int[] array = {1, 2}; return array; }  // function to check if the login data is correct

    public void  auth(Stage stage) // function that takes the user login info
    {

        BorderPane login_pane = new BorderPane();
        Scene login_scene = new Scene(login_pane);

        login_scene.getRoot().requestFocus();
        stage.setScene(login_scene);
        stage.show();

        constants.setSize(stage, login_scene);

        Label login_label = new Label();
        TextField username = new TextField();
        PasswordField password = new PasswordField();

        VBox V1 = new VBox(login_label, username, password);

        V1.setAlignment(Pos.CENTER);
        V1.setPadding(new Insets(15));
        V1.setSpacing(10);
        V1.setSpacing(10);

        login_pane.setCenter(V1);


    }
}
package com.itproject.itproject;

import javafx.geometry.Rectangle2D;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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

    public void  auth(Stage st, Scene sc) // function that takes the user login info
    {
            Label usnLabel = new Label("Username:");
            TextField usnInput = new TextField();
            Label pwdLabel = new Label("Password");
            TextField pwdInput = new TextField();

            HBox usnPane = new HBox(usnLabel, usnInput);
            HBox pwdPane = new HBox(pwdLabel, pwdInput);
            VBox loginPanes = new VBox(usnPane, pwdPane);

            usnPane.setAlignment(Pos.CENTER);
            usnPane.setPadding(new Insets(15));
            usnPane.setSpacing(10);


            System.out.printf("1\n");
            st.setScene(sc);
            st.show();
    }
}

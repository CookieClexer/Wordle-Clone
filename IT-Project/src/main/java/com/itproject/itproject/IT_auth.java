package com.itproject.itproject;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;


public class IT_auth
{
    private String username;
    private int uid;
    private boolean authStatus = false;

    IT_constants constants = new IT_constants();
    IT_database db = new IT_database();


    public String getUsername()
    {
        return username;
    }

    public void setAuthStatus(boolean logged) { authStatus = logged; }
    public boolean getAuthStatus() { return authStatus; }

    public int getUiD() { return uid; };
    private void setUid()
    {
        uid = db.searchUid(username);
    }





    private void dataVerify(String password)
    {
        authStatus = db.checkData(username, password);
    }


    public void auth(Stage stage) // function that takes the user login info
    {

        BorderPane login_pane = new BorderPane();
        Scene login_scene = new Scene(login_pane);

        login_scene.getRoot().requestFocus();
        stage.setScene(login_scene);
        stage.show();

        login_scene.getStylesheets().add(Objects.requireNonNull(IT_main.MainScene.class.getResource("style.css")).toExternalForm());

        constants.setSize(stage);
        Label usr_label = new Label("Username: ");
        Label psw_label = new Label("Password: ");
        Label login_label = new Label();
        Label status_label = new Label();
        TextField usnField = new TextField();
        PasswordField pwdField = new PasswordField();
        Button confirm_button = new Button("Confirm");
        Button register_button = new Button("+ New Account");

        HBox H1 = new HBox(login_label);
        HBox H2 = new HBox(usr_label, usnField);
        HBox H3 = new HBox(psw_label, pwdField);
        HBox H4 = new HBox(register_button);
        HBox H5 = new HBox(confirm_button);
        HBox H6 = new HBox(status_label);

        VBox V1 = new VBox(H1, H2, H3, H4, H5, H6);

        H1.setAlignment(Pos.CENTER);
        H1.setPadding(new Insets(15));
        H1.setSpacing(10);

        H2.setAlignment(Pos.CENTER);
        H2.setPadding(new Insets(15));
        H2.setSpacing(10);

        H3.setAlignment(Pos.CENTER);
        H3.setPadding(new Insets(15));
        H3.setSpacing(10);

        H4.setAlignment(Pos.CENTER);
        H4.setPadding(new Insets(15));
        H4.setSpacing(10);

        H5.setAlignment(Pos.CENTER);
        H5.setPadding(new Insets(15));
        H5.setSpacing(10);

        H6.setAlignment(Pos.CENTER);
        H6.setPadding(new Insets(15));
        H6.setSpacing(10);

        V1.setAlignment(Pos.CENTER);
        V1.setPadding(new Insets(15));
        V1.setSpacing(10);

        login_pane.setCenter(V1);

        register_button.setOnAction(event ->{
            username = usnField.getText();
            String pwdInput = pwdField.getText();

            if (username.isBlank() && !pwdInput.isBlank() && !username.isEmpty() && !pwdInput.isEmpty())
            {
                if (db.registration(username, pwdInput))
                    status_label.setText("Registration Successful! You can login now!");
                else
                    status_label.setText("Registration failed! Try again later...");
            }
        });

        confirm_button.setOnAction(e ->{
            try
            {
                username = usnField.getText();
                String pwdInput = pwdField.getText();




                if (username.isBlank() && !pwdInput.isBlank() && !username.isEmpty() && !pwdInput.isEmpty()) {
                    dataVerify(pwdInput);

                    if (authStatus) {
                        status_label.setText("");
                        setUid();
                        IT_main.MainScene.show(stage);
                    } else {
                        status_label.setText("Invalid Login Data!");
                    }
                }
            } catch (IOException | InterruptedException ex)
            {
                throw new RuntimeException(ex);
            }
        });

    }
}
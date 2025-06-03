package com.itproject.itproject;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class IT_main extends Application
{
    @Override
    public void start(Stage stage) throws IOException
    {
        BorderPane pane = new BorderPane();
        Scene scene = new Scene(pane);

        stage.setScene(scene);
        stage.show();

        Button[] keys = new Button[26];
        char[] keysChar = { 'Q', 'W', 'E', 'R', 'T', 'Z', 'U', 'I', 'O', //todo fix german spelling
                            'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K',
                            'L', 'Y', 'X', 'C', 'V', 'B', 'N', 'M'};

        for(int i = 0; i < keysChar.length; i++){
            keys[i] = new Button(String.valueOf(keysChar[i]));
        }

        HBox row1 = new HBox(keys[0], keys[1], keys[2], keys[3], keys[4], keys[5], keys[6], keys[7], keys[8]);
        row1.setAlignment(Pos.CENTER);
        row1.setPadding(new Insets(15));
        row1.setSpacing(10);

        HBox row2 = new HBox(keys[9], keys[10], keys[11], keys[12], keys[13], keys[14], keys[15], keys[16], keys[17]);
        row2.setAlignment(Pos.CENTER);
        row2.setPadding(new Insets(15));
        row2.setSpacing(10);

        HBox row3 = new HBox(keys[18], keys[19], keys[20], keys[21], keys[22], keys[23], keys[24], keys[25]);
        row3.setAlignment(Pos.CENTER);
        row3.setPadding(new Insets(15));
        row3.setSpacing(10);

        VBox V1 = new VBox(row1, row2, row3);
        V1.setAlignment(Pos.CENTER);
        V1.setPadding(new Insets(15));
        V1.setSpacing(10);

        pane.setCenter(V1);

        for (int i = 0; i < keys.length; i++) {
            int finalI = i;
            keys[i].setOnAction(e ->
                    System.out.println(keysChar[finalI]));
        }

        scene.setOnKeyPressed(new EventHandler<KeyEvent>()
        {
            @Override
            public void handle(KeyEvent keyEvent)
            {
                System.out.println(keyEvent.getCode());
            }
        });
    }

    public static void main(String[] args)
    {
        launch();
    }
}
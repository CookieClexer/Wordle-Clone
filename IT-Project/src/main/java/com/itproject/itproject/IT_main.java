package com.itproject.itproject;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class IT_main extends Application
{
    static IT_auth auth = new IT_auth();
    static IT_constants constants = new IT_constants();
    static IT_api api = new IT_api();
    static IT_database db = new IT_database();

    private static int keyboardInput;
    private static String wordInput;


    @Override

    public void start(Stage primaryStage) {
        db.opendb();
        auth.auth(primaryStage);
    }

    public class MainScene {
        public static void show(Stage stage) throws IOException, InterruptedException
        {
            System.out.printf("[Account-Data] UID: %d | Username: %s\n\n", auth.getUiD(), auth.getUsername());

            String wordToGuess = api.getWord();
            System.out.printf("Generated Word: %s\n", wordToGuess);

            BorderPane pane = new BorderPane();
            Scene scene = new Scene(pane);

            auth.auth(stage);

            scene.getRoot().requestFocus();
            scene.getStylesheets().add(Objects.requireNonNull(MainScene.class.getResource("style.css")).toExternalForm());
            stage.setScene(scene);
            stage.show();

            constants.setSize(stage, scene);

            //Stat UI-Components

            //Labels to show all the stats:

            Label stat1name = new Label("Number of wins: ");
            Label stat1stat = new Label();
            Label stat2name = new Label("Average Guesses: ");
            Label stat2stat = new Label();

            HBox stat1 = new HBox(stat1name, stat1stat);
            HBox stat2 = new HBox(stat2name, stat2stat);

            stat1.setAlignment(Pos.CENTER);
            stat1.setPadding(new Insets(15));
            stat1.setSpacing(10);

            stat2.setAlignment(Pos.CENTER);
            stat2.setPadding(new Insets(15));
            stat2.setSpacing(10);

            //Label to show Username

            Label statUsnLabel = new Label("User: ");
            Label statUsn =  new Label();

            HBox usn = new HBox(statUsnLabel, statUsn);

            usn.setAlignment(Pos.CENTER);
            usn.setPadding(new Insets(15));
            usn.setSpacing(10);

            //Button to return to main scene

            Button back = new Button("Back");

            back.setFocusTraversable(false);

            HBox backButton = new HBox(back);
            backButton.setAlignment(Pos.TOP_RIGHT);
            backButton.setSpacing(10);
            backButton.setPadding(new Insets(10));

            //VBox for Stat-Scene

            VBox V_Statistics = new VBox(backButton,usn, stat1, stat2);
            V_Statistics.setAlignment(Pos.CENTER);
            V_Statistics.setPadding(new Insets(15));
            V_Statistics.setSpacing(10);

            //Game UI-Components

            //Input Label

            Label inputLabel = new Label();
            inputLabel.setAlignment(Pos.CENTER);
            inputLabel.setPadding(new Insets(40));

            //Labels to show all guesses in

            Label[] guess = new Label[30];

            HBox[] guess_rows = new HBox[6];

            for(int i = 0; i < 6; i++) {
                guess_rows[i] = new HBox();
                guess_rows[i].setSpacing(10);
                guess_rows[i].setAlignment(Pos.CENTER);
                guess_rows[i].setPadding(new Insets(15));
                for(int k = 0; k < 5; k++) {
                    int index = i * 5 + k;
                    guess[index] = new Label();
                    guess[index].getStyleClass().add("guess_label");
                    guess[index].setAlignment(Pos.CENTER);
                    guess_rows[i].getChildren().add(guess[index]);
                }
            }

            //Keyboard

            Button[] keys = new Button[26];
            char[] keysChar = { 'Q', 'W', 'E', 'R', 'T', 'Z', 'U', 'I', 'O',
                    'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K',
                    'L', 'Y', 'X', 'C', 'V', 'B', 'N', 'M'};

            Button backspace = new Button("⌫");
            Button enter = new Button("↵");

            enter.setFocusTraversable(false);
            backspace.setFocusTraversable(false);

            Map<String, Integer> keyMap = new HashMap<>();
            for (int i = 0; i < 26; i++) {
                keyMap.put(String.valueOf(keysChar[i]), i);
            }

            for (int i = 0; i < keysChar.length; i++) {
                keys[i] = new Button(String.valueOf(keysChar[i]));
                keys[i].setFocusTraversable(false);
            }

            int index = 0, row1Length = 9, row2Length = 8, row3Length = 9;

            HBox row1 = new HBox();
            for (int i = 0; i < row1Length; i++) {
                row1.getChildren().add(keys[index]);
                index++;
            }
            row1.getChildren().add(backspace);
            row1.setAlignment(Pos.CENTER);
            row1.setPadding(new Insets(15));
            row1.setSpacing(10);

            HBox row2 = new HBox();
            for (int i = 0; i < row2Length; i++) {
                row2.getChildren().add(keys[index]);
                index++;
            }
            row2.getChildren().add(enter);
            row2.setAlignment(Pos.CENTER);
            row2.setPadding(new Insets(15));
            row2.setSpacing(10);

            HBox row3 = new HBox();
            for (int i = 0; i < row3Length; i++) {
                row3.getChildren().add(keys[index]);
                index++;
            }
            row3.setAlignment(Pos.CENTER);
            row3.setPadding(new Insets(15));
            row3.setSpacing(10);

            //Stat Button

            Button stats = new Button("View Statistics");
            stats.setFocusTraversable(false);
            HBox StatButton = new HBox(stats);

            StatButton.setAlignment(Pos.TOP_RIGHT);
            StatButton.setSpacing(10);
            StatButton.setPadding(new Insets(10));

            //Vbox for main Game-Scene

            VBox V_Game = new VBox(StatButton, guess_rows[0], guess_rows[1], guess_rows[2], guess_rows[3], guess_rows[4], guess_rows[5], inputLabel, row1, row2, row3);
            V_Game.setAlignment(Pos.CENTER);
            V_Game.setPadding(new Insets(15));
            V_Game.setSpacing(10);

            pane.setCenter(V_Game);

            //End of UI-Declaration

            back.setOnAction(event -> {
                pane.getChildren().clear();
                pane.setCenter(V_Game);
            });

            stats.setOnAction(event -> {
                pane.getChildren().clear();
                pane.setCenter(V_Statistics);
                statUsn.setText(auth.getUsername());
                stat1stat.setText(db.getStats(auth.getUiD(), 1));
                stat2stat.setText(db.getStats(auth.getUiD(), 2));
            });

            backspace.setOnAction(actionEvent ->
            {
                if (!inputLabel.getText().trim().isEmpty())
                {
                    String input = inputLabel.getText();
                    inputLabel.setText((input.substring(0, input.length()-1)).strip());
                }
            });

            AtomicInteger guesses = new AtomicInteger();
            enter.setOnAction(actionEvent ->
            {
                System.out.println("Enter Triggered");
                if (inputLabel.getText().length() == 5)
                {
                    boolean actualWord;
                    try
                    {
                        actualWord = api.checkWord(wordInput);
                    } catch (IOException | InterruptedException e)
                    {
                        throw new RuntimeException(e);
                    }

                    if (!wordInput.equals(wordToGuess)) // wenn nicht richtiges wort schau ob echtes wort
                    {
                        System.out.printf("WORD not GUESSED!\n");
                        inputLabel.setText("");
                        boolean[] used = new boolean[5];

                        if (actualWord)
                        {
                            for(int i = 0; i < 5; i++)
                            {
                                int guess_index = 5 * guesses.get() + i;
                                guess[guess_index].setText(String.valueOf(wordInput.charAt(i)));
                                if(wordInput.charAt(i) == wordToGuess.charAt(i))
                                {
                                    guess[guess_index].getStyleClass().add("correct_guess");
                                    System.out.println(guess[guess_index].getStyleClass());
                                    used[i] = true;
                                    System.out.println(guess[guess_index].getStyleClass());
                                    System.out.println(guess[guess_index].getStyleClass().contains("correct_guess"));
                                }
                                else if(!guess[guess_index].getStyleClass().contains("correct_guess"))
                                {
                                    for(int k = 0; k < 5; k++) {
                                        if(wordInput.charAt(i) == wordToGuess.charAt(k) && !used[k]) {
                                            guess[guess_index].getStyleClass().add("partial_correct_guess");
                                        }
                                    }
                                }
                                guess[guess_index].getStyleClass().add("wrong_guess");
                            }
                            guesses.getAndIncrement();
                        }
                        else
                        {
                            System.out.print("Word not found\n");
                        }
                    }
                    else
                    {
                        System.out.print("WORD GUESSED!\n");
                        db.getStats(auth.getUiD(), 1);
                        db.setStats(auth.getUiD(), 1, 1);
                        db.getStats(auth.getUiD(), 1);
                        for (int i = 0; i < wordInput.length(); i++)
                        {
                            int guess_index = 5 * guesses.get() + i;
                            guess[guess_index].setText(String.valueOf(wordInput.charAt(i)));
                            guess[guess_index].getStyleClass().add("correct_guess");
                        }
                    }
                }
            });

            for (int i = 0; i < keys.length; i++)
            {
                int finalI = i;

                keys[i].setOnAction(e ->
                {
                    if (inputLabel.getText().isEmpty())
                    {
                        inputLabel.setText(String.valueOf(keysChar[finalI]));
                    } else if(inputLabel.getText().length() < 5)
                    {
                        String inPrev = inputLabel.getText();
                        inputLabel.setText(inPrev + String.valueOf(keysChar[finalI]));
                    }
                });

                scene.setOnKeyPressed(new EventHandler<KeyEvent>()
                {
                    @Override
                    public void handle(KeyEvent keyEvent)
                    {
                        try
                        {
                            keyboardInput = keyMap.get(keyEvent.getCode().toString());
                            System.out.printf("Key pressed: %s (%d)\n", keyEvent.getCode(), keyboardInput);
                        } catch (Exception e) {
                            System.out.println("non letter key pressed");
                        }


                        if(keyEvent.getCode().toString().equals("BACK_SPACE"))
                        {
                            backspace.fire();
                        }
                        else if(keyEvent.getCode().toString().equals("ENTER"))
                        {
                            enter.fire();
                        }
                        else if (inputLabel.getText().isEmpty())
                        {
                            keyboardInput = keyMap.get(keyEvent.getCode().toString());
                            inputLabel.setText(String.valueOf(keysChar[keyboardInput]));
                        } else if(inputLabel.getText().length() < 5)
                        {
                            keyboardInput = keyMap.get(keyEvent.getCode().toString());

                            String inPrev = inputLabel.getText();
                            inputLabel.setText(inPrev + String.valueOf(keysChar[keyboardInput]));

                            if (inputLabel.getText().length() == 5)
                            {
                                wordInput = inputLabel.getText();
                                System.out.printf("inLabel: %s\n", wordInput);


                            /*for (int k = 0; k < constants.words.length; k++)
                            {
                                if (actualWord)
                                    break;
                                if (wordInput.equals(constants.words[k]))
                                    actualWord = true;

                            } */



                            }
                        }
                    }
                });
            }
        }
    }

    public static void main(String[] args)
    {
        launch();
    }
}

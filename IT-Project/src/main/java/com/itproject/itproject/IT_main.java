package com.itproject.itproject;

import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class IT_main extends Application
{

    //Load other Files
    static IT_auth auth = new IT_auth();
    static IT_constants constants = new IT_constants();
    static IT_api api = new IT_api();
    static IT_database db = new IT_database();

    private static int keyboardInput;
    private static String wordInput;


    @Override
    public void start(Stage primaryStage) {

        //Set Title & Icon
        Image icon = new Image(Objects.requireNonNull(MainScene.class.getResource("icon.png")).toExternalForm());
        primaryStage.getIcons().add(icon);
        primaryStage.setTitle("IT-Project: Wordle");

        db.opendb();
        auth.auth(primaryStage);
    }

    public static class MainScene {
        public static void show(Stage stage) throws IOException, InterruptedException
        {
            System.out.printf("[Account-Data] UID: %d | Username: %s\n\n", auth.getUiD(), auth.getUsername());



            AtomicReference<String> wordToGuess = new AtomicReference<>(api.getWord());
            System.out.printf("Generated Word: %s\n", wordToGuess.get());

            BorderPane pane = new BorderPane();
            Scene scene = new Scene(pane);

            auth.auth(stage);

            scene.getRoot().requestFocus();
            scene.getStylesheets().add(Objects.requireNonNull(MainScene.class.getResource("style.css")).toExternalForm());
            stage.setScene(scene);
            stage.show();

            constants.setSize(stage);

            // === Stat UI-Components ===

            //Labels to show all the stats:

            Label stat0name = new Label("Number of Games: ");
            Label stat0stat = new Label();

            Label stat1name = new Label("Number of Wins: ");
            Label stat1stat = new Label();

            Label stat2name = new Label("Average Guesses: ");
            Label stat2stat = new Label();

            HBox stat0 = new HBox(stat0name, stat0stat);
            HBox stat1 = new HBox(stat1name, stat1stat);
            HBox stat2 = new HBox(stat2name, stat2stat);

            stat0.setAlignment(Pos.CENTER);
            stat0.setPadding(new Insets(15));
            stat0.setSpacing(10);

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

            VBox V_Statistics = new VBox(backButton,usn,stat0, stat1, stat2);
            V_Statistics.setAlignment(Pos.CENTER);
            V_Statistics.setPadding(new Insets(15));
            V_Statistics.setSpacing(10);

            // === Game UI-Components ===

            //Input Label

            Label inputLabel = new Label();
            inputLabel.setVisible(false);
            inputLabel.setAlignment(Pos.CENTER);
            inputLabel.setPadding(new Insets(10));

            //Labels to show all guesses in

            Label[] guess_labels = new Label[30];

            HBox[] guess_rows = new HBox[6];

            for(int i = 0; i < 6; i++) {
                guess_rows[i] = new HBox();
                guess_rows[i].setSpacing(8);
                guess_rows[i].setAlignment(Pos.CENTER);
                for(int k = 0; k < 5; k++) {
                    int index = i * 5 + k;
                    guess_labels[index] = new Label();
                    guess_labels[index].getStyleClass().add("guess_label");
                    guess_labels[index].setAlignment(Pos.CENTER);
                    guess_labels[index].setMinSize(62, 62);
                    guess_labels[index].setMaxSize(62, 62);
                    guess_rows[i].getChildren().add(guess_labels[index]);
                }
            }

            //Keyboard

            Button[] keys = new Button[26];
            char[] keysChar = {     'Q', 'W', 'E', 'R', 'T', 'Z', 'U', 'I', 'O', 'P',
                                    'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L',
                                    'Y', 'X', 'C', 'V', 'B', 'N', 'M'};

            Button backspace = new Button("⌫");
            Button enter = new Button("ENTER");

            enter.setFocusTraversable(false);
            backspace.setFocusTraversable(false);

            enter.setMinSize(68, 58);
            enter.setMaxSize(68, 58);

            backspace.setMinSize(68, 58);
            backspace.setMaxSize(68, 58);

            Map<String, Integer> keyMap = new HashMap<>();
            for (int i = 0; i < 26; i++) {
                keyMap.put(String.valueOf(keysChar[i]), i);
            }

            for (int i = 0; i < keysChar.length; i++) {
                keys[i] = new Button(String.valueOf(keysChar[i]));
                keys[i].setFocusTraversable(false);
                keys[i].setMinSize(44, 58);
                keys[i].setMaxSize(44, 58);
            }

            int index = 0, row1Length = 10, row2Length = 9, row3Length = 7;

            HBox row1 = new HBox();
            for (int i = 0; i < row1Length; i++) {
                row1.getChildren().add(keys[index]);
                index++;
            }
            row1.setAlignment(Pos.CENTER);
            row1.setSpacing(6);

            HBox row2 = new HBox();
            for (int i = 0; i < row2Length; i++) {
                row2.getChildren().add(keys[index]);
                index++;
            }
            row2.setAlignment(Pos.CENTER);
            row2.setSpacing(6);

            HBox row3 = new HBox();
            row3.getChildren().add(enter);
            for (int i = 0; i < row3Length; i++) {
                row3.getChildren().add(keys[index]);
                index++;
            }
            row3.setAlignment(Pos.CENTER);
            row3.setSpacing(6);
            row3.getChildren().add(backspace);

            //Stat Button

            Button stats = new Button("View Statistics");
            stats.setFocusTraversable(false);
            HBox StatButton = new HBox(stats);

            StatButton.setAlignment(Pos.TOP_RIGHT);
            StatButton.setSpacing(10);
            StatButton.setPadding(new Insets(10));

            //Info Label

            Label infoLine1 = new Label();
            Label infoLine2 = new Label();
            infoLine1.setAlignment(Pos.CENTER);
            infoLine2.setAlignment(Pos.CENTER);

            VBox info =  new VBox(infoLine1,infoLine2);
            info.setAlignment(Pos.CENTER);
            info.setPadding(new Insets(15));
            info.setSpacing(10);

            //Vbox for main Game-Scene

            VBox V_Game = new VBox(StatButton, info, guess_rows[0], guess_rows[1], guess_rows[2], guess_rows[3], guess_rows[4], guess_rows[5], inputLabel, row1, row2, row3);
            V_Game.setAlignment(Pos.CENTER);
            V_Game.setSpacing(8);

            pane.setCenter(V_Game);

            // === End of UI-Declaration ===

            back.setOnAction(_ -> {
                pane.getChildren().clear();
                pane.setCenter(V_Game);
            });



            stats.setOnAction(_ -> {
                pane.getChildren().clear();
                pane.setCenter(V_Statistics);
                statUsn.setText(auth.getUsername());
                stat0stat.setText(String.format("%.0f", Double.parseDouble(db.getStats(auth.getUiD(), 0))));
                stat1stat.setText(String.format("%.0f", Double.parseDouble(db.getStats(auth.getUiD(), 1))));
                stat2stat.setText(String.format("%.2f", Double.parseDouble(db.getStats(auth.getUiD(), 2))));
            });

            //Atomic Variables needed to be accessible from within Lambda Functions
            AtomicInteger total_guesses = new AtomicInteger();
            AtomicBoolean roundFinished = new AtomicBoolean(false);
            AtomicInteger numChar = new AtomicInteger(0);


            //Removes 1 Letter from Input
            backspace.setOnAction(_ ->
            {
                if (!inputLabel.getText().trim().isEmpty() && pane.getChildren().contains(V_Game))
                {
                    int guess_index = 5 * total_guesses.get() + numChar.decrementAndGet();
                    if(guess_index >= total_guesses.get() * 5)
                    {
                        guess_labels[guess_index].setText("");
                    } else
                    {
                        numChar.incrementAndGet();
                    }

                    String input = inputLabel.getText();
                    inputLabel.setText((input.substring(0, input.length()-1)).strip());
                }
            });

            String[] listOfGuesses = new String[6];
            Arrays.fill(listOfGuesses, "");

            //Checks all Letters and checks if won
            enter.setOnAction(_ ->
            {
                if (!roundFinished.get() && pane.getChildren().contains(V_Game)) {
                    boolean actualWord;
                    boolean won = false;
                    wordInput = inputLabel.getText();

                    if (wordInput.length() == 5) {

                        try {
                            actualWord = api.checkWord(wordInput);
                        } catch (IOException | InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                        if (!wordInput.equals(wordToGuess.get()))
                        {
                            System.out.print("WORD not GUESSED!\n");
                            boolean[] used = new boolean[5];
                            boolean alreadyGuessed = false;
                            for (int i = 0; i < 6; i++) {
                                if (listOfGuesses[i].equals(wordInput)) {
                                    alreadyGuessed = true;
                                    break;
                                }
                            }
                            if (actualWord && !alreadyGuessed) {
                                // === At this point it counts as a guess ===

                                listOfGuesses[total_guesses.get()] = wordInput;
                                // reset info lines & number of chars in row
                                infoLine1.setText("");
                                inputLabel.setText("");
                                numChar.set(0);
                                // increase number of game stat once the first guess was taken
                                if(total_guesses.get() == 0)
                                {
                                    double gamesPlayed = Double.parseDouble(db.getStats(auth.getUiD(), 0));
                                    gamesPlayed++;
                                    db.setStats(auth.getUiD(), 0, gamesPlayed);
                                }

                                //Set all letters to not used
                                boolean[] letterUsed = new boolean[5];
                                Arrays.fill(letterUsed, false);

                                // Check for letters at correct position
                                for (int i = 0; i < 5; i++) {
                                    final int guess_index = 5 * total_guesses.get() + i;

                                    guess_labels[guess_index].setText(String.valueOf(wordInput.charAt(i)));

                                    if (wordInput.charAt(i) == wordToGuess.get().charAt(i)) {
                                        letterUsed[i] = true;

                                        // Mark green
                                        // Create invisible-out animation
                                        ScaleTransition flipOut = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                        flipOut.setFromX(1);
                                        flipOut.setToX(0);

                                        // Create visible-in animation
                                        ScaleTransition flipIn = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                        flipIn.setFromX(0);
                                        flipIn.setToX(1);

                                        // Delay based on position
                                        PauseTransition delay = new PauseTransition(Duration.seconds(0.2 * i)); // e.g., 0s, 0.2s, 0.4s, ...

                                        int finalI = i;
                                        delay.setOnFinished(_ -> {
                                            flipOut.setOnFinished(_ -> {
                                                guess_labels[guess_index].getStyleClass().add("correct_guess");
                                                keys[keyMap.get(String.valueOf(wordInput.charAt(finalI)))].getStyleClass().add("correct_guess");
                                                flipIn.play();
                                            });
                                            flipOut.play();
                                        });

                                        delay.play();
                                    }
                                }

                                // Check for correct letters at wrong position
                                for (int i = 0; i < 5; i++) {
                                    final int guess_index = 5 * total_guesses.get() + i;

                                    // Skip already green letters
                                    if (wordInput.charAt(i) == wordToGuess.get().charAt(i)) {
                                        continue;
                                    }

                                    boolean found = false;
                                    for (int k = 0; k < 5; k++) {
                                        if (!letterUsed[k] && wordInput.charAt(i) == wordToGuess.get().charAt(k)) {
                                            letterUsed[k] = true;
                                            found = true;
                                            break;
                                        }
                                    }

                                    if (found) {
                                        // mark yellow
                                        // Create invisible-out animation
                                        ScaleTransition flipOut = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                        flipOut.setFromX(1);
                                        flipOut.setToX(0);

                                        // Create visible-in animation
                                        ScaleTransition flipIn = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                        flipIn.setFromX(0);
                                        flipIn.setToX(1);

                                        // Delay based on position
                                        PauseTransition delay = new PauseTransition(Duration.seconds(0.2 * i)); // e.g., 0s, 0.2s, 0.4s, ...

                                        int finalI = i;
                                        delay.setOnFinished(_ -> {
                                            flipOut.setOnFinished(_ -> {
                                                guess_labels[guess_index].getStyleClass().add("partial_correct_guess");
                                                keys[keyMap.get(String.valueOf(wordInput.charAt(finalI)))].getStyleClass().add("partial_correct_guess");
                                                flipIn.play();
                                            });
                                            flipOut.play();
                                        });

                                        delay.play();
                                    } else {
                                        // mark grey / wrong
                                        // Create invisible-out animation
                                        ScaleTransition flipOut = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                        flipOut.setFromX(1);
                                        flipOut.setToX(0);

                                        // Create visible-in animation
                                        ScaleTransition flipIn = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                        flipIn.setFromX(0);
                                        flipIn.setToX(1);

                                        // Delay based on position
                                        PauseTransition delay = new PauseTransition(Duration.seconds(0.2 * i)); // e.g., 0s, 0.2s, 0.4s, ...

                                        int finalI1 = i;
                                        delay.setOnFinished(_ -> {
                                            flipOut.setOnFinished(_ -> {
                                                guess_labels[guess_index].getStyleClass().add("wrong_guess");
                                                keys[keyMap.get(String.valueOf(wordInput.charAt(finalI1)))].getStyleClass().add("wrong_guess");
                                                flipIn.play();
                                            });
                                            flipOut.play();
                                        });

                                        delay.play();
                                    }
                                }

                                total_guesses.getAndIncrement();

                                Arrays.fill(used, false);
                            }
                            else if (alreadyGuessed)
                            {
                                System.out.print("Word already Guessed\n");
                                infoLine1.setText("Word already Guessed");
                            }
                            else
                            {
                                System.out.print("Word not found\n");
                                infoLine1.setText("Word not found");
                            }
                        }
                        else
                        {
                            for (int i = 0; i < wordInput.length(); i++)
                            {
                                int guess_index = 5 * total_guesses.get() + i;
                                final int finali = i;
                                guess_labels[guess_index].setText(String.valueOf(wordInput.charAt(i)));
                                // Create invisible-out animation
                                ScaleTransition flipOut = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                flipOut.setFromX(1);
                                flipOut.setToX(0);

                                // Create visible-in animation
                                ScaleTransition flipIn = new ScaleTransition(Duration.seconds(0.2), guess_labels[guess_index]);
                                flipIn.setFromX(0);
                                flipIn.setToX(1);

                                // Delay based on position
                                PauseTransition delay = new PauseTransition(Duration.seconds(0.2 * finali));

                                delay.setOnFinished(_ -> {
                                    flipOut.setOnFinished(_ -> {
                                        guess_labels[guess_index].getStyleClass().add("correct_guess");
                                        keys[keyMap.get(String.valueOf(wordInput.charAt(finali)))].getStyleClass().add("correct_guess");
                                        flipIn.play();
                                    });
                                    flipOut.play();
                                });

                                delay.play();
                            }
                            System.out.print("WORD GUESSED!\n");

                            if(total_guesses.get() == 0)
                            {
                                double gamesPlayed = Double.parseDouble(db.getStats(auth.getUiD(), 0));
                                gamesPlayed++;
                                db.setStats(auth.getUiD(), 0, gamesPlayed);
                            }

                            total_guesses.getAndIncrement();
                            won = true;

                            //update average guesses statistic:
                            double averageGuesses = Double.parseDouble(db.getStats(auth.getUiD(), 2));
                            double wins = Double.parseDouble(db.getStats(auth.getUiD(), 1));

                            double averageGuessesDouble = (averageGuesses * wins + total_guesses.get()) / (wins + 1);

                            db.setStats(auth.getUiD(), 2, averageGuessesDouble);

                            //Update wins statistic by adding 1
                            wins ++;

                            db.setStats(auth.getUiD(), 1, wins);

                        }
                    }
                    if (total_guesses.get() == 6 || won)
                    {

                        //Set Labels depending on win condition
                        if (!won)
                        {
                            infoLine1.setText("You have Lost! The word was: " + wordToGuess);
                            infoLine2.setText("Press Enter to play again!");
                        }
                        else
                        {
                            infoLine1.setText("You have Won!");
                            infoLine2.setText("Press Enter to play again!");
                            System.out.println(total_guesses.get());
                        }
                        roundFinished.set(true);
                    }
                }
                else
                {
                    for (int i = 0; i < guess_labels.length; i++)
                    {
                        //Clear all CSS classes except standard once + clear label text
                        guess_labels[i].getStyleClass().clear();
                        guess_labels[i].getStyleClass().add("guess_label");
                        guess_labels[i].getStyleClass().add("label");
                        guess_labels[i].setText("");
                    }

                    //Clear coloring of keyboard
                    for (int i = 0; i < keys.length; i++)
                    {
                        keys[i].getStyleClass().clear();
                        keys[i].getStyleClass().add("button");
                    }

                    //Generate new Word
                    try
                    {
                        wordToGuess.set(api.getWord());
                    } catch (IOException | InterruptedException e)
                    {
                        throw new RuntimeException(e);
                    }
                    System.out.printf("Generated Word: %s\n", wordToGuess.get());

                    //reset all labels + guess number
                    total_guesses.set(0);
                    infoLine1.setText("");
                    infoLine2.setText("");
                    inputLabel.setText("");
                    numChar.set(0);

                    Arrays.fill(listOfGuesses, "");

                    roundFinished.set(false);
                }
            });



            for (int i = 0; i < keys.length; i++)
            {
                if (!roundFinished.get())
                {
                    int finalI = i;

                    //Every time, A key is pressed on the On-Screen Keyboard, add it to the input label
                    keys[i].setOnAction(_ ->
                    {
                        int guess_index = 5 * total_guesses.get() + numChar.get();
                        if (guess_index <= 5 * total_guesses.get() + 4)
                        {
                            guess_labels[guess_index].setText(String.valueOf(keysChar[finalI]));
                            numChar.getAndIncrement();

                            ScaleTransition inputAnimationOut = new ScaleTransition(Duration.millis(30), guess_labels[guess_index]);
                            inputAnimationOut.setToX(1.1);
                            inputAnimationOut.setToY(1.1);
                            inputAnimationOut.setCycleCount(2);
                            inputAnimationOut.setAutoReverse(true);

                            inputAnimationOut.play();
                        }

                        if (inputLabel.getText().isEmpty())
                        {
                            inputLabel.setText(String.valueOf(keysChar[finalI]));
                        }
                        else if(inputLabel.getText().length() < 5)
                        {
                            String inPrev = inputLabel.getText();
                            inputLabel.setText(inPrev + keysChar[finalI]);
                        }
                    });
                }

            }

            //Whenever any key on keyboard is pressed
            scene.setOnKeyPressed(new EventHandler<KeyEvent>()
            {
                @Override
                public void handle(KeyEvent keyEvent)
                {
                    if(pane.getChildren().contains(V_Game) && !roundFinished.get() || keyEvent.getCode().toString().equals("ENTER") && pane.getChildren().contains(V_Game))
                    {
                        //check whether pressed key is on keyboard
                        try
                        {
                            keyboardInput = keyMap.get(keyEvent.getCode().toString());
                            System.out.printf("Key pressed: %s (%d)\n", keyEvent.getCode(), keyboardInput);

                            int guess_index = 5 * total_guesses.get() + numChar.get();
                            if (guess_index <= 5 * total_guesses.get() + 4)
                            {

                                numChar.getAndIncrement();
                                guess_labels[guess_index].setText(String.valueOf(keysChar[keyboardInput]));

                                ScaleTransition inputAnimationOut = new ScaleTransition(Duration.millis(30), guess_labels[guess_index]);
                                inputAnimationOut.setToX(1.1);
                                inputAnimationOut.setToY(1.1);
                                inputAnimationOut.setCycleCount(2);
                                inputAnimationOut.setAutoReverse(true);

                                inputAnimationOut.play();
                            }

                            if (inputLabel.getText().isEmpty())
                            {
                                inputLabel.setText(String.valueOf(keysChar[keyboardInput]));
                            } else if(inputLabel.getText().length() < 5)
                            {
                                String inPrev = inputLabel.getText();
                                inputLabel.setText(inPrev + keysChar[keyboardInput]);
                            }

                        } catch (Exception e) {
                            //fire non-mapped keys when pressed
                            if(keyEvent.getCode().toString().equals("BACK_SPACE"))
                            {
                                backspace.fire();
                            }

                            else if(keyEvent.getCode().toString().equals("ENTER"))
                            {
                                enter.fire();
                            } else {
                                System.out.println("non keyboard-key pressed");
                            }
                        }
                    }

                }
            });
        }
    }

    public static void main(String[] args)
    {
        launch();
    }
}

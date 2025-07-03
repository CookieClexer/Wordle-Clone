package com.itproject.itproject;


import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

public class IT_constants
{
    public static final double wW = 1280; // windowWidth
    public static final double wH = 900; // windowHeigth

    public static final String[] localWordArray = {
            "apple", "zebra", "flute", "crisp", "glide", "blown", "hatch", "vivid", "quest", "jolly",
            "noble", "spice", "raven", "latch", "swirl", "plump", "grind", "witty", "knack", "troop",
            "badge", "fjord", "scoop", "trick", "ounce", "pearl", "gleam", "sweat", "brisk", "lunar",
            "dizzy", "shiny", "chalk", "quirk", "spine", "float", "blush", "pride", "twist", "dwell",
            "boast", "flock", "mimic", "beard", "reign", "pouch", "skull", "amber", "creek", "spore"}; // local word array (backup)

    public static final int localWordArraySize = localWordArray.length; // length of Word array

    public static final void setSize(Stage st, Scene sc) //set window size and position
    {
        st.setWidth(wW);
        st.setHeight(wH);

        // Set the minimum and maximum size of the window
        st.setMinWidth(wW);
        st.setMinHeight(wH);
        st.setMaxWidth(wW);
        st.setMaxHeight(wH);

        //logic trash fix it
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        double x = bounds.getMinX() + (bounds.getWidth() - sc.getWidth()) * 0.3;
        double y = bounds.getMinY() + (bounds.getHeight() - sc.getHeight()) * 0.7;
        st.setX(x);
        st.setY(y);


    }
}
package com.itproject.itproject;


import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class IT_constants // Class which contains often used constant values
{
    public static final double wW = 1280; // windowWidth
    public static final double wH = 900; // windowHeigth

    public static final String[] localWordArray = {
            "apple", "zebra", "flute", "crisp", "glide", "blown", "hatch", "vivid", "quest", "jolly",
            "noble", "spice", "raven", "latch", "swirl", "plump", "grind", "witty", "knack", "troop",
            "badge", "fjord", "scoop", "trick", "ounce", "pearl", "gleam", "sweat", "brisk", "lunar",
            "dizzy", "shiny", "chalk", "quirk", "spine", "float", "blush", "pride", "twist", "dwell",
            "boast", "flock", "mimic", "beard", "reign", "pouch", "skull", "amber", "creek", "spore"}; // Local word array (if api is not connected)

    public static final int localWordArraySize = localWordArray.length; // Length of local word array

    public static final void setSize(Stage st) { // Method to set a constant window-size and position
        st.setWidth(wW);
        st.setHeight(wH);

        // Set the minimum and maximum size of the window
        st.setMinWidth(wW);
        st.setMinHeight(wH);
        st.setMaxWidth(wW);
        st.setMaxHeight(wH);

        // Actually working centering logic ;)
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        double x = bounds.getMinX() + (bounds.getWidth() - wW) / 2;
        double y = bounds.getMinY() + (bounds.getHeight() - wH) / 2;
        st.setX(x);
        st.setY(y);
    }

}
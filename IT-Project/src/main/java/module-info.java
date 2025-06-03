module com.itproject.itproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.itproject.itproject to javafx.fxml;
    exports com.itproject.itproject;
}
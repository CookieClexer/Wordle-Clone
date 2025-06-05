module com.itproject.itproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.xml.dom;


    opens com.itproject.itproject to javafx.fxml;
    exports com.itproject.itproject;
}
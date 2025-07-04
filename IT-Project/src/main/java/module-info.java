module com.itproject.itproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.xml.dom;
    requires java.net.http;
    requires java.sql;


    opens com.itproject.itproject to javafx.fxml;
    exports com.itproject.itproject;
}
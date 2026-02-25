module com.examble.panierclient {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.examble.panierclient to javafx.fxml;
    opens com.examble.panierclient.controller to javafx.fxml;
    opens com.examble.panierclient.model to javafx.base;
    exports com.examble.panierclient;
}
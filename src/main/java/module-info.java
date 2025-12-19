module com.example.mytunes {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.sql;

    opens com.example.mytunes.gui.controllers to javafx.fxml;
    exports com.example.mytunes;
}

module com.example.mytunes {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires com.example.mytunes;
    requires java.sql;

    opens myTunes to javafx.fxml;
    exports myTunes;
    exports com.example.mytunes;
}

module org.example.ca1 {
    requires javafx.controls;
    requires javafx.fxml;

    exports org.example.ca1.app;
    exports org.example.ca1.model;
    exports org.example.ca1.structures;

    opens org.example.ca1.app to javafx.fxml;
}
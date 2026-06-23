module com.example.ipl {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.desktop;

    opens com.example.ipl to javafx.fxml;
    exports com.example.ipl;
}
module com.amaal.filedownloadsimulator {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.amaal.filedownloadsimulator to javafx.fxml, javafx.graphics;
    exports com.amaal.filedownloadsimulator;
}
module com.chatchill {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.media;
    opens com.chatchill.Client to javafx.fxml;
    requires javafx.graphics;

    opens com.chatchill.Home to javafx.fxml;
    exports com.chatchill;
    exports com.chatchill.Home;
    exports com.chatchill.Admin;
    exports com.chatchill.Client;
    opens  com.chatchill.Admin to javafx.fxml;
}
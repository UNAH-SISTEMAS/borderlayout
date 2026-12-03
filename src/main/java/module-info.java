module com.unahpoom.borderlayout {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.base;

    opens com.unahpoom.borderlayout to javafx.fxml;
    exports com.unahpoom.borderlayout;
}

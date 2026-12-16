module com.mycompany.maldicaonupcia {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.mycompany.maldicaonupcia to javafx.fxml;
    opens controller to javafx.fxml;
    opens model to javafx.base, javafx.fxml;

    exports com.mycompany.maldicaonupcia;
    exports controller;
    exports model;
    exports dao;
    exports util;
}

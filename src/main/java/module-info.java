module org.server.resumenlpmatcher {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires org.apache.pdfbox;

    opens org.server.resumenlpmatcher to javafx.fxml;
    exports org.server.resumenlpmatcher;
    exports org.server.resumenlpmatcher.nlp;
    opens org.server.resumenlpmatcher.nlp to javafx.fxml;
    exports org.server.resumenlpmatcher.helpers;
    opens org.server.resumenlpmatcher.helpers to javafx.fxml;
    exports org.server.resumenlpmatcher.controllers;
    opens org.server.resumenlpmatcher.controllers to javafx.fxml;
}
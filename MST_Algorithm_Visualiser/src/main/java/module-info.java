module com.example.prj {
    requires javafx.controls;
    requires javafx.fxml;
    requires gs.core;
    requires gs.ui.javafx;
    requires java.desktop;
    requires javafx.swing;

    //requires java.desktop;
    //requires javafx.base;


    opens com.example.prj to javafx.fxml;
    exports com.example.prj;
}
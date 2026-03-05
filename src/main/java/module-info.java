module evaccination {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    exports evaccination.view;
    exports evaccination.controller;
    exports evaccination.model;
    exports evaccination.decorator;
    exports evaccination.factory;
    exports evaccination.observer;

    opens evaccination.view to javafx.fxml;
}

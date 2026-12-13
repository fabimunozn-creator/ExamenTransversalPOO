module cl.duoc.invaderzgames {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.invaderzgames to javafx.fxml;
    exports cl.duoc.invaderzgames;

    opens cl.duoc.invaderzgames.controller to javafx.fxml;
    exports cl.duoc.invaderzgames.controller;

    opens cl.duoc.invaderzgames.model to javafx.fxml;
    exports cl.duoc.invaderzgames.model;

    opens cl.duoc.invaderzgames.utils to javafx.fxml;
    exports cl.duoc.invaderzgames.utils;

    opens cl.duoc.invaderzgames.repository to javafx.fxml;
    exports cl.duoc.invaderzgames.repository;
}
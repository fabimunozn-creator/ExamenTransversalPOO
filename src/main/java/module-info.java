module cl.duoc.invaderzgames {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.invaderzgames to javafx.fxml;
    exports cl.duoc.invaderzgames;
}
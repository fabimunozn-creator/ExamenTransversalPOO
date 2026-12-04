module cl.duoc.invaderzgames {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens cl.duoc.invaderzgames to javafx.fxml;
    exports cl.duoc.invaderzgames;
}
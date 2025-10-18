module com.example.menuunidad2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires jdk.compiler;

    opens com.example.menuunidad2 to javafx.fxml;
    exports com.example.menuunidad2;
}
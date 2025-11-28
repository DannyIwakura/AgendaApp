module Modelo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.base;

    opens Modelo to javafx.fxml, javafx.graphics;
    opens Controlador to javafx.fxml, javafx.graphics;
    
    exports Modelo;
    exports Controlador;
}

package Controlador;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class CerrarController {   

    @FXML
    private Label mensaje;

    @FXML
    private void onConfirmar(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    private void onCerrar(ActionEvent event) {
        Stage stage = (Stage) mensaje.getScene().getWindow();
        stage.close();
    }
    
}

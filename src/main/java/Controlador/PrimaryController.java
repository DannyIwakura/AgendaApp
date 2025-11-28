package Controlador;

import Modelo.App;
import Modelo.Contacto;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;

public class PrimaryController {

    private SecondaryController controladorSecundario;

    private ObservableList<Contacto> contactos;
    @FXML
    private Label nombre;
    @FXML
    private TableView<Contacto> tabla;
    @FXML
    private TableColumn<Contacto, String> colNombre;
    @FXML
    private TableColumn<Contacto, String> colTelefono;
    @FXML
    private TableColumn<Contacto, String> colCorreo;
    @FXML
    private Label telefono;
    @FXML
    private Label correo;
    @FXML
    private Label web;
    @FXML
    private ImageView imagen;
    @FXML
    private StackPane imagenContainer;
    @FXML
    private Button primaryButton;
    @FXML
    private Button primaryButton1;
    @FXML
    private Button primaryButton11;
    @FXML
    private MenuItem estiloDefecto;
    @FXML
    private MenuItem estiloAccesibilidad;
    @FXML
    private MenuItem estiloDaltonismo;
    
    @FXML
    private AnchorPane root;
    
    private String estiloActivoSecondary = "/Estilos/secondary-defecto.css";

    @FXML
    private void initialize() throws IOException {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));

        tabla.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                //Cargamos los datos al selecionar la fila
                nombre.setText(newSel.getNombre() + " " + newSel.getApellidos());
                telefono.setText(newSel.getTelefono());
                correo.setText(newSel.getCorreo());
                web.setText(newSel.getWeb());

                //Cargar la imagen subida o si es nula la por defecto
                String imagenNombre = newSel.getImagenPath();
                InputStream is = getClass().getResourceAsStream("/images/" + imagenNombre);
                Image image;

                if (is != null) {
                    image = new Image(is);
                } else {
                    image = new Image(getClass().getResourceAsStream("/images/por-defecto.png"));
                }

                imagen.setImage(image);
            }
        });
        
    }

    @FXML
    private void OnAbrirDialogo(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/Vistas/secondary.fxml"));
        Parent rootSec = fxmlLoader.load();

        System.out.println(getClass().getResource(estiloActivoSecondary));
        // Aplicar estilo activo
        rootSec.getStylesheets().add(getClass().getResource(estiloActivoSecondary).toExternalForm());

        // Enlazar el controlador
        SecondaryController secController = fxmlLoader.getController();
        secController.setControladorPrimario(this);
        // **Pasar el CSS activo**
        secController.setEstiloActivo(estiloActivoSecondary);

        Stage dialogo = new Stage();
        dialogo.setTitle("Agenda App: Añadir Contacto");
        Scene escena = new Scene(rootSec);
        dialogo.setScene(escena);

        dialogo.sizeToScene();
        dialogo.initOwner(nombre.getScene().getWindow());
        dialogo.initModality(Modality.WINDOW_MODAL);

        Stage ventanaPrimaria = (Stage) nombre.getScene().getWindow();
        dialogo.setX(ventanaPrimaria.getX() + ventanaPrimaria.getWidth() + 12);
        dialogo.setY(ventanaPrimaria.getY());

        dialogo.show();
    }

    //Método para rellenar la tabla de contactos ya creados al iniciar
    public void setContactos(ObservableList<Contacto> contactos) {
        this.contactos = FXCollections.observableArrayList(contactos);
        tabla.setItems(this.contactos);
    }

    public ObservableList<Contacto> getContactosObservable() {
        return contactos;
    }

    @FXML
    private void onAbrirDialogoInfo(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/Vistas/info.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogoInfo = new Stage();
        dialogoInfo.setTitle("Info de apliación");

        Scene escenaInfo = new Scene(root);
        dialogoInfo.setScene(escenaInfo);
        dialogoInfo.sizeToScene();

        dialogoInfo.initOwner(nombre.getScene().getWindow());
        dialogoInfo.initModality(Modality.WINDOW_MODAL);

        dialogoInfo.show();
    }

    @FXML
    private void onCerrar(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/Vistas/cerrar.fxml"));
        Parent root = fxmlLoader.load();

        Stage dialogoInfo = new Stage();
        dialogoInfo.setTitle("Confirmación");

        Scene escenaInfo = new Scene(root);
        dialogoInfo.setScene(escenaInfo);
        dialogoInfo.sizeToScene();

        dialogoInfo.initOwner(nombre.getScene().getWindow());
        dialogoInfo.initModality(Modality.WINDOW_MODAL);

        dialogoInfo.show();
    }

    @FXML
    private void OnEliminarContacto(ActionEvent event) {
        Contacto contacto = tabla.getSelectionModel().getSelectedItem();
        if (contactos.contains(contacto)) {
            contactos.remove(contacto);
        }
    }

    @FXML
    private void OnEditarContacto(ActionEvent event) throws IOException {
        Contacto seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/Vistas/secondary.fxml"));
        Parent root = fxmlLoader.load();

        SecondaryController controller = fxmlLoader.getController();
        controller.setContacto(seleccionado);
        
        controller.setControladorPrimario(this);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        
        //Al abrirse se situa al lado de la ventana padre.
        Stage ventanaPrimaria = (Stage) nombre.getScene().getWindow();
        stage.setX(ventanaPrimaria.getX() + ventanaPrimaria.getWidth() + 12);
        stage.setY(ventanaPrimaria.getY());
        stage.show();
    }
    
    @FXML
    private void aplicarEstiloDefecto() {
        root.getStylesheets().clear();
        root.getStylesheets().add(getClass().getResource("/Estilos/primary-defecto.css").toExternalForm());
        estiloActivoSecondary = "/Estilos/secondary-defecto.css";
    }

    @FXML
    private void aplicarEstiloAccesibilidad() {
        Scene scene = nombre.getScene();

        root.getStylesheets().clear();
        root.getStylesheets().add(getClass().getResource("/Estilos/primary-accesibilidad.css").toExternalForm());
        Stage stage = (Stage) scene.getWindow();
        if (stage != null) {
            stage.setWidth(1200);
            stage.setHeight(800);
        }

        // Ajustar posiciones de los nodos para que no choquen
        nombre.setLayoutY(50);
        telefono.setLayoutY(80);
        correo.setLayoutY(120);
        web.setLayoutY(170);
        
        tabla.setLayoutY(300);

        primaryButton.setLayoutY(240);
        primaryButton1.setLayoutY(240);
        primaryButton1.setLayoutX(190);
        primaryButton11.setLayoutY(240);
        primaryButton11.setLayoutX(300);

        imagenContainer.setLayoutY(55);
        estiloActivoSecondary = "/Estilos/secondary-accesibilidad.css";
    }

    @FXML
    private void aplicarEstiloDaltonismo() {
        root.getStylesheets().clear();
        root.getStylesheets().add(getClass().getResource("/Estilos/primary-daltonismo.css").toExternalForm());
        estiloActivoSecondary = "/Estilos/secondary-daltonismo.css";
    }
    
    public TableView<Contacto> getTabla() {
        return tabla;
    }
}

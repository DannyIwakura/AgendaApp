package Controlador;

import Modelo.App;
import Modelo.Contacto;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class SecondaryController {
    
    private String estiloActivo;

    private PrimaryController ControladorPrimario;

    private Contacto contactoEditado;

    private String imagen = null;

    @FXML
    private Label nombreCompleto;
    @FXML
    private TextField campoNombre;
    @FXML
    private TextField campoApellido;
    @FXML
    private TextField campoTelefono;
    @FXML
    private TextField campoCorreo;
    @FXML
    private TextField campoWeb;
    @FXML
    private Button botonCrear;
    @FXML
    private ProgressBar barraProgreso;
    @FXML
    private Label nombreArchivo;
    @FXML
    private Label titulo;
    @FXML
    private Label tooltopNombre;
    @FXML
    private Label tootlTipTelefono;
    @FXML
    private Label toolTipApellido;
    @FXML
    private Label tootlTipEmail;
    @FXML
    private Label tootlTipWeb;
    
    @FXML
    private Label labelNombreCompleto;
    
    @FXML
    private AnchorPane root;
    @FXML
    private Label labelNombre;
    @FXML
    private Label labelAplellidos;
    @FXML
    private Label labelTelefono;
    @FXML
    private Label labelCorreo;
    @FXML
    private Label labelWeb;
    @FXML
    private Label labelImagen;
    @FXML
    private Button botonImagen;
    @FXML
    private Button btnCancelar;
    
    @FXML
    private Button botonIdioma;
    
    private BooleanProperty mostrarEnEspañol = new SimpleBooleanProperty(true);
 
    @FXML
    public void initialize() {
        
        // Binding para los labels
        labelNombre.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                      .then("Nombre")
                                      .otherwise("Name"));
        labelAplellidos.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                        .then("Apellido")
                                        .otherwise("Surname"));
        labelTelefono.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Teléfono")
                                         .otherwise("Phone"));
        labelWeb.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Web Peronal")
                                         .otherwise("Website"));
        labelCorreo.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Correo")
                                         .otherwise("Email"));
        labelImagen.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Imagen")
                                         .otherwise("Image"));
        nombreArchivo.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Uusando imagen por defecto")
                                         .otherwise("Using a default image"));
        labelNombreCompleto.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Nombre completo")
                                         .otherwise("Complete name"));
        btnCancelar.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Cancelar")
                                         .otherwise("Cancel"));
        botonCrear.textProperty().bind(Bindings.when(mostrarEnEspañol)
                                         .then("Crear")
                                         .otherwise("Create"));

        botonIdioma.setOnAction(e -> {
            mostrarEnEspañol.set(!mostrarEnEspañol.get());
                // Cambiar texto del botón según el idioma actual
                if (mostrarEnEspañol.get()) {
                    botonIdioma.setText("ES");
                } else {
                    botonIdioma.setText("EN");
                }
        });
        
        TextFormatter<String> telefonoFormatter = new TextFormatter<>(change -> {
            
            String newText = change.getControlNewText();

            // Eliminamos espacios para contar solo los dígitos
            String soloDigitos = newText.replaceAll(" ", "");

            // Solo permitir hasta 9 dígitos y solo números
            if (soloDigitos.matches("\\d{0,9}")) {
                return change;
            }
            return null;
        });
        
        campoTelefono.setTextFormatter(telefonoFormatter);
        BooleanBinding camposInvalidos = Bindings.createBooleanBinding(() -> {
            String nombre = campoNombre.getText().trim();
            String apellido = campoApellido.getText().trim();
            String telefono = campoTelefono.getText().trim();

            boolean nombreValido = !nombre.isEmpty() && !nombre.contains("  ");
            boolean apellidoValido = !apellido.isEmpty();
            boolean telefonoValido = !telefono.isEmpty();

            return !(nombreValido && apellidoValido && telefonoValido);
        }, campoNombre.textProperty(), campoApellido.textProperty(), campoTelefono.textProperty());

        botonCrear.disableProperty().bind(camposInvalidos);

        DoubleProperty progressValue = new SimpleDoubleProperty(0);
        barraProgreso.progressProperty().bind(progressValue);

        Runnable actualizarProgreso = () -> {
            double total = 3.0;
            double rellenados = 0;

            if (validarCampo(campoNombre, tooltopNombre, "El nombre", false)) rellenados++;
            if (validarCampo(campoApellido, toolTipApellido, "El apellido", true)) rellenados++;
            if (validarCampo(campoTelefono, tootlTipTelefono, "El teléfono", false)) rellenados++;

            progressValue.set(rellenados / total);

            if (validarSimple(campoNombre) && validarSimple(campoApellido)) {
                nombreCompleto.setText(campoNombre.getText().trim() + " " + campoApellido.getText().trim());
            } else {
                nombreCompleto.setText("");
            }
        };

        campoNombre.textProperty().addListener((obs, oldText, newText) -> actualizarProgreso.run());
        campoApellido.textProperty().addListener((obs, oldText, newText) -> actualizarProgreso.run());
        campoTelefono.textProperty().addListener((obs, oldText, newText) -> actualizarProgreso.run());
    }

    @FXML
    private void onEscribirTexto(KeyEvent event) {
        String nombreTxt = campoNombre.getText();
        String apellidoTxt = campoApellido.getText();

        // Validación: no vacío + sin espacios
        boolean nombreValido = nombreTxt != null && !nombreTxt.isEmpty() && !nombreTxt.contains(" ");
        boolean apellidoValido = apellidoTxt != null && !apellidoTxt.isEmpty() && !apellidoTxt.contains(" ");

        if (nombreValido && apellidoValido) {
            StringProperty nombre = new SimpleStringProperty(nombreTxt);
            StringProperty apellido = new SimpleStringProperty(apellidoTxt);
            StringBinding nombreApellido = (StringBinding) Bindings.concat(nombre, " ", apellido);
            nombreCompleto.setText(nombreApellido.get());
        }
    }

    @FXML
    private void onCrearContacto(ActionEvent event) {
        String nombre = campoNombre.getText();
        String apellido = campoApellido.getText();
        String telefono = campoTelefono.getText();
        String correo = campoCorreo.getText();
        String web = campoWeb.getText();
        
        if (!campoCorreo.getText().isEmpty()) {
            if (!campoCorreo.getText().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                tootlTipEmail.setText("Email inválido");
                return;
            } else {
                tootlTipWeb.setText("");
            }
        }

        if (!campoWeb.getText().isEmpty()) {
            if (!(web.startsWith("http://") || web.startsWith("https://")) || !web.contains(".")) {
                tootlTipWeb.setText("Web inválida");
                return;
            } else {
                tootlTipWeb.setText("");
            }
        }

        if (contactoEditado != null) {
            contactoEditado.setNombre(nombre);
            contactoEditado.setApellidos(apellido);
            contactoEditado.setTelefono(telefono);
            contactoEditado.setCorreo(correo);
            contactoEditado.setWeb(web);
            contactoEditado.setImagenPath(imagen);
        } else {
            Contacto contacto = new Contacto(nombre, apellido, telefono, correo, web, imagen);
            System.out.println("Creado: " + contacto);
            ControladorPrimario.getContactosObservable().add(contacto);
        }

        // Cerrar ventana
        Stage stage = (Stage) nombreCompleto.getScene().getWindow();
        stage.close();
        ControladorPrimario.getTabla().refresh();
    }

    @FXML
    private void onCerrar(ActionEvent event) {
        Stage stage = (Stage) campoNombre.getScene().getWindow();
        stage.close();
    }

    public void setControladorPrimario(PrimaryController controlador) {
        this.ControladorPrimario = controlador;
    }

    @FXML
    private void onSeleccionarImagen(ActionEvent event) throws IOException {
        //Creamos una instacia de FileChooser
        FileChooser fc = new FileChooser();
        fc.setTitle("Seleccionar imagen...");

        //Añadimos filtros para que sólo se puedan selecionar imágenes.
        FileChooser.ExtensionFilter filtrar = new FileChooser.ExtensionFilter("Imágenes (*.png, *.jpg)", "*.png", "*.jpg");
        fc.getExtensionFilters().add(filtrar);

        //Abrimos el cuadro de seleccion
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        File archivo = fc.showOpenDialog(stage);

        if (archivo != null) {
            //Obtenemos la ruta origen
            Path origen = archivo.toPath();
            Path destino = Paths.get("src/main/resources/images/" + archivo.getName());
            Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
            imagen = archivo.getName();
            nombreArchivo.setText(imagen);
        }
    }

    public void setContacto(Contacto c) {
        this.contactoEditado = c;
        botonCrear.textProperty().unbind();

        if (c != null) {
            // Modo editar
            campoNombre.setText(c.getNombre());
            campoApellido.setText(c.getApellidos());
            campoTelefono.setText(c.getTelefono());
            campoCorreo.setText(c.getCorreo());
            campoWeb.setText(c.getWeb());
            botonCrear.setText("Guardar cambios");
            titulo.setText("Editando: " + c.getNombre() + " " + c.getApellidos());
        } else {
            // Modo crear
            botonCrear.setText("Crear");
        }
    }
    
    private boolean validarCampo(TextField campo, Label errorLabel, String nombreCampo, boolean permitirEspacios) {
        String txt = campo.getText();

        if (txt.isEmpty()) {
            errorLabel.setText(nombreCampo + " no puede estar vacío");
            errorLabel.setVisible(true);
            return false;
        }

        if (!permitirEspacios && txt.contains(" ")) {
            errorLabel.setText(nombreCampo + " no puede contener espacios");
            errorLabel.setVisible(true);
            return false;
        }

        errorLabel.setVisible(false);
        return true;
    }
    
    private boolean validarSimple(TextField campo) {
        String txt = campo.getText();
        return !txt.isEmpty() && !txt.contains(" ");
    }
    
    public void aplicarEstilo(String cssPath) {
        root.getStylesheets().clear();
        root.getStylesheets().add(getClass().getResource(cssPath).toExternalForm());
    }
    
    // Setter para el CSS activo
    public void setEstiloActivo(String estilo) {
        this.estiloActivo = estilo;

        Platform.runLater(() -> {
        aplicarAjustesSegunEstilo();
    });
}

    
    //Ajustar elementos si el estilos es accesibilidad
    private void aplicarAjustesSegunEstilo() {
        if (estiloActivo != null && estiloActivo.contains("accesibilidad")) {
            Stage stage = (Stage) root.getScene().getWindow();
            if (stage != null) {
                stage.setWidth(900);
                stage.setHeight(600);
            }
            
            titulo.setLayoutX(300);
            barraProgreso.setLayoutY(500);
            campoNombre.setLayoutY(90);
            campoApellido.setLayoutY(90);
            campoTelefono.setLayoutY(180);
            campoCorreo.setLayoutY(180);
            campoWeb.setLayoutY(290);
            botonImagen.setLayoutY(290);
            nombreArchivo.setLayoutY(350);
            labelNombreCompleto.setLayoutY(420);
            nombreCompleto.setLayoutY(420);
            nombreCompleto.setLayoutX(320);
            labelAplellidos.setLayoutX(500);
            campoApellido.setLayoutX(500);
            campoCorreo.setLayoutX(500);
            labelCorreo.setLayoutX(500);
            labelImagen.setLayoutX(500);
            botonImagen.setLayoutX(500);
            nombreArchivo.setLayoutX(500);
            btnCancelar.setLayoutX(500);
            botonCrear.setLayoutX(680);
            btnCancelar.setLayoutY(500);
            botonCrear.setLayoutY(500);
            botonIdioma.setLayoutX(630);
        }
    }
}

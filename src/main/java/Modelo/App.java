package Modelo;

import Controlador.PrimaryController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static ArrayList<Contacto> contactos = new ArrayList<Contacto>();

    @Override
    public void start(Stage stage) throws IOException {
        Contacto c1 = new Contacto("Paco", "Cañizares", "968145896",  
                "paco@correo.es", "http://www.paco.es", null);
        Contacto c2 = new Contacto("Marina", "Lopez", "968141453",
                 "marina@correo.es", "http://www.marina.es", "marina.jpg");

        Contacto c3 = new Contacto("Ignacio", "Botía", "968203057",  
                 "ignacio@correo.es", "http://www.ignacio.es", null);
        
        contactos.add(c1);
        contactos.add(c2);
        contactos.add(c3);
        
        
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/Vistas/primary.fxml"));
        Parent root = fxmlLoader.load();
        PrimaryController controller = fxmlLoader.getController();
        controller.setContactos(FXCollections.observableArrayList(contactos));

        
        scene = new Scene(loadFXML("primary"));
        stage.setTitle("Agenda App");
        stage.setScene(scene);
        //Quiero que el tamaño sea el que esta definido en el FMXL
        stage.sizeToScene();
        //Y ademas que no se le pueda cambiar el tamaño
        stage.setResizable(false);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/Vistas/"+fxml + ".fxml"));
        Parent root = fxmlLoader.load();
        //Pasamos la lista de contactos que se ha creado al inciar la app
        PrimaryController controller = fxmlLoader.getController();
        ObservableList<Contacto> listaObservable = FXCollections.observableArrayList(contactos);
        controller.setContactos(listaObservable);
        return root;
    }

    public static void main(String[] args) {
        launch();
    }

}
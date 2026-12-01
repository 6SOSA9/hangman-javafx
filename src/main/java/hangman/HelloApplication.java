package hangman;

// las piezas del juego: el controlador de jair, mis archivos y mi pantalla
import hangman.controller.HangmanController;
import hangman.persistence.RepositorioArchivos;
import hangman.view.VistaJuegoFX;

// lo de javafx para abrir la ventana
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

// aqui arranca todo el programa
public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // cargo mi pantalla desde el fxml
        FXMLLoader cargador = new FXMLLoader(HelloApplication.class.getResource("juego-view.fxml"));
        Scene escena = new Scene(cargador.load(), 480, 520);

        // saco el objeto de mi clase VistaJuegoFX (la del fx:controller)
        VistaJuegoFX vista = cargador.getController();

        // creo el controlador de jair y le paso mi pantalla y mis archivos
        HangmanController controlador = new HangmanController(vista, new RepositorioArchivos());

        // y le paso el controlador a mi pantalla para que le pueda avisar de los clics y teclas
        vista.setControlador(controlador);

        // muestro la ventana
        stage.setTitle("Hangman · El ahorcado");
        stage.setScene(escena);
        stage.show();
    }
}
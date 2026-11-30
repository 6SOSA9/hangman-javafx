package hangman.provisional;

import hangman.controller.HangmanController;
import hangman.controller.Persistencia;
import hangman.controller.VistaJuego;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Random;

/** Vista y persistencia PROVISIONALES para probar el controlador. Se borra al integrar con la parte de B. */
public class AppProvisional extends Application implements VistaJuego {

    private final HBox casillas = new HBox(8);
    private final Label intentos = new Label("Intentos restantes: -");
    private final Label mensaje = new Label("Escribe tu nombre y pulsa Nueva partida.");
    private final TextArea historial = new TextArea();
    private HangmanController controller;

    @Override
    public void start(Stage stage) {
        TextField nombre = new TextField();
        nombre.setPromptText("Nombre del jugador");
        Button nueva = new Button("Nueva partida");
        Button ver = new Button("Ver historial");
        historial.setEditable(false);
        historial.setPrefRowCount(6);

        casillas.setAlignment(Pos.CENTER);
        mensaje.setWrapText(true);

        controller = new HangmanController(this, new RepositorioProvisional());

        VBox root = new VBox(14, new HBox(8, nombre, nueva), casillas, intentos, mensaje, ver, historial);
        root.setPadding(new Insets(16));
        root.setAlignment(Pos.TOP_CENTER);
        root.setFocusTraversable(true);

        // Botón Nueva partida: si inicia, el foco pasa al panel para que el TextField no consuma las teclas
        nueva.setOnAction(e -> {
            if (controller.nuevaPartida(nombre.getText())) {
                root.requestFocus();
            }
        });
        ver.setOnAction(e -> {
            controller.verHistorial();
            root.requestFocus();
        });

        Scene scene = new Scene(root, 480, 460);
        // Cada letra tecleada se procesa directamente (sin campo ni botón de confirmación)
        scene.addEventFilter(KeyEvent.KEY_TYPED, e -> {
            if (e.getTarget() != nombre) {
                controller.procesarTecla(e.getCharacter());
            }
        });

        stage.setTitle("Hangman (provisional)");
        stage.setScene(scene);
        stage.show();
    }

    // ----- VistaJuego -----
    @Override
    public void mostrarCasillas(List<Character> letras) {
        casillas.getChildren().clear();
        for (char c : letras) {
            Label casilla = new Label(c == '_' ? " " : String.valueOf(c).toUpperCase());
            casilla.setMinSize(36, 40);
            casilla.setAlignment(Pos.CENTER);
            casilla.setStyle("-fx-border-color: black; -fx-border-width: 2; -fx-font-size: 20px;");
            casillas.getChildren().add(casilla);
        }
    }

    @Override
    public void mostrarIntentos(int n) {
        intentos.setText("Intentos restantes: " + n);
    }

    @Override
    public void mostrarMensaje(String m) {
        mensaje.setText(m);
    }

    @Override
    public void mostrarHistorial(List<String> lineas) {
        historial.setText(String.join("\n", lineas));
    }

    // ----- Persistencia provisional -----
    static class RepositorioProvisional implements Persistencia {
        private static final Path PALABRAS = Path.of("palabras.txt");
        private static final Path HISTORIAL = Path.of("historial.txt");

        @Override
        public String leerPalabraAleatoria() throws IOException {
            List<String> lineas = Files.readAllLines(PALABRAS).stream()
                    .map(String::trim).filter(s -> !s.isEmpty()).toList();
            if (lineas.isEmpty()) {
                throw new IOException("el archivo está vacío");
            }
            return lineas.get(new Random().nextInt(lineas.size()));
        }

        @Override
        public void agregarRegistro(String nombre, String palabra, String resultado, int errores) throws IOException {
            String linea = nombre + "," + palabra + "," + resultado + "," + errores + System.lineSeparator();
            Files.writeString(HISTORIAL, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }

        @Override
        public List<String> leerHistorial() throws IOException {
            return Files.readAllLines(HISTORIAL); // lanza NoSuchFileException si no existe
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

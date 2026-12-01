package hangman.view;

// lo del juego de jair que voy a usar
import hangman.controller.HangmanController;


import hangman.controller.VistaJuego;

// las cosas de javafx que estan en mi fxml
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

// esta es mi pantalla, prometo hacer lo que pide VistaJuego
public class VistaJuegoFX implements VistaJuego {

    // los controles del fxml, tienen que llamarse igualito que los fx:id
    @FXML private VBox raiz;
    @FXML private TextField campoNombre;
    @FXML private Button botonNueva;
    @FXML private HBox filaCasillas;
    @FXML private Label etiquetaIntentos;
    @FXML private Label etiquetaMensaje;
    @FXML private Button botonHistorial;
    @FXML private TextArea areaHistorial;

    // el controlador del juego (el de jair), me lo pasan despues
    private HangmanController controlador;

    // con esto le paso el controlador a mi pantalla cuando arranca el programa
    public void setControlador(HangmanController controlador) {
        this.controlador = controlador;
    }

    // el controlador me dice cuantos intentos quedan y yo los pongo en la pantalla
    @Override
    public void mostrarIntentos(int intentos) {
        etiquetaIntentos.setText("Intentos restantes: " + intentos + " de 6");
    }

    // el controlador me manda un mensaje (acierto, error, victoria...) y yo lo muestro
    @Override
    public void mostrarMensaje(String mensaje) {
        etiquetaMensaje.setText(mensaje);
    }

    // me llega la lista con las partidas guardadas y las pongo una debajo de otra
    @Override
    public void mostrarHistorial(List<String> lineas) {
        String texto = "";
        for (int i = 0; i < lineas.size(); i++) {
            texto = texto + lineas.get(i) + "\n";
        }
        areaHistorial.setText(texto);
    }

    // me llegan las letras de la palabra (o '_' si no se ha adivinado)
    // y por cada una creo una casilla nueva
    @Override
    public void mostrarCasillas(List<Character> casillas) {
        // primero borro las casillas de antes, si no se me van acumulando
        filaCasillas.getChildren().clear();

        // recorro letra por letra
        for (int i = 0; i < casillas.size(); i++) {
            char letra = casillas.get(i);
            Label casilla = new Label();

            // si es '_' la dejo vacia, si no pongo la letra en mayuscula
            if (letra == '_') {
                casilla.setText(" ");
            } else {
                casilla.setText(String.valueOf(letra).toUpperCase());
            }

            // esto es para que se vea como un cuadrito
            casilla.setMinSize(36, 40);
            casilla.setAlignment(Pos.CENTER);
            casilla.setStyle("-fx-border-color: black; -fx-border-width: 2; -fx-font-size: 20px;");

            // meto la casilla en la fila del fxml
            filaCasillas.getChildren().add(casilla);
        }
    }

    // cuando le dan clic al boton Nueva partida
    @FXML
    private void clicNuevaPartida() {
        boolean empezo = controlador.nuevaPartida(campoNombre.getText());

        // si la partida arranco, le quito el foco al campo del nombre
        // para que las letras que escriban no se metan ahi
        if (empezo) {
            raiz.requestFocus();
        }
    }

    // cuando le dan clic al boton Ver historial
    @FXML
    private void clicVerHistorial() {
        controlador.verHistorial();
        raiz.requestFocus();
    }

    // esto pasa cada vez que alguien escribe una letra en el teclado
    @FXML
    private void teclaPresionada(KeyEvent evento) {
        // si estan escribiendo el nombre, no lo tomo como jugada
        if (evento.getTarget() == campoNombre) {
            return;
        }
        // le paso la letra al controlador y el decide que hacer
        controlador.procesarTecla(evento.getCharacter());
    }


}
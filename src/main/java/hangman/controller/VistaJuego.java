package hangman.controller;

import java.util.List;

public interface VistaJuego {
    void mostrarCasillas(List<Character> casillas);
    void mostrarIntentos(int intentos);
    void mostrarMensaje(String mensaje);
    void mostrarHistorial(List<String> lineas);
}
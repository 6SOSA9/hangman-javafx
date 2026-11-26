package hangman.controller;

import hangman.model.EstadoJuego;
import hangman.model.Juego;
import hangman.model.ResultadoJugada;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.ArrayList;
import java.util.List;

public class HangmanController {

    private final Juego juego = new Juego();
    private final VistaJuego vista;
    private final Persistencia persistencia;

    private String nombreJugador = "";
    private boolean partidaActiva = false;
    private boolean registroGuardado = false;

    public HangmanController(VistaJuego vista, Persistencia persistencia) {
        this.vista = vista;
        this.persistencia = persistencia;
    }

    /** Botón "Nueva partida". Devuelve true si la partida se inició. */
    public boolean nuevaPartida(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            vista.mostrarMensaje("El nombre no puede estar vacío.");
            return false;
        }
        if (nombre.contains(",")) {
            vista.mostrarMensaje("El nombre no puede contener comas.");
            return false;
        }

        String palabra;
        try {
            palabra = persistencia.leerPalabraAleatoria();
        } catch (IOException e) {
            partidaActiva = false;
            vista.mostrarMensaje("No se pudo leer palabras.txt: " + e.getMessage()
                    + ". Corrígelo y pulsa Nueva partida para reintentar.");
            return false;
        }

        nombreJugador = nombre.trim();
        juego.iniciar(palabra);
        registroGuardado = false;
        partidaActiva = true;
        refrescarVista();
        vista.mostrarMensaje("Partida iniciada. Teclea una letra.");
        return true;
    }

    /** Se llama con cada tecla escrita (KeyEvent.getCharacter()). */
    public void procesarTecla(String caracter) {
        if (!partidaActiva) {
            return; // sin partida o ya terminada: no se procesa nada
        }
        if (caracter == null || caracter.length() != 1) {
            vista.mostrarMensaje("Dato inválido: solo letras de la a a la z.");
            return;
        }

        char c = caracter.charAt(0);
        ResultadoJugada resultado = juego.jugar(c);

        switch (resultado) {
            case ACIERTO -> vista.mostrarMensaje("¡Bien! La letra '" + c + "' está en la palabra.");
            case ERROR -> vista.mostrarMensaje("La letra '" + c + "' no está en la palabra.");
            case REPETIDA -> vista.mostrarMensaje("Ya probaste la letra '" + c + "'.");
            case INVALIDA -> vista.mostrarMensaje("Dato inválido: solo letras de la a a la z.");
            case PARTIDA_TERMINADA -> { }
        }

        refrescarVista();

        if (juego.getEstado() != EstadoJuego.EN_CURSO) {
            terminarPartida();
        }
    }

    /** Botón "Ver historial". */
    public void verHistorial() {
        try {
            List<String> lineas = persistencia.leerHistorial();
            if (lineas.isEmpty()) {
                vista.mostrarHistorial(List.of("No hay partidas guardadas."));
            } else {
                vista.mostrarHistorial(lineas);
            }
        } catch (NoSuchFileException e) {
            vista.mostrarHistorial(List.of("No hay partidas guardadas."));
        } catch (IOException e) {
            vista.mostrarHistorial(List.of("No se pudo leer el historial: " + e.getMessage()));
        }
    }

    private void terminarPartida() {
        partidaActiva = false; // deja de procesar jugadas hasta otra partida

        boolean victoria = juego.getEstado() == EstadoJuego.VICTORIA;
        String resultado = victoria ? "Victoria" : "Derrota";

        // Revela la palabra secreta completa
        List<Character> palabraCompleta = new ArrayList<>();
        for (char letra : juego.getPalabra().toCharArray()) {
            palabraCompleta.add(letra);
        }
        vista.mostrarCasillas(palabraCompleta);

        String mensaje = resultado + ". La palabra era: " + juego.getPalabra();

        // Guarda una sola vez
        if (!registroGuardado) {
            try {
                persistencia.agregarRegistro(nombreJugador, juego.getPalabra(),
                        resultado, juego.getErrores());
                registroGuardado = true;
            } catch (IOException e) {
                mensaje += "\nNo se pudo guardar en el historial: " + e.getMessage();
            }
        }
        vista.mostrarMensaje(mensaje);
    }

    private void refrescarVista() {
        vista.mostrarCasillas(juego.getCasillas());
        vista.mostrarIntentos(juego.getIntentosRestantes());
    }
}
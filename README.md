# Hangman JavaFX

## Contrato de clases (paquete base: hangman)

### hangman.controller (interfaces, las define YAIR)
interface VistaJuego {
    void mostrarCasillas(List<Character> casillas);
    void mostrarIntentos(int intentos);
    void mostrarMensaje(String mensaje);
    void mostrarHistorial(List<String> lineas);
}

interface Persistencia {
    String leerPalabraAleatoria() throws IOException;
    void agregarRegistro(String nombre, String palabra, String resultado, int errores) throws IOException;
    List<String> leerHistorial() throws IOException;
}

### hangman.persistence (RODRIGO)
class RepositorioArchivos implements Persistencia

### hangman.view (RODRIGO)
La vista (FXML + clase) implementa VistaJuego.

### hangman.model (YAIR)
Juego, ResultadoJugada, EstadoJuego (ya listos).

## Ramas
- feature/modelo-controlador: YAIR
- feature/archivos-vista: RODRIGO

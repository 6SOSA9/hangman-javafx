# hangman-javafx
## Contrato de clases (paquete base: hangman)

### hangman.model (yair)
enum ResultadoJugada { ACIERTO, ERROR, REPETIDA, INVALIDA, PARTIDA_TERMINADA }
enum EstadoJuego { EN_CURSO, VICTORIA, DERROTA }

class Juego {
    void iniciar(String palabra);
    ResultadoJugada jugar(char c);
    List<Character> getCasillas();
    int getIntentosRestantes();
    int getErrores();
    EstadoJuego getEstado();
    String getPalabra();
}

### hangman.persistence (rodrigo)
class RepositorioArchivos {
    String leerPalabraAleatoria() throws IOException;
    void agregarRegistro(String nombre, String palabra, String resultado, int errores) throws IOException;
    List<String> leerHistorial() throws IOException;
}

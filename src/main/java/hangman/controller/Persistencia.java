package hangman.controller;

import java.io.IOException;
import java.util.List;

public interface Persistencia {
    String leerPalabraAleatoria() throws IOException;
    void agregarRegistro(String nombre, String palabra, String resultado, int errores) throws IOException;
    List<String> leerHistorial() throws IOException;
}
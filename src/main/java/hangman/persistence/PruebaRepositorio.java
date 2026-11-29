package hangman.persistence;


import java.io.IOException;
import java.util.List;

public class PruebaRepositorio {

    public static void main(String[] args) throws IOException {
        RepositorioArchivos repo = new RepositorioArchivos();

        // 1. Leer una palabra al azar de palabras.txt
        String palabra = repo.leerPalabraAleatoria();
        System.out.println("Palabra elegida: " + palabra);

        // 2. Guardar dos partidas en historial.txt
        repo.agregarRegistro("Sara", "palabra", "Victoria", 2);
        repo.agregarRegistro("Luis", "java", "Derrota", 6);

        // 3. Leer el historial y mostrar cada línea
        List<String> lineas = repo.leerHistorial();
        System.out.println("Lineas en el historial: " + lineas.size());
        for (int i = 0; i < lineas.size(); i++) {
            System.out.println(lineas.get(i));
        }
    }
}


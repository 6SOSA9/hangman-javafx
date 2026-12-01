package hangman.persistence;

import hangman.controller.Persistencia;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RepositorioArchivos implements Persistencia {
    private String rutaPalabras;
    private String rutaHistorial;

    public RepositorioArchivos(){
        rutaPalabras = "palabras.txt";
        rutaHistorial = "historial.txt";
    }
    // Lee todas las palabras de palabras.txt y devuelve una al azar
    public String leerPalabraAleatoria() throws IOException {

        // Parte 1: revisar que el archivo exista
        File archivo = new File(rutaPalabras);
        if (!archivo.exists()) {
            throw new IOException("el archivo no existe");
        }

        // Parte 2: leer el archivo línea por línea
        ArrayList<String> palabras = new ArrayList<>();
        BufferedReader lector = new BufferedReader(new FileReader(archivo));
        String linea = lector.readLine();
        while (linea != null) {
            linea = linea.trim();
            if (!linea.equals("")) {
                palabras.add(linea);
            }
            linea = lector.readLine();
        }
        lector.close();

        // Parte 3: revisar que haya al menos una palabra
        if (palabras.size() == 0) {
            throw new IOException("el archivo esta vacio");
        }

        // Parte 4: escoger una palabra al azar
        Random aleatorio = new Random();
        int posicion = aleatorio.nextInt(palabras.size());
        return palabras.get(posicion);
    }
    // Agrega una línea al final de historial.txt sin borrar las anteriores
    public void agregarRegistro(String nombre, String palabra, String resultado, int errores) throws IOException {
        FileWriter escritor = new FileWriter(rutaHistorial, true);
        escritor.write(nombre + "," + palabra + "," + resultado + "," + errores + "\n");
        escritor.close();
    }
    // Lee todas las líneas de historial.txt
    public List<String> leerHistorial() throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        File archivo = new File(rutaHistorial);

        // si todavía no hay historial, se devuelve la lista vacía
        if (!archivo.exists()) {
            return lineas;
        }

        BufferedReader lector = new BufferedReader(new FileReader(archivo));
        String linea = lector.readLine();
        while (linea != null) {
            if (!linea.trim().equals("")) {
                lineas.add(linea);
            }
            linea = lector.readLine();
        }
        lector.close();

        return lineas;
    }
}

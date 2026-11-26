package hangman.controller;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.ArrayList;
import java.util.List;

public class ControllerPruebas {

    static class VistaFalsa implements VistaJuego {
        String mensaje = "";
        int intentos = -1;
        List<Character> casillas = List.of();
        List<String> historial = List.of();

        public void mostrarCasillas(List<Character> c) { casillas = c; }
        public void mostrarIntentos(int i) { intentos = i; }
        public void mostrarMensaje(String m) { mensaje = m; }
        public void mostrarHistorial(List<String> l) { historial = l; }
    }

    static class PersistenciaFalsa implements Persistencia {
        String palabra = "sol";
        boolean falloLectura = false;
        boolean falloEscritura = false;
        List<String> lineas = new ArrayList<>();

        public String leerPalabraAleatoria() throws IOException {
            if (falloLectura) throw new IOException("archivo no encontrado");
            return palabra;
        }

        public void agregarRegistro(String n, String p, String r, int e) throws IOException {
            if (falloEscritura) throw new IOException("sin permisos");
            lineas.add(n + "," + p + "," + r + "," + e);
        }

        public List<String> leerHistorial() throws IOException {
            if (lineas.isEmpty()) throw new NoSuchFileException("historial.txt");
            return new ArrayList<>(lineas);
        }
    }

    public static void main(String[] args) {
        VistaFalsa v = new VistaFalsa();
        PersistenciaFalsa p = new PersistenciaFalsa();
        HangmanController c = new HangmanController(v, p);

        // Validación del nombre
        verificar("Nombre vacío no inicia partida",
                !c.nuevaPartida("  ") && v.mensaje.contains("nombre"));
        verificar("Nombre con coma no inicia partida",
                !c.nuevaPartida("Sa,ra") && v.mensaje.contains("comas"));

        // palabras.txt con problemas
        p.falloLectura = true;
        verificar("Fallo al leer palabras muestra mensaje",
                !c.nuevaPartida("Sara") && v.mensaje.contains("palabras.txt"));
        p.falloLectura = false;
        verificar("Tras el fallo, Nueva partida permite reintentar",
                c.nuevaPartida("Sara") && v.intentos == 6);

        // Mensajes y contador
        c.procesarTecla("z");
        verificar("Error descuenta intento", v.intentos == 5);
        c.procesarTecla("z");
        verificar("Repetida no descuenta y avisa",
                v.intentos == 5 && v.mensaje.contains("Ya probaste"));
        c.procesarTecla("5");
        verificar("Dato inválido no descuenta y avisa",
                v.intentos == 5 && v.mensaje.contains("solo letras"));

        // Victoria y guardado único
        c.procesarTecla("s");
        c.procesarTecla("o");
        c.procesarTecla("l");
        verificar("Victoria muestra resultado y palabra",
                v.mensaje.contains("Victoria") && v.mensaje.contains("sol"));
        verificar("Se guardó un registro con el formato correcto",
                p.lineas.size() == 1 && p.lineas.get(0).equals("Sara,sol,Victoria,1"));
        c.procesarTecla("x");
        c.procesarTecla("a");
        verificar("Teclas tras el resultado no agregan otro registro",
                p.lineas.size() == 1 && v.intentos == 5);

        // Derrota
        c.nuevaPartida("Luis");
        for (char ch : "abcdef".toCharArray()) c.procesarTecla(String.valueOf(ch));
        verificar("Derrota al sexto error con palabra revelada",
                v.mensaje.contains("Derrota") && v.mensaje.contains("sol"));
        verificar("Registro de derrota guardado y el anterior conservado",
                p.lineas.size() == 2 && p.lineas.get(1).equals("Luis,sol,Derrota,6"));

        // Fallo al escribir el historial
        p.falloEscritura = true;
        c.nuevaPartida("Ana");
        for (char ch : "sol".toCharArray()) c.procesarTecla(String.valueOf(ch));
        verificar("Fallo al guardar informa el error y mantiene el resultado",
                v.mensaje.contains("Victoria") && v.mensaje.contains("No se pudo guardar")
                        && p.lineas.size() == 2);
        p.falloEscritura = false;

        // Historial
        c.verHistorial();
        verificar("Ver historial muestra los registros guardados", v.historial.size() == 2);

        VistaFalsa v2 = new VistaFalsa();
        HangmanController c2 = new HangmanController(v2, new PersistenciaFalsa());
        c2.verHistorial();
        verificar("Historial inexistente informa que no hay partidas",
                v2.historial.get(0).contains("No hay partidas guardadas"));
    }

    private static void verificar(String nombre, boolean ok) {
        System.out.println((ok ? "[OK]    " : "[FALLA] ") + nombre);
    }
}
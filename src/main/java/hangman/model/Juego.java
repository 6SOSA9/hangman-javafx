package hangman.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Juego {

    public static final int MAX_ERRORES = 6;

    private String palabra = "";
    private final Set<Character> letrasProbadas = new HashSet<>();
    private int errores = 0;
    private EstadoJuego estado = EstadoJuego.EN_CURSO;

    /** Reinicia todo el estado con una nueva palabra secreta. */
    public void iniciar(String palabra) {
        this.palabra = palabra.trim().toLowerCase();
        this.letrasProbadas.clear();
        this.errores = 0;
        this.estado = EstadoJuego.EN_CURSO;
    }

    /** Procesa una letra y devuelve qué ocurrió. */
    public ResultadoJugada jugar(char c) {
        if (estado != EstadoJuego.EN_CURSO) {
            return ResultadoJugada.PARTIDA_TERMINADA;
        }

        c = Character.toLowerCase(c);
        if (c < 'a' || c > 'z') {
            return ResultadoJugada.INVALIDA;
        }

        if (letrasProbadas.contains(c)) {
            return ResultadoJugada.REPETIDA;
        }

        letrasProbadas.add(c);

        if (palabra.indexOf(c) >= 0) {
            if (palabraCompleta()) {
                estado = EstadoJuego.VICTORIA;
            }
            return ResultadoJugada.ACIERTO;
        }

        errores++;
        if (errores >= MAX_ERRORES) {
            estado = EstadoJuego.DERROTA;
        }
        return ResultadoJugada.ERROR;
    }

    private boolean palabraCompleta() {
        for (char letra : palabra.toCharArray()) {
            if (!letrasProbadas.contains(letra)) {
                return false;
            }
        }
        return true;
    }

    /** Una posición por letra: la letra si está revelada, '_' si no. */
    public List<Character> getCasillas() {
        List<Character> casillas = new ArrayList<>();
        for (char letra : palabra.toCharArray()) {
            casillas.add(letrasProbadas.contains(letra) ? letra : '_');
        }
        return casillas;
    }

    public int getIntentosRestantes() {
        return MAX_ERRORES - errores;
    }

    public int getErrores() {
        return errores;
    }

    public EstadoJuego getEstado() {
        return estado;
    }

    public String getPalabra() {
        return palabra;
    }

    public Set<Character> getLetrasProbadas() {
        return new HashSet<>(letrasProbadas);
    }
}
package hangman.model;

public class JuegoPruebas {

    public static void main(String[] args) {
        Juego j = new Juego();
        j.iniciar("palabra");

        verificar("Acierto revela todas las posiciones",
                j.jugar('a') == ResultadoJugada.ACIERTO
                        && j.getCasillas().toString().equals("[_, a, _, a, _, _, a]"));

        verificar("Error descuenta un intento",
                j.jugar('z') == ResultadoJugada.ERROR && j.getIntentosRestantes() == 5);

        verificar("Letra errada repetida no descuenta",
                j.jugar('z') == ResultadoJugada.REPETIDA && j.getIntentosRestantes() == 5);

        verificar("Letra acertada repetida no descuenta",
                j.jugar('a') == ResultadoJugada.REPETIDA && j.getIntentosRestantes() == 5);

        verificar("Dato inválido no descuenta",
                j.jugar('5') == ResultadoJugada.INVALIDA && j.getIntentosRestantes() == 5);

        // Victoria
        for (char c : "plbr".toCharArray()) j.jugar(c);
        verificar("Victoria al revelar toda la palabra",
                j.getEstado() == EstadoJuego.VICTORIA);
        verificar("Tras la victoria no cambia nada",
                j.jugar('x') == ResultadoJugada.PARTIDA_TERMINADA && j.getErrores() == 1);

        // Derrota
        j.iniciar("sol");
        for (char c : "abcdef".toCharArray()) j.jugar(c);
        verificar("Derrota al sexto error",
                j.getEstado() == EstadoJuego.DERROTA && j.getErrores() == 6);
        verificar("Tras la derrota no cambia nada",
                j.jugar('s') == ResultadoJugada.PARTIDA_TERMINADA && j.getErrores() == 6);

        // Reinicio
        j.iniciar("java");
        verificar("Nueva partida reinicia todo",
                j.getErrores() == 0 && j.getEstado() == EstadoJuego.EN_CURSO
                        && j.getLetrasProbadas().isEmpty());
    }

    private static void verificar(String nombre, boolean ok) {
        System.out.println((ok ? "[OK]    " : "[FALLA] ") + nombre);
    }
}
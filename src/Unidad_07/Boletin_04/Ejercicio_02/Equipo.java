package Unidad_07.Boletin_04.Ejercicio_02;

public class Equipo {
    private String nombre;
    private Jugador[] jugadores;
    private int numJugadores;

    public Equipo(String nombre, Jugador[] jugadores, int numJugadores) {
        this.setNombre(nombre);
        this.setJugadores(jugadores);
        this.setNumJugadores(numJugadores);
    }

    public final void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public final void setJugadores(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }

    public final void setNumJugadores(int numJugadores) {
        if (numJugadores >= 0) {
            this.numJugadores = numJugadores;
        } else {
            System.out.println("EL numero debe ser positivo.");
        }
    }

    public Jugador buscarJugador(int dorsal) {
        for (Jugador jugador : jugadores) {
            if (jugador.getDorsal() == dorsal) {
                return jugador;
            }
        }
        return null;
    }

    public boolean ficharJugador(Jugador jugador) {
        if (numJugadores >= jugadores.length || buscarJugador(jugador.getDorsal()) != null) {
            return false;
        }

        jugadores[numJugadores] = jugador;
        numJugadores++;
        return true;
    }

    public void mostrarPlantilla() {
        System.out.println("Equipo: " + nombre);
        System.out.println("Numero jugadores: " + numJugadores);

        for (int i = 0; i < numJugadores; i++) {
            jugadores[i].mostrarInformacion();
        }
    }
}

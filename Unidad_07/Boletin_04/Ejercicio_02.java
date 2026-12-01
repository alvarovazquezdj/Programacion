public class Ejercicio_02 {
    public static class Jugador {
        private int dorsal;
        private String nombre;
        private String posicion;
        private int goles;

        public Jugador(int dorsal, String nombre, String posicion) {
            this.dorsal = dorsal;
            this.setNombre(nombre);
            this.setPosicion(posicion);
            this.goles = 0;
        }

        public void marcarGol() {
            this.goles++;
        }

        public void mostrarInformacion() {
            System.out.println("Dorsal: " + dorsal);
            System.out.println("Nombre: " + nombre);
            System.out.println("Posicion: " + posicion);
            System.out.println("Goles: " + goles);
            System.out.println("------------------------------");
        }

        public final void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public final void setPosicion(String posicion) {
            this.posicion = posicion;
        }

        public final void setGoles(int goles) {
            this.goles = goles;
        }

        public int getDorsal() {
            return this.dorsal;
        }
    }

    public static class Equipo {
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
            if (numJugadores >= jugadores.length) {
                return false;
            }
            
            if (buscarJugador(jugador.getDorsal()) != null) {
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

    public static void main(String[] args) {
        Jugador j1 = new Jugador(1, "Pepe", "Portero");
        j1.marcarGol();
        Jugador j2 = new Jugador(2, "Juan", "Defensa");
        j2.marcarGol();
        j2.marcarGol();
        j2.marcarGol();
        Jugador j3 = new Jugador(3, "Luis", "Delantero");
        j3.marcarGol();
        j3.marcarGol();
        Jugador j4 = new Jugador(2, "Juan", "Defensa");
        j4.marcarGol();
        j4.marcarGol();
        Jugador j5 = new Jugador(3, "Carlos", "Delantero");
        j5.marcarGol();
        j5.marcarGol();
        j5.marcarGol();
        j5.marcarGol();
        j5.marcarGol();

        Jugador[] jugadores = { j1, j2, j3, j4, j5 };

        Equipo e1 = new Equipo("Lagartijas", jugadores, 5);

        e1.mostrarPlantilla();
    }
}
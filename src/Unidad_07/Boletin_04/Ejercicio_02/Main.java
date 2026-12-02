package Unidad_07.Boletin_04.Ejercicio_02;

public class Main {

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

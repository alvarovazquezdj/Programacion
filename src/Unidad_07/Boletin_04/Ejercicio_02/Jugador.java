package Unidad_07.Boletin_04.Ejercicio_02;

public class Jugador {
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

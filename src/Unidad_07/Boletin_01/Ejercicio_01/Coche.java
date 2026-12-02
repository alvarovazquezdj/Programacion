package Unidad_07.Boletin_01.Ejercicio_01;

public class Coche {
    String marca;
    String modelo;
    int velocidad;

    public void acelerar(int cantidad) {
        velocidad += cantidad;
    }

    public void frenar(int cantidad) {
        if (velocidad - cantidad < 0) {
            System.out.println("No es posible reducir la velocidad, el coche ya esta parado.");
            return;
        }

        velocidad -= cantidad;
    }
}

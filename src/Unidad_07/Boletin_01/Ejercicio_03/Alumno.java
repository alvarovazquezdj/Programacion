package Unidad_07.Boletin_01.Ejercicio_03;

public class Alumno {
    String nombre;
    int nota1;
    int nota2;
    int nota3;

    double calcularMedia() {
        return (nota1+nota2+nota3) / 3.0;
    }

    boolean estaAprobado() {
        return calcularMedia() >= 5;
    }   

    void mostrarBoletin() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println("Media: " + calcularMedia());
        System.out.println("Esta aprobado: " + estaAprobado());

    }
}

package Unidad_07.Boletin_01.Ejercicio_01;

public class Main {

    public static void main(String[] args) {

        Coche c1 = new Coche();
        c1.marca = "MG";
        c1.modelo = "ZS";
        c1.velocidad = 0;

        System.out.println(c1.marca);
        System.out.println(c1.modelo);
        System.out.println(c1.velocidad);

        c1.acelerar(5);

        System.out.println(c1.velocidad);

        c1.frenar(3);

        System.out.println(c1.velocidad);
        c1.frenar(3);
    }
}

package Unidad_07.Boletin_03.Ejercicio_01;

public class Main {

    public static void main(String[] args) {
        // Empleado 1: datos válidos
        Empleado empleado1 = new Empleado("EMP001", "Carlos", 30, 1800);

        // Empleado 2: datos incorrectos
        Empleado empleado2 = new Empleado("EMP002", "", 15, -500);

        empleado1.mostrarInformacion();
        empleado2.mostrarInformacion();
        empleado2.aumentarSalario(-40);
        empleado2.aumentarSalario(400);
        empleado2.mostrarInformacion();
    }
}

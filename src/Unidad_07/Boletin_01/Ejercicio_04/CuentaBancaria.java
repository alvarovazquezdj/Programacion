package Unidad_07.Boletin_01.Ejercicio_04;

public class CuentaBancaria {
    String titular;
    int saldo;

    void ingresar(double cantidad) {
        if (saldo < 0) {
            System.out.println("Error en cuenta " + titular + ". Actualmente esta cuenta tiene saldo negativo.");
            return;
        }

        saldo += cantidad;
    }

    void retirar(double cantidad) {
        if (saldo < 0) {
            System.out.println("Error en cuenta " + titular + ". Actualmente esta cuenta tiene saldo negativo.");
            return;
        }

        if (cantidad > saldo) {
            System.out.println("Error en cuenta " + titular + ". El saldo actual de la cuenta es inferior al que desea retirar.");
            return;
        }

        saldo -= cantidad;
    }

    void mostrarSaldo() {
        System.out.println(saldo);
    }
}

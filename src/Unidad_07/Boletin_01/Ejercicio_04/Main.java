package Unidad_07.Boletin_01.Ejercicio_04;

public class Main {
    public static void main(String[] args) {

        CuentaBancaria cb1 = new CuentaBancaria();
        cb1.titular = "Alvaro";
        cb1.saldo = 10000;

        CuentaBancaria cb2 = new CuentaBancaria();
        cb2.titular = "Carlos";
        cb2.saldo = 15000;

        cb1.ingresar(500);
        cb2.retirar(500);

        cb2.retirar(15000);

        System.out.print("Saldo cuenta " + cb1.titular + ": ");
        cb1.mostrarSaldo();
        System.out.print("Saldo cuenta " + cb2.titular + ": ");
        cb2.mostrarSaldo();

    }
}

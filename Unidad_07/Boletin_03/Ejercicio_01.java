package Unidad_07.Boletin_03;

public class Ejercicio_01 {
    public static class Empleado {
        private String codigo;
        private String nombre;
        private int edad;
        private double salario;

        public Empleado(String codigo, String nombre, int edad, double salario) {
            this.codigo = codigo;

            if (nombre == null || nombre.trim().isEmpty()) {
                this.nombre = "Desconocido";
            } else {
                this.nombre = nombre;
            }

            if (edad < 18 || edad > 70) {
                this.edad = 18;
            } else {
                this.edad = edad;
            }

            if (salario <= 0) {
                this.salario = 1200;
            } else {
                this.salario = salario;
            }

        }

        public String getCodigo() {
            return codigo;
        }

        public String getNombre() {
            return nombre;
        }

        public int getEdad() {
            return edad;
        }

        public double getSalario() {
            return salario;
        }

        public void setNombre(String nombre) {
            if (nombre != null && !nombre.trim().isEmpty()) {
                this.nombre = nombre;
            }
        }

        public void setEdad(int edad) {
            if (edad >= 18 && edad <= 70) {
                this.edad = edad;
            }
        }

        public void setSalario(double salario) {
            if (salario > 0) {
                this.salario = salario;
            }
        }

        public void aumentarSalario(double porcentaje) {
            if (porcentaje > 0) {
                salario += salario * porcentaje / 100;
            } else {
                System.out.println("El porcentaje debe ser mayor a 0");
            }
        }

        public void mostrarInformacion() {
            System.out.println("Codigo: " + codigo);
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
            System.out.println("Salario: " + salario);
            System.out.println("-------------------------");
        }
    }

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
package Unidad_07.Boletin_03;

public class Ejercicio_03 {

    public static class Alumno {
        private String expediente;
        private String nombre;
        private double nota1;
        private double nota2;
        private double nota3;

        // Constructor 1
        public Alumno(String expediente, String nombre, double nota1, double nota2, double nota3) {
            this.expediente = expediente;
            this.setNombre(nombre);
            this.setNota1(nota1);
            this.setNota2(nota2);
            this.setNota3(nota3);
        }

        // Constructor 2
        public Alumno(String expediente, String nombre) {
            this.expediente = expediente;
            this.setNombre(nombre);

            this.nota1 = 0;
            this.nota2 = 0;
            this.nota3 = 0;
        }

        // Get
        public String getExpediente() {
            return expediente;
        }

        public String getNombre() {
            return nombre;
        }

        public double getNota1() {
            return nota1;
        }

        public double getNota2() {
            return nota2;
        }

        public double getNota3() {
            return nota3;
        }

        // Set
        public final void setNombre(String nombre) {
            if (!nombre.trim().isEmpty()) {
                this.nombre = nombre;
            } else {
                this.nombre = "Desconocido";
            }
        }

        public final void setNota1(double nota1) {
            if (nota1 >= 0 && nota1 <= 10) {
                this.nota1 = nota1;
            }  else {
                this.nota1 = 0;
            }
        }

        public final void setNota2(double nota2) {
            if (nota2 >= 0 && nota2 <= 10) {
                this.nota2 = nota2;
            }  else {
                this.nota2 = 0;
            }
        }

        public final void setNota3(double nota3) {
            if (nota3 >= 0 && nota3 <= 10) {
                this.nota3 = nota3;
            }  else {
                this.nota3 = 0;
            }
        }

        public static void main(String[] args) {
            Alumno a1 = new Alumno("Primero", "Alvaro", 10, 8, 5);
        }
    }
}
package Unidad_07.Boletin_04;


public class Ejercicio_04 {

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
            } else {
                this.nota1 = 0;
            }
        }

        public final void setNota2(double nota2) {
            if (nota2 >= 0 && nota2 <= 10) {
                this.nota2 = nota2;
            } else {
                this.nota2 = 0;
            }
        }

        public final void setNota3(double nota3) {
            if (nota3 >= 0 && nota3 <= 10) {
                this.nota3 = nota3;
            } else {
                this.nota3 = 0;
            }
        }

    }

    public static class Aula {
        private Alumno[] alumnos;
        private int numAlumnos;

        public Aula(int numAlumnos) {
            this.alumnos = new Alumno[numAlumnos];

        }

        public boolean matricularAlumno(Alumno alumno) {

            if (this.alumnos.length != 0) {
                for (int i = 0; i < numAlumnos; i++) {
                    if (this.alumnos[i].getExpediente().trim().equalsIgnoreCase(alumno.getExpediente().trim())) {
                        System.out.println(alumno.getExpediente());
                        return false;

                    }
                }
            }

            alumnos[numAlumnos] = alumno;

            this.numAlumnos++;
            return true;
        }

        public Alumno buscarAlumno(String expediente) {
            if (expediente.trim().isEmpty()) {
                return null;
            }

            for (Alumno alumno : alumnos) {
                if (alumno.getExpediente().trim().equalsIgnoreCase(expediente.trim())) {
                    return alumno;
                }
            }

            return null;
        }

        public boolean eliminarAlumno(String expediente) {
            boolean encontrado = false;
            if (expediente.trim().isEmpty()) {
                return false;
            }

            for (int i = 0; i < numAlumnos; i++) {
                if (alumnos[i].getExpediente().trim().equalsIgnoreCase(expediente.trim())) {
                    alumnos[i] = alumnos[i + 1];
                    encontrado = true;
                }
            }

            if (encontrado) {
                alumnos[numAlumnos - 1] = null;
                numAlumnos--;
            }

            return false;
        }

        public Alumno[] getAlumnos() {
            return this.alumnos;
        }

        public int getNumAlumnos() {
            return this.numAlumnos;
        }

    }

    public static void main(String[] args) {
        Alumno a1 = new Alumno("E00001", "Alvaro", 10, 8, 5);
        Alumno a2 = new Alumno("E00002", "Carlos", 10, 8, 5);
        Alumno a3 = new Alumno("E00003", "Pepe", 10, 8, 5);

        Aula aula1 = new Aula(5);
        aula1.matricularAlumno(a1);
        aula1.matricularAlumno(a2);
        aula1.matricularAlumno(a3);



       for (int i = 0; i < aula1.getNumAlumnos(); i++) {
         System.out.println(aula1.getAlumnos()[i].getExpediente());
       }

       



    }
}
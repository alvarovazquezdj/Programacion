package Unidad_07.Boletin_04.Ejercicio_04;

public class Main {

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

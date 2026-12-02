package Unidad_07.Boletin_04.Ejercicio_04;

public class Aula {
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

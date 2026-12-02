package Unidad_07.Boletin_01.Ejercicio_02;

public class Libro {
    String titulo;
    String autor;
    int paginas;
    boolean prestado;

    public void mostrarInformacion() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Paginas: " + paginas);
        System.out.println("Prestado: " + prestado);
    }

    public void prestar() {
        if (prestado == true) {
            System.out.println("Error. Este libro esta prestado actualmente.");
            return;
        }

        prestado = true;
    }

    public void devolver() {
        if (prestado == false) {
            System.out.println("Error. Este libro esta devuelto actualmente.");
            return;
        }

        prestado = false;
    }

    public boolean esLibroLargo() {
        return paginas >= 300;
    }
}

package Unidad_07.Boletin_04;

public class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private int numLibros;

    public Biblioteca(String nombre, int capacidad) {

        this.nombre = nombre;
        this.libros = new Libro[capacidad];
        this.numLibros = 0;
    }

    public Libro buscarLibro(String isbn) {
        for (int i = 0; i < numLibros; i++) {
            if (libros[i].getIsbn().equals(isbn)) {
                return libros[i];
            }
        }
        return null;
    }

    public boolean agregarLibro(Libro libro) {
        if (libro == null || numLibros == libros.length) {
            return false;
        }
        if (buscarLibro(libro.getIsbn()) != null) {
            return false;
        }
        libros[numLibros] = libro;
        numLibros++;

        return true;
    }

    public void mostrarLibros() {
        System.out.println("Biblioteca: " + nombre);
        for (int i = 0; i < numLibros; i++) {
            libros[i].mostrarInformacion();
            System.out.println("-------------------");
        }
    }

    public boolean prestarLibro(String isbn) {
        Libro libro = buscarLibro(isbn);
        if (libro != null) {
            return libro.prestar();
        }
        return false;
    }

    public boolean devolverLibro(String isbn) {
        Libro libro = buscarLibro(isbn);
        if (libro != null) {
            return libro.devolver();
        }
        return false;
    }

    public int contarDisponibles() {
        int contador = 0;
        for (int i = 0; i < numLibros; i++) {
            if (!libros[i].isPrestado()) {
                contador++;
            }
        }
        return contador;
    }
}

public static void main(String[] args) {

}
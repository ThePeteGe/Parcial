import java.util.ArrayList;

class Libro {
    private int id;
    private String titulo;
    private String autor;
    private int cantidadTotal;
    private int cantidadDisponible;

    public Libro(int id, String titulo, String autor, int cantidadTotal) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadTotal = cantidadTotal;
        this.cantidadDisponible = cantidadTotal;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCantidadTotal() {
        return cantidadTotal;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void prestar() {
        if (cantidadDisponible > 0) {
            cantidadDisponible--;
            System.out.println("Libro \"" + titulo + "\" prestado.");
        } else {
            System.out.println("No hay copias disponibles para prestar.");
        }
    }

    public void devolver() {
        if (cantidadDisponible < cantidadTotal) {
            cantidadDisponible++;
            System.out.println("Libro \"" + titulo + "\" devuelto.");
        } else {
            System.out.println("No se puede devolver. Todas las copias están en la biblioteca.");
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Título: " + titulo + ", Autor: " + autor +
                ", Total: " + cantidadTotal + ", Disponible: " + cantidadDisponible;
    }
}

public class Biblioteca {
    private ArrayList<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro \"" + libro.getTitulo() + "\" agregado.");
    }

    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca.");
        } else {
            System.out.println("Libros disponibles:");
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }

    public Libro buscarLibro(int id) {
        for (Libro libro : libros) {
            if (libro.getId() == id) {
                return libro;
            }
        }
        return null;
    }

    public void eliminarLibro(int id) {
        Libro libro = buscarLibro(id);
        if (libro != null) {
            libros.remove(libro);
            System.out.println("Libro \"" + libro.getTitulo() + "\" eliminado.");
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    public void prestarLibro(int id) {
        Libro libro = buscarLibro(id);
        if (libro != null) {
            libro.prestar();
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    public void devolverLibro(int id) {
        Libro libro = buscarLibro(id);
        if (libro != null) {
            libro.devolver();
        } else {
            System.out.println("Libro no encontrado.");
        }
    }
}


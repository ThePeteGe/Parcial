import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("\n--- Menú Biblioteca ---");
            System.out.println("1. Agregar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Buscar libro");
            System.out.println("6. Eliminar libro");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            switch(opcion) {
                case "1":
                    System.out.print("Ingrese ID del libro: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese título del libro: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Ingrese autor del libro: ");
                    String autor = scanner.nextLine();
                    System.out.print("Ingrese cantidad total de libros: ");
                    int cantidadTotal = Integer.parseInt(scanner.nextLine());
                    biblioteca.agregarLibro(new Libro(id, titulo, autor, cantidadTotal));
                    break;
                case "2":
                    biblioteca.listarLibros();
                    break;
                case "3":
                    System.out.print("Ingrese ID del libro a prestar: ");
                    id = Integer.parseInt(scanner.nextLine());
                    biblioteca.prestarLibro(id);
                    break;
                case "4":
                    System.out.print("Ingrese ID del libro a devolver: ");
                    id = Integer.parseInt(scanner.nextLine());
                    biblioteca.devolverLibro(id);
                    break;
                case "5":
                    System.out.print("Ingrese ID del libro a buscar: ");
                    id = Integer.parseInt(scanner.nextLine());
                    Libro libro = biblioteca.buscarLibro(id);
                    if (libro != null) {
                        System.out.println(libro);
                    } else {
                        System.out.println("Libro no encontrado.");
                    }
                    break;
                case "6":
                    System.out.print("Ingrese ID del libro a eliminar: ");
                    id = Integer.parseInt(scanner.nextLine());
                    biblioteca.eliminarLibro(id);
                    break;
                case "7":
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }
}




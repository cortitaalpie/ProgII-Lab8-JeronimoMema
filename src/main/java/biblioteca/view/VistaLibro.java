package biblioteca.view;

import biblioteca.test.Main;
import biblioteca.controller.ControllerLibro;
import biblioteca.model.Libro;
import java.util.List;
import java.util.Scanner;

public class VistaLibro {

    private ControllerLibro controlador = new ControllerLibro();

    public void menu(Scanner sc) {
        int opcion;

        do {
            System.out.println("\n------- GESTIÓN DE LIBROS -------");
            System.out.println("1. Agregar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Buscar libro");
            System.out.println("4. Modificar libro");
            System.out.println("5. Eliminar libro");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = Main.leerOpcion(sc);

            switch (opcion) {
                case 1:
                    agregar(sc);
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    buscar(sc);
                    break;
                case 4:
                    modificar(sc);
                    break;
                case 5:
                    eliminar(sc);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void agregar(Scanner sc) {
        String isbn = Main.leerTexto(sc, "ISBN: ");

        if (controlador.buscarPorIsbn(isbn) != null) {
            System.out.println("Ya existe un libro con ese ISBN.");
            return;
        }

        String titulo = Main.leerTexto(sc, "Título: ");
        String autor = Main.leerTexto(sc, "Autor: ");
        String editorial = Main.leerTexto(sc, "Editorial: ");
        int anio = Main.leerEntero(sc, "Año de publicación: ");

        Libro nuevoLibro = new Libro(isbn, titulo, autor, editorial, anio);

        if (controlador.agregar(nuevoLibro)) {
            System.out.println("Libro agregado correctamente.");
        } else {
            System.out.println("No se pudo agregar el libro.");
        }
    }

    private void listar() {
        List<Libro> libros = controlador.obtener();

        System.out.printf("%n%-18s%-30s%s%n", "ISBN", "TÍTULO", "AUTOR");
        System.out.println("----------------------------------------------------------------------");

        for (Libro libro : libros) {
            System.out.printf("%-18s%-30s%s%n",
                    libro.getIsbn(),
                    libro.getTitulo(),
                    libro.getAutor());
        }
    }

    private void buscar(Scanner sc) {
        String isbn = Main.leerTexto(sc, "Ingrese el ISBN: ");
        Libro libro = controlador.buscarPorIsbn(isbn);

        if (libro == null) {
            System.out.println("No se encontró un libro con ese ISBN.");
        } else {
            System.out.println("\n" + libro);
        }
    }

    private void modificar(Scanner sc) {
        String isbn = Main.leerTexto(sc, "Ingrese el ISBN del libro a modificar: ");
        Libro libro = controlador.buscarPorIsbn(isbn);

        if (libro == null) {
            System.out.println("No se encontró un libro con ese ISBN.");
            return;
        }

        System.out.println("\nDatos actuales:\n" + libro);
        System.out.println("\nIngrese los nuevos datos:");

        libro.setTitulo(Main.leerTexto(sc, "Título: "));
        libro.setAutor(Main.leerTexto(sc, "Autor: "));
        libro.setEditorial(Main.leerTexto(sc, "Editorial: "));
        libro.setAnioPublicacion(Main.leerEntero(sc, "Año de publicación: "));

        if (controlador.modificar(libro)) {
            System.out.println("Libro modificado correctamente.");
        } else {
            System.out.println("No se pudo modificar el libro.");
        }
    }

    private void eliminar(Scanner sc) {
        String isbn = Main.leerTexto(sc, "Ingrese el ISBN del libro a eliminar: ");
        Libro libro = controlador.buscarPorIsbn(isbn);

        if (libro == null) {
            System.out.println("No se encontró un libro con ese ISBN.");
            return;
        }

        int prestamos = controlador.contarPrestamos(isbn);

        if (prestamos == -1) {
            return;
        }

        if (prestamos > 0) {
            System.out.println("No se puede eliminar \"" + libro.getTitulo() + "\" porque tiene préstamos registrados.");
            return;
        }

        int ejemplares = controlador.contarEjemplares(isbn);

        if (ejemplares == -1) {
            return;
        }

        if (ejemplares > 0) {
            System.out.println("Atención: también se eliminarán sus " + ejemplares + " ejemplar(es).");
        }

        String respuesta = Main.leerTexto(sc, "¿Está seguro de eliminar el libro \"" + libro.getTitulo() + "\"? (S/N): ");

        if (!respuesta.equalsIgnoreCase("S")) {
            System.out.println("Operación cancelada.");
            return;
        }

        if (controlador.eliminar(libro)) {
            System.out.println("Libro eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el libro.");
        }
    }
}

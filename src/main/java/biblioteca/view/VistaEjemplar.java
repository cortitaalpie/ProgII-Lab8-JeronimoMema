package biblioteca.view;

import biblioteca.test.Main;
import biblioteca.controller.ControllerEjemplar;
import biblioteca.controller.ControllerLibro;
import biblioteca.model.Ejemplar;
import biblioteca.model.Libro;

import java.util.List;
import java.util.Scanner;

public class VistaEjemplar {

    private ControllerLibro controladorLibro = new ControllerLibro();
    private ControllerEjemplar controlador = new ControllerEjemplar();

    public void menu(Scanner sc) {
        int opcion;

        do {
            System.out.println("\n------- GESTIÓN DE EJEMPLARES -------");
            System.out.println("1. Agregar ejemplar");
            System.out.println("2. Listar ejemplares de un libro");
            System.out.println("3. Modificar estado");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = Main.leerOpcion(sc);

            switch (opcion) {
                case 1:
                    agregar(sc);
                    break;
                case 2:
                    listarPorLibro(sc);
                    break;
                case 3:
                    modificarEstado(sc);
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

        Libro libro = controladorLibro.buscarPorIsbn(isbn);

        if (libro == null) {
            System.out.println("No existe libro con ese ISBN.");
            return;
        }

        int nroEjemplar = Main.leerEntero(sc, "Nro Ejemplar: ");

        if (nroEjemplar <= 0) {
            System.out.println("El número de ejemplar debe ser mayor a 0.");
            return;
        }

        if (controlador.buscar(isbn, nroEjemplar) != null) {
            System.out.println("Ya existe el ejemplar " + nroEjemplar + " de \"" + libro.getTitulo() + "\".");
            return;
        }

        Ejemplar nuevoEjemplar = new Ejemplar(isbn, nroEjemplar, Ejemplar.DISPONIBLE);

        if (controlador.agregar(nuevoEjemplar)) {
            System.out.println("Ejemplar agregado correctamente.");
        } else {
            System.out.println("No se pudo agregar el ejemplar.");
        }
    }

    private void listarPorLibro(Scanner sc) {

        String isbn = Main.leerTexto(sc, "Ingresa el isbn del libro por el que quieres listar: ");

        Libro libro = controladorLibro.buscarPorIsbn(isbn);

        if (libro == null) {
            System.out.println("No se encontró un libro con ese ISBN.");
            return;
        }

        List<Ejemplar> ejemplares = controlador.obtenerPorLibro(isbn);

        if (ejemplares.isEmpty()) {
            System.out.println("El libro no tiene ejemplares registrados.");
            return;
        }

        System.out.println("\nLibro: " + libro.getTitulo() + "\n");
        System.out.printf("%-13s%s%n", "Ejemplar", "Estado");
        System.out.println("-------------------------");

        for (Ejemplar ejemplar : ejemplares) {
            System.out.printf("%-13d%s%n", ejemplar.getNroEjemplar(), ejemplar.getEstado());
        }
    }

    private void modificarEstado(Scanner sc) {
        String isbn = Main.leerTexto(sc, "ISBN del libro: ");
        int nroEjemplar = Main.leerEntero(sc, "Número de ejemplar: ");

        Ejemplar ejemplar = controlador.buscar(isbn, nroEjemplar);

        if (ejemplar == null) {
            System.out.println("No se encontró ese ejemplar.");
            return;
        }

        System.out.println("Estado actual: " + ejemplar.getEstado());
        System.out.println("1. " + Ejemplar.DISPONIBLE);
        System.out.println("2. " + Ejemplar.PRESTADO);

        int opcion = Main.leerEntero(sc, "Seleccione el nuevo estado: ");
        String nuevoEstado;

        switch (opcion) {
            case 1:
                nuevoEstado = Ejemplar.DISPONIBLE;
                break;
            case 2:
                nuevoEstado = Ejemplar.PRESTADO;
                break;
            default:
                System.out.println("Opción inválida.");
                return;
        }

        if (nuevoEstado.equals(ejemplar.getEstado())) {
            System.out.println("El ejemplar ya está en estado " + nuevoEstado + ".");
            return;
        }

        ejemplar.setEstado(nuevoEstado);

        if (controlador.modificar(ejemplar)) {
            System.out.println("Estado modificado correctamente.");
        } else {
            System.out.println("No se pudo modificar el estado.");
        }
    }
}

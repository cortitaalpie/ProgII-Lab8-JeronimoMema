package biblioteca.view;

import biblioteca.test.Main;
import biblioteca.controller.ControllerEjemplar;
import biblioteca.controller.ControllerLibro;
import biblioteca.controller.ControllerPrestamo;
import biblioteca.controller.ControllerSocio;
import biblioteca.model.Ejemplar;
import biblioteca.model.Libro;
import biblioteca.model.Prestamo;
import biblioteca.model.Socio;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class VistaPrestamo {

    private ControllerPrestamo controlador = new ControllerPrestamo();
    private ControllerSocio controladorSocio = new ControllerSocio();
    private ControllerLibro controladorLibro = new ControllerLibro();
    private ControllerEjemplar controladorEjemplar = new ControllerEjemplar();

    public void menu(Scanner sc) {
        int opcion;

        do {
            System.out.println("\n------- GESTIÓN DE PRÉSTAMOS -------");
            System.out.println("1. Registrar préstamo");
            System.out.println("2. Registrar devolución");
            System.out.println("3. Listar préstamos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = Main.leerOpcion(sc);

            switch (opcion) {
                case 1:
                    registrar(sc);
                    break;
                case 2:
                    registrarDevolucion(sc);
                    break;
                case 3:
                    listar();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void registrar(Scanner sc) {
        int idSocio = Main.leerEntero(sc, "ID del socio: ");
        Socio socio = controladorSocio.buscarPorId(idSocio);

        if (socio == null) {
            System.out.println("No se encontró un socio con ese ID.");
            return;
        }

        String isbn = Main.leerTexto(sc, "ISBN: ");
        Libro libro = controladorLibro.buscarPorIsbn(isbn);

        if (libro == null) {
            System.out.println("No se encontró un libro con ese ISBN.");
            return;
        }

        int nroEjemplar = Main.leerEntero(sc, "Número de ejemplar: ");
        Ejemplar ejemplar = controladorEjemplar.buscar(isbn, nroEjemplar);

        if (ejemplar == null) {
            System.out.println("No se encontró ese ejemplar.");
            return;
        }

        if (!ejemplar.getEstado().equals(Ejemplar.DISPONIBLE)) {
            System.out.println("El ejemplar no está disponible (estado: " + ejemplar.getEstado() + ").");
            return;
        }

        LocalDate fechaPrestamo = Main.leerFecha(sc, "Fecha del préstamo (aaaa-mm-dd): ");
        LocalDate fechaPrevista = Main.leerFecha(sc, "Fecha prevista de devolución (aaaa-mm-dd): ");

        if (fechaPrevista.isBefore(fechaPrestamo)) {
            System.out.println("La fecha prevista de devolución no puede ser anterior a la del préstamo.");
            return;
        }

        Prestamo nuevoPrestamo = new Prestamo(0, idSocio, isbn, nroEjemplar, fechaPrestamo, fechaPrevista, null);

        if (controlador.registrar(nuevoPrestamo)) {
            System.out.println("Préstamo registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar el préstamo. No se guardó ningún cambio.");
        }
    }

    private void listar() {
        List<Prestamo> prestamos = controlador.obtener();

        System.out.printf("%n%-5s%-20s%-30s%s%n", "ID", "SOCIO", "LIBRO", "F. PRÉSTAMO");
        System.out.println("-----------------------------------------------------------------------");

        for (Prestamo prestamo : prestamos) {
            Socio socio = controladorSocio.buscarPorId(prestamo.getIdSocio());
            Libro libro = controladorLibro.buscarPorIsbn(prestamo.getIsbn());

            System.out.printf("%-5d%-20s%-30s%s%n",
                    prestamo.getIdPrestamo(),
                    socio.getNombre(),
                    libro.getTitulo(),
                    prestamo.getFechaPrestamo());
        }
    }

    private void registrarDevolucion(Scanner sc){

        int idPrestamo = Main.leerEntero(sc, "ID del préstamo: ");

        Prestamo prestamo = controlador.buscarPorId(idPrestamo);

        if (prestamo == null) {
            System.out.println("No se encontró ningún préstamo con ese ID.");
            return;
        }

        if (prestamo.getFechaDevolucionReal() != null) {
            System.out.println("Este préstamo ya fue devuelto el " + prestamo.getFechaDevolucionReal() + ".");
            return;
        }

        if (controlador.registrarDevolucion(prestamo)) {
            System.out.println("Devolución registrada correctamente.");
        } else {
            System.out.println("No se pudo registrar la devolución. No se guardó ningún cambio.");
        }
    }
}

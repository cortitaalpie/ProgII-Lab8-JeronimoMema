package biblioteca.view;

import biblioteca.test.Main;
import biblioteca.controller.ControllerSocio;
import biblioteca.model.Socio;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class VistaSocio {

    private ControllerSocio controlador = new ControllerSocio();

    public void menu(Scanner sc) {
        int opcion;

        do {
            System.out.println("\n------- GESTIÓN DE SOCIOS -------");
            System.out.println("1. Agregar socio");
            System.out.println("2. Listar socios");
            System.out.println("3. Buscar socio");
            System.out.println("4. Modificar socio");
            System.out.println("5. Eliminar socio");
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
        String dni = Main.leerTexto(sc, "DNI: ");

        if (controlador.buscarPorDni(dni) != null) {
            System.out.println("Ya existe un socio con ese DNI.");
            return;
        }

        String nombre = Main.leerTexto(sc, "Nombre: ");
        String telefono = Main.leerTexto(sc, "Teléfono: ");
        LocalDate fechaAlta = Main.leerFecha(sc, "Fecha de alta (aaaa-mm-dd): ");

        Socio nuevoSocio = new Socio(0, nombre, dni, telefono, fechaAlta);

        if (controlador.agregar(nuevoSocio)) {
            System.out.println("Socio agregado correctamente.");
        } else {
            System.out.println("No se pudo agregar el socio.");
        }
    }

    private void listar() {
        List<Socio> socios = controlador.obtener();

        System.out.printf("%n%-6s%-20s%-11s%s%n", "ID", "NOMBRE", "DNI", "TELÉFONO");
        System.out.println("---------------------------------------------------------");

        for (Socio socio : socios) {
            System.out.printf("%-6d%-20s%-11s%s%n",
                    socio.getIdSocio(),
                    socio.getNombre(),
                    socio.getDni(),
                    socio.getTelefono());
        }
    }

    private void buscar(Scanner sc) {
        String dni = Main.leerTexto(sc, "Ingrese el DNI: ");
        Socio socio = controlador.buscarPorDni(dni);

        if (socio == null) {
            System.out.println("No se encontró un socio con ese DNI.");
        } else {
            System.out.println("\n" + socio);
        }
    }

    private void modificar(Scanner sc) {
        String dni = Main.leerTexto(sc, "Ingrese el DNI del socio a modificar: ");
        Socio socio = controlador.buscarPorDni(dni);

        if (socio == null) {
            System.out.println("No se encontró un socio con ese DNI.");
            return;
        }

        System.out.println("\nDatos actuales:\n" + socio);
        System.out.println("\nIngrese los nuevos datos:");

        socio.setNombre(Main.leerTexto(sc, "Nombre: "));
        socio.setTelefono(Main.leerTexto(sc, "Teléfono: "));

        if (controlador.modificar(socio)) {
            System.out.println("Socio modificado correctamente.");
        } else {
            System.out.println("No se pudo modificar el socio.");
        }
    }

    private void eliminar(Scanner sc) {
        int idSocio = Main.leerEntero(sc, "Ingrese el ID del socio a eliminar: ");
        Socio socio = controlador.buscarPorId(idSocio);

        if (socio == null) {
            System.out.println("No se encontró un socio con ese ID.");
            return;
        }

        int prestamos = controlador.contarPrestamos(idSocio);

        if (prestamos == -1) {
            return;
        }

        if (prestamos > 0) {
            System.out.println("No se puede eliminar a " + socio.getNombre() + " porque tiene préstamos registrados.");
            return;
        }

        String respuesta = Main.leerTexto(sc, "¿Está seguro de eliminar al socio \"" + socio.getNombre() + "\"? (S/N): ");

        if (!respuesta.equalsIgnoreCase("S")) {
            System.out.println("Operación cancelada.");
            return;
        }

        if (controlador.eliminar(socio)) {
            System.out.println("Socio eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el socio.");
        }
    }
}

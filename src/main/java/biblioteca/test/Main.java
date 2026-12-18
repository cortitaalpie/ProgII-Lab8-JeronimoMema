package biblioteca.test;

import biblioteca.connection.ConnectionDB;
import biblioteca.view.VistaEjemplar;
import biblioteca.view.VistaLibro;
import biblioteca.view.VistaPrestamo;
import biblioteca.view.VistaSocio;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            ConnectionDB.conectar().close();
            System.out.println("Conexión exitosa a la base de datos.");
        } catch (SQLException e) {
            System.out.println("No se puede continuar sin conexión a la base de datos: " + e.getMessage());
            return;
        }

        VistaLibro vistaLibro = new VistaLibro();
        VistaSocio vistaSocio = new VistaSocio();
        VistaEjemplar vistaEjemplar = new VistaEjemplar();
        VistaPrestamo vistaPrestamo = new VistaPrestamo();

        int opcion;

        do {
            System.out.println("\n====================================");
            System.out.println("       SISTEMA DE BIBLIOTECA");
            System.out.println("====================================\n");
            System.out.println("1. Gestionar libros");
            System.out.println("2. Gestionar socios");
            System.out.println("3. Gestionar ejemplares");
            System.out.println("4. Gestionar préstamos");
            System.out.println("0. Salir");
            System.out.print("\nSeleccione una opción: ");
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    vistaLibro.menu(sc);
                    break;
                case 2:
                    vistaSocio.menu(sc);
                    break;
                case 3:
                    vistaEjemplar.menu(sc);
                    break;
                case 4:
                    vistaPrestamo.menu(sc);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    public static String leerTexto(Scanner sc, String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isBlank()) {
                System.out.println("El dato no puede estar vacío.");
            }
        } while (texto.isBlank());

        return texto;
    }

    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            String texto = leerTexto(sc, mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número.");
            }
        }
    }

    public static LocalDate leerFecha(Scanner sc, String mensaje) {
        while (true) {
            String texto = leerTexto(sc, mensaje);
            try {
                return LocalDate.parse(texto);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha inválida. Use el formato aaaa-mm-dd.");
            }
        }
    }

    public static int leerOpcion(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

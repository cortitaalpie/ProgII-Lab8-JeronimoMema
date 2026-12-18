package biblioteca.dao;

import biblioteca.connection.ConnectionDB;
import biblioteca.controller.ControllerEjemplar;
import biblioteca.controller.ControllerLibro;
import biblioteca.idao.IPrestamoDao;
import biblioteca.model.Ejemplar;
import biblioteca.model.Prestamo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDaoImpl implements IPrestamoDao {

    @Override
    public boolean registrar(Prestamo prestamo) {
        boolean registrar = false;

        String sqlPrestamo = "INSERT INTO PRESTAMO (id_socio, ISBN, nro_ejemplar, fecha_prestamo, fecha_devolucion_prevista) VALUES (?, ?, ?, ?, ?)";
        String sqlEjemplar = "UPDATE EJEMPLAR SET estado = ? WHERE ISBN = ? AND nro_ejemplar = ?";

        try (Connection conexion = ConnectionDB.conectar()) {

            // transacción: el INSERT y el UPDATE se guardan juntos o no se guarda ninguno
            conexion.setAutoCommit(false);

            try (PreparedStatement insertarPrestamo = conexion.prepareStatement(sqlPrestamo);
                 PreparedStatement actualizarEjemplar = conexion.prepareStatement(sqlEjemplar)) {

                insertarPrestamo.setInt(1, prestamo.getIdSocio());
                insertarPrestamo.setString(2, prestamo.getIsbn());
                insertarPrestamo.setInt(3, prestamo.getNroEjemplar());
                insertarPrestamo.setDate(4, Date.valueOf(prestamo.getFechaPrestamo()));
                insertarPrestamo.setDate(5, Date.valueOf(prestamo.getFechaDevolucionPrevista()));
                int filasPrestamo = insertarPrestamo.executeUpdate();

                actualizarEjemplar.setString(1, Ejemplar.PRESTADO);
                actualizarEjemplar.setString(2, prestamo.getIsbn());
                actualizarEjemplar.setInt(3, prestamo.getNroEjemplar());
                int filasEjemplar = actualizarEjemplar.executeUpdate();

                if (filasPrestamo == 1 && filasEjemplar == 1) {
                    conexion.commit();
                    registrar = true;
                } else {
                    conexion.rollback();
                }
            } catch (SQLException e) {
                conexion.rollback();
                System.out.println("Error al registrar el préstamo. No se guardó ningún cambio: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar el préstamo: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public boolean registrarDevolucion(Prestamo prestamo) {

        boolean registrar = false;

        LocalDate hoy = LocalDate.now();

        String sqlPrestamo = "UPDATE PRESTAMO SET fecha_devolucion_real = ? WHERE id_prestamo = ?";
        String sqlEjemplar = "UPDATE EJEMPLAR SET estado = ? WHERE ISBN = ? AND nro_ejemplar = ?";

        // transacción: la fecha de devolución y el cambio de estado se guardan juntos o no se guarda ninguno
        try (Connection conexion = ConnectionDB.conectar();) {
            try (PreparedStatement actualizarPrestamo = conexion.prepareStatement(sqlPrestamo);
                 PreparedStatement actualizarEjemplar = conexion.prepareStatement(sqlEjemplar);) {

                conexion.setAutoCommit(false);

                actualizarPrestamo.setDate(1, Date.valueOf(hoy));
                actualizarPrestamo.setInt(2, prestamo.getIdPrestamo());

                int filasPrestamo = actualizarPrestamo.executeUpdate();

                actualizarEjemplar.setString(1, Ejemplar.DISPONIBLE);
                actualizarEjemplar.setString(2, prestamo.getIsbn());
                actualizarEjemplar.setInt(3, prestamo.getNroEjemplar());
                int filasEjemplar = actualizarEjemplar.executeUpdate();

                if (filasPrestamo == 1 && filasEjemplar == 1) {
                    conexion.commit();
                    registrar = true;
                } else {
                    conexion.rollback();
                }
            } catch (SQLException e) {
                conexion.rollback();
                System.out.println("Error al registrar la devolución. No se guardó ningún cambio: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar la devolución: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public List<Prestamo> obtener() {

        List<Prestamo> listaPrestamos = new ArrayList<Prestamo>();

        String sql = "SELECT * FROM PRESTAMO ORDER BY id_prestamo";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {

            ResultSet resultados = instruccion.executeQuery();

            while (resultados.next()) {
                listaPrestamos.add(crearPrestamo(resultados));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los préstamos: " + e.getMessage());
        }
        return listaPrestamos;
    }

    @Override
    public Prestamo buscarPorId(int idPrestamo) {

        String sql = "SELECT * FROM PRESTAMO WHERE id_prestamo = ?";

        try (Connection conexion = ConnectionDB.conectar()) {
            try (PreparedStatement instruccion = conexion.prepareStatement(sql)) {
                instruccion.setInt(1, idPrestamo);

                try (ResultSet conjuntoResultados = instruccion.executeQuery()) {
                    if (conjuntoResultados.next()) {
                        Prestamo nuevoPrestamo = crearPrestamo(conjuntoResultados);
                        return nuevoPrestamo;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar prestamo " + e.getMessage());
        }
        return null;
    }

    private Prestamo crearPrestamo(ResultSet conjuntoResultados) throws SQLException {
        Date fechaReal = conjuntoResultados.getDate("fecha_devolucion_real");
        LocalDate fechaDevolucionReal = null;
        if (fechaReal != null) {
            fechaDevolucionReal = fechaReal.toLocalDate();
        }

        return new Prestamo(conjuntoResultados.getInt("id_prestamo"),
                conjuntoResultados.getInt("id_socio"),
                conjuntoResultados.getString("ISBN"),
                conjuntoResultados.getInt("nro_ejemplar"),
                conjuntoResultados.getDate("fecha_prestamo").toLocalDate(),
                conjuntoResultados.getDate("fecha_devolucion_prevista").toLocalDate(),
                fechaDevolucionReal);
    }
}

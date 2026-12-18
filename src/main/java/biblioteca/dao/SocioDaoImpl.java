package biblioteca.dao;

import biblioteca.connection.ConnectionDB;
import biblioteca.idao.ISocioDao;
import biblioteca.model.Socio;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocioDaoImpl implements ISocioDao {


    @Override
    public boolean agregar(Socio socio) {

        boolean registrar = false;

        String sql = "INSERT INTO SOCIO (nombre, DNI, telefono, fecha_alta) VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, socio.getNombre());
            instruccion.setString(2, socio.getDni());
            instruccion.setString(3, socio.getTelefono());
            instruccion.setDate(4, Date.valueOf(socio.getFechaAlta()));

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al agregar el socio: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public List<Socio> obtener() {

        List<Socio> listaSocios = new ArrayList<Socio>();

        String sql = "SELECT * FROM SOCIO ORDER BY id_socio";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {

            ResultSet resultados = instruccion.executeQuery();

            while (resultados.next()) {
                listaSocios.add(crearSocio(resultados));
            }

            return listaSocios;

        } catch (SQLException e) {
            System.out.println("Error al listar los socios: " + e.getMessage());
            return listaSocios;
        }
    }

    @Override
    public boolean modificar(Socio socio) {

        boolean registrar = false;

        String sql = "UPDATE SOCIO SET nombre = ?, telefono = ? WHERE id_socio = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, socio.getNombre());
            instruccion.setString(2, socio.getTelefono());
            instruccion.setInt(3, socio.getIdSocio());

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar el socio: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public boolean eliminar(Socio socio) {

        boolean registrar = false;

        String sql = "DELETE FROM SOCIO WHERE id_socio = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setInt(1, socio.getIdSocio());

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar el socio: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public Socio buscarPorDni(String dni) {

        Socio socio = null;

        String sql = "SELECT * FROM SOCIO WHERE DNI = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, dni);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                socio = crearSocio(resultados);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar el socio: " + e.getMessage());
        }
        return socio;
    }

    @Override
    public Socio buscarPorId(int idSocio) {

        Socio socio = null;

        String sql = "SELECT * FROM SOCIO WHERE id_socio = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setInt(1, idSocio);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                socio = crearSocio(resultados);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar el socio: " + e.getMessage());
        }
        return socio;
    }

    @Override
    public int contarPrestamos(int idSocio) {

        int cantidad = -1;

        String sql = "SELECT COUNT(*) FROM PRESTAMO WHERE id_socio = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setInt(1, idSocio);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                cantidad = resultados.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error al contar los préstamos del socio: " + e.getMessage());
        }
        return cantidad;
    }

    private Socio crearSocio(ResultSet conjuntoResultados) throws SQLException {
        return new Socio(conjuntoResultados.getInt("id_socio"),
                conjuntoResultados.getString("nombre"),
                conjuntoResultados.getString("DNI"),
                conjuntoResultados.getString("telefono"),
                conjuntoResultados.getDate("fecha_alta").toLocalDate());
    }
}

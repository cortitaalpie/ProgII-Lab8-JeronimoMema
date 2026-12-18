package biblioteca.dao;

import biblioteca.connection.ConnectionDB;
import biblioteca.idao.ILibroDao;
import biblioteca.model.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDaoImpl implements ILibroDao {

    @Override
    public boolean agregar(Libro libro) {

        boolean registrar = false;

        String sql = "INSERT INTO LIBRO (ISBN, titulo, autor, editorial, anio_publicacion) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, libro.getIsbn());
            instruccion.setString(2, libro.getTitulo());
            instruccion.setString(3, libro.getAutor());
            instruccion.setString(4, libro.getEditorial());
            instruccion.setInt(5, libro.getAnioPublicacion());

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al agregar el libro: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public List<Libro> obtener() {

        List<Libro> listaLibros = new ArrayList<Libro>();

        String sql = "SELECT * FROM LIBRO ORDER BY titulo";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {

            ResultSet resultados = instruccion.executeQuery();

            while (resultados.next()) {
                listaLibros.add(crearLibro(resultados));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los libros: " + e.getMessage());
        }
        return listaLibros;
    }

    @Override
    public boolean modificar(Libro libro) {

        boolean registrar = false;

        String sql = "UPDATE LIBRO SET titulo = ?, autor = ?, editorial = ?, anio_publicacion = ? WHERE ISBN = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, libro.getTitulo());
            instruccion.setString(2, libro.getAutor());
            instruccion.setString(3, libro.getEditorial());
            instruccion.setInt(4, libro.getAnioPublicacion());
            instruccion.setString(5, libro.getIsbn());

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar el libro: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public boolean eliminar(Libro libro) {

        boolean registrar = false;

        String sql = "DELETE FROM LIBRO WHERE ISBN = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, libro.getIsbn());

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar el libro: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public Libro buscarPorIsbn(String isbn) {

        Libro libro = null;

        String sql = "SELECT * FROM LIBRO WHERE ISBN = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, isbn);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                libro = crearLibro(resultados);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar el libro: " + e.getMessage());
        }
        return libro;
    }

    @Override
    public int contarPrestamos(String isbn) {

        int cantidad = -1;

        String sql = "SELECT COUNT(*) FROM PRESTAMO WHERE ISBN = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, isbn);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                cantidad = resultados.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error al contar los préstamos del libro: " + e.getMessage());
        }
        return cantidad;
    }

    @Override
    public int contarEjemplares(String isbn) {

        int cantidad = -1;

        String sql = "SELECT COUNT(*) FROM EJEMPLAR WHERE ISBN = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, isbn);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                cantidad = resultados.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error al contar los ejemplares del libro: " + e.getMessage());
        }
        return cantidad;
    }

    private Libro crearLibro(ResultSet conjuntoResultados) throws SQLException {
        return new Libro(conjuntoResultados.getString("ISBN"),
                conjuntoResultados.getString("titulo"),
                conjuntoResultados.getString("autor"),
                conjuntoResultados.getString("editorial"),
                conjuntoResultados.getInt("anio_publicacion"));
    }
}

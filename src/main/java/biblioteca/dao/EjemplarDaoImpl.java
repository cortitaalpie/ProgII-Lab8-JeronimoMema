package biblioteca.dao;

import biblioteca.connection.ConnectionDB;
import biblioteca.idao.IEjemplarDao;
import biblioteca.model.Ejemplar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EjemplarDaoImpl implements IEjemplarDao {

    @Override
    public boolean agregar(Ejemplar ejemplar) {
        boolean registrar = false;

        String sql = "INSERT INTO EJEMPLAR (ISBN, nro_ejemplar, estado) VALUES (?, ?, ?)";

        try(Connection conexion = ConnectionDB.conectar();
            PreparedStatement instruccion = conexion.prepareStatement(sql) ){
            instruccion.setString(1, ejemplar.getIsbn());
            instruccion.setInt(2, ejemplar.getNroEjemplar());
            instruccion.setString(3, ejemplar.getEstado());

            int resultado = instruccion.executeUpdate();

            if (resultado == 1) {
                registrar = true;
            }

        }catch (SQLException e){
            System.out.println("Error al agregar el ejemplar: " + e.getMessage());
        }
        return registrar;
    }

    @Override
    public List<Ejemplar> obtenerPorLibro(String isbn) {

        List<Ejemplar> listaEjemplares = new ArrayList<Ejemplar>();

        String sql = "SELECT * FROM EJEMPLAR WHERE ISBN = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, isbn);

            ResultSet resultados = instruccion.executeQuery();

            while (resultados.next()) {
                listaEjemplares.add(crearEjemplar(resultados));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los ejemplares: " + e.getMessage());
        }
        return listaEjemplares;
    }

    @Override
    public boolean modificar(Ejemplar ejemplar) {
        boolean modificado = false;

        String sql = "UPDATE EJEMPLAR SET estado = ? WHERE ISBN = ? AND nro_ejemplar = ?";

        try(Connection conexion = ConnectionDB.conectar();
            PreparedStatement instruccion = conexion.prepareStatement(sql)){

                instruccion.setString(1, ejemplar.getEstado());
                instruccion.setString(2, ejemplar.getIsbn());
                instruccion.setInt(3, ejemplar.getNroEjemplar());

                int resultado = instruccion.executeUpdate();
                if (resultado == 1) {
                    modificado = true;
                }
        } catch (SQLException e) {
            System.out.println("Error al modificar el estado: " + e.getMessage());
        }
        return modificado;
    }

    @Override
    public Ejemplar buscar(String isbn, int nroEjemplar) {

        Ejemplar ejemplar = null;

        String sql = "SELECT * FROM EJEMPLAR WHERE ISBN = ? AND nro_ejemplar = ?";

        try (Connection conexion = ConnectionDB.conectar();
             PreparedStatement instruccion = conexion.prepareStatement(sql)) {
            instruccion.setString(1, isbn);
            instruccion.setInt(2, nroEjemplar);

            ResultSet resultados = instruccion.executeQuery();

            if (resultados.next()) {
                ejemplar = crearEjemplar(resultados);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar el ejemplar: " + e.getMessage());
        }
        return ejemplar;
    }

    private Ejemplar crearEjemplar(ResultSet conjuntoResultados) throws SQLException {
        return new Ejemplar(conjuntoResultados.getString("ISBN"),
                conjuntoResultados.getInt("nro_ejemplar"),
                conjuntoResultados.getString("estado"));
    }
}

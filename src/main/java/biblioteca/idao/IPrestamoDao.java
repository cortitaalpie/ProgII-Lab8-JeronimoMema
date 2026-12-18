package biblioteca.idao;

import biblioteca.model.Prestamo;
import java.util.List;

public interface IPrestamoDao {

    public boolean registrar(Prestamo prestamo);

    public boolean registrarDevolucion(Prestamo prestamo);

    public List<Prestamo> obtener();

    public Prestamo buscarPorId(int idPrestamo);
}

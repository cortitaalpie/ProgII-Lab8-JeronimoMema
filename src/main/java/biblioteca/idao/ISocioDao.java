package biblioteca.idao;

import java.util.List;
import biblioteca.model.Socio;

public interface ISocioDao {

    public boolean agregar(Socio socio);

    public List<Socio> obtener();

    public boolean modificar(Socio socio);

    public boolean eliminar(Socio socio);

    public Socio buscarPorDni(String dni);

    public Socio buscarPorId(int idSocio);

    public int contarPrestamos(int idSocio);
}

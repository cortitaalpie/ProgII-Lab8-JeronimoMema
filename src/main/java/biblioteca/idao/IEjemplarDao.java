package biblioteca.idao;

import biblioteca.model.Ejemplar;
import java.util.List;

public interface IEjemplarDao {

    public boolean agregar(Ejemplar ejemplar);

    public List<Ejemplar> obtenerPorLibro(String isbn);

    public boolean modificar(Ejemplar ejemplar);

    public Ejemplar buscar(String isbn, int nroEjemplar);
}

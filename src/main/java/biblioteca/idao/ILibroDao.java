package biblioteca.idao;

import biblioteca.model.Libro;
import java.util.List;

public interface ILibroDao {

    public boolean agregar(Libro libro);

    public List<Libro> obtener();

    public boolean modificar(Libro libro);

    public boolean eliminar(Libro libro);

    public Libro buscarPorIsbn(String isbn);

    public int contarPrestamos(String isbn);

    public int contarEjemplares(String isbn);
}

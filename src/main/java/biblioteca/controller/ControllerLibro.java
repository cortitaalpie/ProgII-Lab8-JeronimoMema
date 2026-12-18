package biblioteca.controller;

import biblioteca.dao.LibroDaoImpl;
import biblioteca.idao.ILibroDao;
import biblioteca.model.Libro;
import java.util.List;

public class ControllerLibro {

    public boolean agregar(Libro libro) {
        ILibroDao dao = new LibroDaoImpl();
        return dao.agregar(libro);
    }

    public List<Libro> obtener() {
        ILibroDao dao = new LibroDaoImpl();
        return dao.obtener();
    }

    public boolean modificar(Libro libro) {
        ILibroDao dao = new LibroDaoImpl();
        return dao.modificar(libro);
    }

    public boolean eliminar(Libro libro) {
        ILibroDao dao = new LibroDaoImpl();
        return dao.eliminar(libro);
    }

    public Libro buscarPorIsbn(String isbn) {
        ILibroDao dao = new LibroDaoImpl();
        return dao.buscarPorIsbn(isbn);
    }

    public int contarPrestamos(String isbn) {
        ILibroDao dao = new LibroDaoImpl();
        return dao.contarPrestamos(isbn);
    }

    public int contarEjemplares(String isbn) {
        ILibroDao dao = new LibroDaoImpl();
        return dao.contarEjemplares(isbn);
    }
}

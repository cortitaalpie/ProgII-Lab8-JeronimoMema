package biblioteca.controller;

import biblioteca.dao.EjemplarDaoImpl;
import biblioteca.idao.IEjemplarDao;
import biblioteca.model.Ejemplar;
import java.util.List;

public class ControllerEjemplar {

    public boolean agregar(Ejemplar ejemplar) {
        IEjemplarDao dao = new EjemplarDaoImpl();
        return dao.agregar(ejemplar);
    }

    public List<Ejemplar> obtenerPorLibro(String isbn) {
        IEjemplarDao dao = new EjemplarDaoImpl();
        return dao.obtenerPorLibro(isbn);
    }

    public boolean modificar(Ejemplar ejemplar) {
        IEjemplarDao dao = new EjemplarDaoImpl();
        return dao.modificar(ejemplar);
    }

    public Ejemplar buscar(String isbn, int nroEjemplar) {
        IEjemplarDao dao = new EjemplarDaoImpl();
        return dao.buscar(isbn, nroEjemplar);
    }
}

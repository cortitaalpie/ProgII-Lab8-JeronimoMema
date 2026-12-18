package biblioteca.controller;

import biblioteca.dao.SocioDaoImpl;
import biblioteca.idao.ISocioDao;
import biblioteca.model.Socio;
import java.util.List;

public class ControllerSocio {

    public boolean agregar(Socio socio) {
        ISocioDao dao = new SocioDaoImpl();
        return dao.agregar(socio);
    }

    public List<Socio> obtener() {
        ISocioDao dao = new SocioDaoImpl();
        return dao.obtener();
    }

    public boolean modificar(Socio socio) {
        ISocioDao dao = new SocioDaoImpl();
        return dao.modificar(socio);
    }

    public boolean eliminar(Socio socio) {
        ISocioDao dao = new SocioDaoImpl();
        return dao.eliminar(socio);
    }

    public Socio buscarPorDni(String dni) {
        ISocioDao dao = new SocioDaoImpl();
        return dao.buscarPorDni(dni);
    }

    public Socio buscarPorId(int idSocio) {
        ISocioDao dao = new SocioDaoImpl();
        return dao.buscarPorId(idSocio);
    }

    public int contarPrestamos(int idSocio) {
        ISocioDao dao = new SocioDaoImpl();
        return dao.contarPrestamos(idSocio);
    }
}

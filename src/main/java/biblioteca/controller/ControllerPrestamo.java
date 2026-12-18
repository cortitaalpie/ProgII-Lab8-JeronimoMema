package biblioteca.controller;

import biblioteca.dao.PrestamoDaoImpl;
import biblioteca.idao.IPrestamoDao;
import biblioteca.model.Prestamo;
import java.util.List;

public class ControllerPrestamo {

    public boolean registrar(Prestamo prestamo) {
        IPrestamoDao dao = new PrestamoDaoImpl();
        return dao.registrar(prestamo);
    }

    public List<Prestamo> obtener() {
        IPrestamoDao dao = new PrestamoDaoImpl();
        return dao.obtener();
    }

    public Prestamo buscarPorId(int id){
        IPrestamoDao dao = new PrestamoDaoImpl();
        return dao.buscarPorId(id);
    }

    public boolean registrarDevolucion(Prestamo prestamo) {
        IPrestamoDao dao = new PrestamoDaoImpl();
        return dao.registrarDevolucion(prestamo);
    }
}

package donlalo.service;

import donlalo.dao.VentaDAO;
import donlalo.modelo.Venta;
import java.util.ArrayList;
import java.util.List;

public class VentaDAOFalso implements VentaDAO {

    public final List<Venta> ventas = new ArrayList<>();

    @Override
    public void guardar(Venta venta) {
        ventas.add(venta);
    }
}

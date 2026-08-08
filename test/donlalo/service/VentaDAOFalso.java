package donlalo.service;

import donlalo.dao.VentaDAO;
import donlalo.modelo.Venta;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VentaDAOFalso implements VentaDAO {

    public final List<Venta> ventas = new ArrayList<>();

    @Override
    public void guardar(Venta venta) {
        ventas.add(venta);
    }

    @Override
    public List<Venta> listarPorRango(LocalDate desde, LocalDate hasta) {
        List<Venta> resultado = new ArrayList<>();
        for (Venta v : ventas) {
            if (!v.getFecha().isBefore(desde) && !v.getFecha().isAfter(hasta)) {
                resultado.add(v);
            }
        }
        return resultado;
    }
}

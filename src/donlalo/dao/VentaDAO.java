package donlalo.dao;

import donlalo.modelo.Venta;
import java.time.LocalDate;
import java.util.List;

public interface VentaDAO {
    void guardar(Venta venta);
    List<Venta> listarPorRango(LocalDate desde, LocalDate hasta);
}

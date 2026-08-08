package donlalo.dao;

import donlalo.modelo.MovimientoInventario;
import java.util.List;

public interface InventarioDAO {
    void registrarMovimiento(MovimientoInventario movimiento);
    List<MovimientoInventario> listarPorProducto(int productoId);
}

package donlalo.service;

import donlalo.dao.InventarioDAO;
import donlalo.modelo.MovimientoInventario;
import java.util.ArrayList;
import java.util.List;

public class InventarioDAOFalso implements InventarioDAO {

    public final List<MovimientoInventario> movimientos = new ArrayList<>();

    @Override
    public void registrarMovimiento(MovimientoInventario movimiento) {
        movimientos.add(movimiento);
    }

    @Override
    public List<MovimientoInventario> listarPorProducto(int productoId) {
        List<MovimientoInventario> resultado = new ArrayList<>();
        for (MovimientoInventario m : movimientos) {
            if (m.getProductoId() == productoId) {
                resultado.add(m);
            }
        }
        return resultado;
    }
}

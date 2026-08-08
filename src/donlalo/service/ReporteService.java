package donlalo.service;

import donlalo.dao.ProductoDAO;
import donlalo.dao.VentaDAO;
import donlalo.modelo.FilaReporteVenta;
import donlalo.modelo.Producto;
import donlalo.modelo.Venta;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Arma el reporte de ventas: junta cada Venta con el nombre de su
 * producto (VentaDAO solo guarda el id del producto, no el nombre).
 */
public class ReporteService {

    private final VentaDAO ventaDAO;
    private final ProductoDAO productoDAO;

    public ReporteService(VentaDAO ventaDAO, ProductoDAO productoDAO) {
        this.ventaDAO = ventaDAO;
        this.productoDAO = productoDAO;
    }

    public List<FilaReporteVenta> listarVentas(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null) {
            throw new IllegalArgumentException("Selecciona ambas fechas");
        }
        if (desde.isAfter(hasta)) {
            throw new IllegalArgumentException("La fecha \"desde\" no puede ser posterior a \"hasta\"");
        }

        List<FilaReporteVenta> filas = new ArrayList<>();
        for (Venta venta : ventaDAO.listarPorRango(desde, hasta)) {
            Producto producto = productoDAO.buscarPorId(venta.getProductoId());
            String nombreProducto = producto != null ? producto.getNombre() : "(producto eliminado)";
            filas.add(new FilaReporteVenta(
                    venta.getCliente(),
                    venta.getFecha().toString(),
                    nombreProducto,
                    venta.getCantidad(),
                    venta.getTotal()));
        }
        return filas;
    }

    public double calcularTotalGeneral(List<FilaReporteVenta> filas) {
        double total = 0;
        for (FilaReporteVenta fila : filas) {
            total += fila.getTotal();
        }
        return total;
    }
}

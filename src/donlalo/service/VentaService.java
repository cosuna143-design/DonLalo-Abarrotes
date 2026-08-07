package donlalo.service;

import donlalo.dao.ProductoDAO;
import donlalo.dao.VentaDAO;
import donlalo.modelo.Producto;
import donlalo.modelo.Venta;
import java.time.LocalDate;
import java.util.List;

/**
 * Reglas de negocio de Venta. Coordina ProductoDAO (para leer precio y
 * stock) y VentaDAO (para registrar la venta) — es la clase donde vive
 * la regla "no se puede vender más de lo que hay en stock".
 */
public class VentaService {

    private final VentaDAO ventaDAO;
    private final ProductoDAO productoDAO;

    public VentaService(VentaDAO ventaDAO, ProductoDAO productoDAO) {
        this.ventaDAO = ventaDAO;
        this.productoDAO = productoDAO;
    }

    /** Busca el producto por nombre exacto entre los resultados de búsqueda. */
    public Producto buscarProductoPorNombre(String nombreProducto) {
        List<Producto> encontrados = productoDAO.buscarPorNombre(nombreProducto);
        return encontrados.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombreProducto))
                .findFirst()
                .orElse(null);
    }

    public double calcularTotal(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("Selecciona un producto válido");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException("No hay suficiente stock (disponible: " + producto.getStock() + ")");
        }
        return producto.getPrecio() * cantidad;
    }

    public void registrarVenta(String cliente, Producto producto, int cantidad) {
        double total = calcularTotal(producto, cantidad);
        Venta venta = new Venta(cliente, LocalDate.now(), producto.getId(), cantidad, total);
        ventaDAO.guardar(venta);
        productoDAO.actualizarStock(producto.getId(), producto.getStock() - cantidad);
    }
}

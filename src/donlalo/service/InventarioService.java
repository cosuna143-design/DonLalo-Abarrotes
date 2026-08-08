package donlalo.service;

import donlalo.dao.InventarioDAO;
import donlalo.dao.ProductoDAO;
import donlalo.modelo.MovimientoInventario;
import donlalo.modelo.Producto;
import java.util.List;

/**
 * Reglas de negocio del inventario: registra un movimiento (entrada o
 * salida) y actualiza el stock del producto correspondiente. Coordina
 * InventarioDAO y ProductoDAO, igual que VentaService coordina VentaDAO
 * y ProductoDAO.
 */
public class InventarioService {

    private final InventarioDAO inventarioDAO;
    private final ProductoDAO productoDAO;

    public InventarioService(InventarioDAO inventarioDAO, ProductoDAO productoDAO) {
        this.inventarioDAO = inventarioDAO;
        this.productoDAO = productoDAO;
    }

    public void registrarMovimiento(String nombreProducto, String tipo, int cantidad, String motivo) {
        if (!"entrada".equalsIgnoreCase(tipo) && !"salida".equalsIgnoreCase(tipo)) {
            throw new IllegalArgumentException("El tipo debe ser \"entrada\" o \"salida\"");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }

        Producto producto = buscarProductoExacto(nombreProducto);
        if (producto == null) {
            throw new IllegalArgumentException("No se encontró el producto \"" + nombreProducto + "\"");
        }

        int nuevoStock = "entrada".equalsIgnoreCase(tipo)
                ? producto.getStock() + cantidad
                : producto.getStock() - cantidad;

        if (nuevoStock < 0) {
            throw new IllegalArgumentException("No hay suficiente stock (disponible: " + producto.getStock() + ")");
        }

        inventarioDAO.registrarMovimiento(new MovimientoInventario(producto.getId(), tipo.toLowerCase(), cantidad, motivo));
        productoDAO.actualizarStock(producto.getId(), nuevoStock);
    }

    public List<MovimientoInventario> listarMovimientos(String nombreProducto) {
        Producto producto = buscarProductoExacto(nombreProducto);
        if (producto == null) {
            throw new IllegalArgumentException("No se encontró el producto \"" + nombreProducto + "\"");
        }
        return inventarioDAO.listarPorProducto(producto.getId());
    }

    private Producto buscarProductoExacto(String nombreProducto) {
        if (nombreProducto == null || nombreProducto.isBlank()) {
            throw new IllegalArgumentException("Escribe el nombre del producto");
        }
        List<Producto> encontrados = productoDAO.buscarPorNombre(nombreProducto);
        return encontrados.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombreProducto))
                .findFirst()
                .orElse(null);
    }
}

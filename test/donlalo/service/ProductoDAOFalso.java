package donlalo.service;

import donlalo.dao.ProductoDAO;
import donlalo.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación falsa de ProductoDAO usada solo en pruebas.
 * Guarda los datos en una lista en memoria en vez de una base de datos real.
 * Esto es posible gracias a que ProductoService depende de la interfaz
 * ProductoDAO y no de ProductoDAOImpl (Dependency Inversion).
 */
public class ProductoDAOFalso implements ProductoDAO {

    public final List<Producto> productos = new ArrayList<>();
    private int siguienteId = 1;

    @Override
    public void guardar(Producto producto) {
        producto.setId(siguienteId++);
        productos.add(producto);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    @Override
    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void eliminarPorNombre(String nombre) {
        productos.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
    }

    @Override
    public void actualizarStock(int productoId, int nuevoStock) {
        for (Producto p : productos) {
            if (p.getId() == productoId) {
                p.setStock(nuevoStock);
            }
        }
    }
}

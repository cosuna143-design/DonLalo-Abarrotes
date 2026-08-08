package donlalo.dao;

import donlalo.modelo.Producto;
import java.util.List;

/**
 * Define las operaciones de acceso a datos para Producto.
 * El resto de la app depende de esta interfaz, no de la implementación
 * concreta (ProductoDAOImpl) — así se puede cambiar de base de datos,
 * o usar un DAO falso en las pruebas unitarias, sin tocar el Service.
 */
public interface ProductoDAO {
    void guardar(Producto producto);
    List<Producto> buscarPorNombre(String nombre);
    Producto buscarPorId(int id);
    void eliminarPorNombre(String nombre);
    void actualizarStock(int productoId, int nuevoStock);
}

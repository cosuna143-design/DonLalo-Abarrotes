package donlalo.service;

import donlalo.dao.ProductoDAO;
import donlalo.modelo.Producto;
import java.util.List;

/**
 * Reglas de negocio de Producto. Recibe el DAO por el constructor
 * (inyección de dependencias) en vez de crearlo él mismo: así, en las
 * pruebas unitarias se le puede pasar un DAO falso sin tocar una BD real.
 */
public class ProductoService {

    private final ProductoDAO productoDAO;

    public ProductoService(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }

    public void guardar(String nombre, String tamaño, double precio, int stock, int idVendedor) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        productoDAO.guardar(new Producto(nombre, tamaño, precio, stock, idVendedor));
    }

    public List<Producto> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Escribe un nombre para buscar");
        }
        return productoDAO.buscarPorNombre(nombre);
    }

    public void eliminarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Escribe un nombre para eliminar");
        }
        productoDAO.eliminarPorNombre(nombre);
    }
}

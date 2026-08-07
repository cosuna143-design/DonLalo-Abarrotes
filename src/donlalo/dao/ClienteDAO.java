package donlalo.dao;

import donlalo.modelo.Cliente;
import java.util.List;

public interface ClienteDAO {
    void guardar(Cliente cliente);
    List<Cliente> buscarPorNombre(String nombre);
    void eliminarPorNombre(String nombre);
}

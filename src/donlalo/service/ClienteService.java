package donlalo.service;

import donlalo.dao.ClienteDAO;
import donlalo.modelo.Cliente;
import java.util.List;

public class ClienteService {

    private final ClienteDAO clienteDAO;

    public ClienteService(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public void guardar(String nombre, String telefono, String correo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }
        clienteDAO.guardar(new Cliente(nombre, telefono, correo));
    }

    public List<Cliente> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Escribe un nombre para buscar");
        }
        return clienteDAO.buscarPorNombre(nombre);
    }

    public void eliminarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Escribe un nombre para eliminar");
        }
        clienteDAO.eliminarPorNombre(nombre);
    }
}

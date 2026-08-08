package donlalo.service;

import donlalo.modelo.Producto;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class InventarioServiceTest {

    private ProductoDAOFalso productoDAOFalso;
    private InventarioDAOFalso inventarioDAOFalso;
    private InventarioService service;
    private Producto leche;

    @Before
    public void setUp() {
        productoDAOFalso = new ProductoDAOFalso();
        inventarioDAOFalso = new InventarioDAOFalso();
        service = new InventarioService(inventarioDAOFalso, productoDAOFalso);

        leche = new Producto("Leche", "1L", 25.0, 50, 1);
        leche.setId(1);
        productoDAOFalso.productos.add(leche);
    }

    @Test
    public void registrarEntradaAumentaElStock() {
        service.registrarMovimiento("Leche", "entrada", 10, "Compra a proveedor");

        assertEquals(60, leche.getStock());
        assertEquals(1, inventarioDAOFalso.movimientos.size());
    }

    @Test
    public void registrarSalidaDisminuyeElStock() {
        service.registrarMovimiento("Leche", "salida", 10, "Merma");

        assertEquals(40, leche.getStock());
    }

    @Test(expected = IllegalArgumentException.class)
    public void salidaMayorAlStockLanzaExcepcion() {
        service.registrarMovimiento("Leche", "salida", 999, "Merma");
    }

    @Test(expected = IllegalArgumentException.class)
    public void tipoInvalidoLanzaExcepcion() {
        service.registrarMovimiento("Leche", "otra-cosa", 5, "Prueba");
    }

    @Test(expected = IllegalArgumentException.class)
    public void productoInexistenteLanzaExcepcion() {
        service.registrarMovimiento("ProductoQueNoExiste", "entrada", 5, "Prueba");
    }

    @Test
    public void listarMovimientosDevuelveSoloLosDeEseProducto() {
        service.registrarMovimiento("Leche", "entrada", 10, "Compra");
        service.registrarMovimiento("Leche", "salida", 3, "Venta manual");

        List<donlalo.modelo.MovimientoInventario> movimientos = service.listarMovimientos("Leche");

        assertEquals(2, movimientos.size());
    }
}

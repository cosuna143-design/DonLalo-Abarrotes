package donlalo.service;

import donlalo.modelo.Producto;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class VentaServiceTest {

    private ProductoDAOFalso productoDAOFalso;
    private VentaDAOFalso ventaDAOFalso;
    private VentaService service;
    private Producto leche;

    @Before
    public void setUp() {
        productoDAOFalso = new ProductoDAOFalso();
        ventaDAOFalso = new VentaDAOFalso();
        service = new VentaService(ventaDAOFalso, productoDAOFalso);

        leche = new Producto("Leche", "1L", 25.0, 50, 1);
        leche.setId(1);
        productoDAOFalso.productos.add(leche);
    }

    @Test
    public void calcularTotalMultiplicaPrecioPorCantidad() {
        double total = service.calcularTotal(leche, 3);

        assertEquals(75.0, total, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularTotalConCantidadMayorAlStockLanzaExcepcion() {
        service.calcularTotal(leche, 100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularTotalConCantidadCeroLanzaExcepcion() {
        service.calcularTotal(leche, 0);
    }

    @Test
    public void registrarVentaGuardaLaVentaYDescuentaElStock() {
        service.registrarVenta("Juan Pérez", leche, 5);

        assertEquals(1, ventaDAOFalso.ventas.size());
        assertEquals(45, leche.getStock());
    }
}

package donlalo.service;

import donlalo.modelo.FilaReporteVenta;
import donlalo.modelo.Producto;
import donlalo.modelo.Venta;
import java.time.LocalDate;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ReporteServiceTest {

    private ProductoDAOFalso productoDAOFalso;
    private VentaDAOFalso ventaDAOFalso;
    private ReporteService service;

    @Before
    public void setUp() {
        productoDAOFalso = new ProductoDAOFalso();
        ventaDAOFalso = new VentaDAOFalso();
        service = new ReporteService(ventaDAOFalso, productoDAOFalso);

        Producto leche = new Producto("Leche", "1L", 25.0, 50, 1);
        leche.setId(1);
        productoDAOFalso.productos.add(leche);

        ventaDAOFalso.ventas.add(new Venta("Juan Pérez", LocalDate.of(2026, 8, 1), 1, 2, 50.0));
        ventaDAOFalso.ventas.add(new Venta("Ana Torres", LocalDate.of(2026, 8, 5), 1, 1, 25.0));
        ventaDAOFalso.ventas.add(new Venta("Ana Torres", LocalDate.of(2026, 9, 1), 1, 1, 25.0)); // fuera de rango
    }

    @Test
    public void listarVentasSoloIncluyeElRangoDeFechas() {
        List<FilaReporteVenta> filas = service.listarVentas(LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 31));

        assertEquals(2, filas.size());
        assertEquals("Leche", filas.get(0).getNombreProducto());
    }

    @Test
    public void calcularTotalGeneralSumaTodasLasFilas() {
        List<FilaReporteVenta> filas = service.listarVentas(LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 31));

        assertEquals(75.0, service.calcularTotalGeneral(filas), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void desdeMayorQueHastaLanzaExcepcion() {
        service.listarVentas(LocalDate.of(2026, 8, 31), LocalDate.of(2026, 8, 1));
    }
}

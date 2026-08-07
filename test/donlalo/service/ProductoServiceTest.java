package donlalo.service;

import donlalo.modelo.Producto;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoServiceTest {

    private ProductoDAOFalso daoFalso;
    private ProductoService service;

    @Before
    public void setUp() {
        daoFalso = new ProductoDAOFalso();
        service = new ProductoService(daoFalso);
    }

    @Test
    public void guardarProductoValidoLoAgregaALaLista() {
        service.guardar("Leche", "1L", 25.0, 50, 1);

        assertEquals(1, daoFalso.productos.size());
        assertEquals("Leche", daoFalso.productos.get(0).getNombre());
    }

    @Test(expected = IllegalArgumentException.class)
    public void guardarSinNombreLanzaExcepcion() {
        service.guardar("", "1L", 25.0, 50, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void guardarConPrecioNegativoLanzaExcepcion() {
        service.guardar("Leche", "1L", -5.0, 50, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void guardarConStockNegativoLanzaExcepcion() {
        service.guardar("Leche", "1L", 25.0, -1, 1);
    }

    @Test
    public void buscarPorNombreEncuentraElProductoGuardado() {
        service.guardar("Arroz", "1kg", 22.0, 100, 2);

        List<Producto> encontrados = service.buscarPorNombre("Arroz");

        assertEquals(1, encontrados.size());
        assertEquals(22.0, encontrados.get(0).getPrecio(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void buscarSinNombreLanzaExcepcion() {
        service.buscarPorNombre("");
    }

    @Test
    public void eliminarPorNombreQuitaElProductoDeLaLista() {
        service.guardar("Frijoles", "500g", 19.0, 80, 2);

        service.eliminarPorNombre("Frijoles");

        assertTrue(service.buscarPorNombre("Frijoles").isEmpty());
    }
}

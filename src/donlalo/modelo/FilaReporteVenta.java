package donlalo.modelo;

/** Fila del reporte de ventas: combina una Venta con el nombre del producto vendido. */
public class FilaReporteVenta {

    private final String cliente;
    private final String fecha;
    private final String nombreProducto;
    private final int cantidad;
    private final double total;

    public FilaReporteVenta(String cliente, String fecha, String nombreProducto, int cantidad, double total) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.total = total;
    }

    public String getCliente() { return cliente; }
    public String getFecha() { return fecha; }
    public String getNombreProducto() { return nombreProducto; }
    public int getCantidad() { return cantidad; }
    public double getTotal() { return total; }
}

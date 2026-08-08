package donlalo.modelo;

/** Representa un movimiento de inventario (entrada o salida de stock). Solo datos, sin SQL. */
public class MovimientoInventario {

    private int id;
    private int productoId;
    private String tipo; // "entrada" o "salida"
    private int cantidad;
    private String motivo;

    public MovimientoInventario() {
    }

    public MovimientoInventario(int productoId, String tipo, int cantidad, String motivo) {
        this.productoId = productoId;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.motivo = motivo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}

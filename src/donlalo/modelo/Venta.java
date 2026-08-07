package donlalo.modelo;

import java.time.LocalDate;

/** Representa una venta. Solo datos, sin SQL. */
public class Venta {

    private int id;
    private String cliente;
    private LocalDate fecha;
    private int productoId;
    private int cantidad;
    private double total;

    public Venta() {
    }

    public Venta(String cliente, LocalDate fecha, int productoId, int cantidad, double total) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.total = total;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}

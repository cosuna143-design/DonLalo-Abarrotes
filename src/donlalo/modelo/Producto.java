package donlalo.modelo;

/**
 * Representa un producto de la tienda. Solo guarda datos: no sabe nada
 * de bases de datos ni de SQL (esa responsabilidad es de ProductoDAO).
 */
public class Producto {

    private int id;
    private String nombre;
    private String tamaño;
    private double precio;
    private int stock;
    private int idVendedor;

    public Producto() {
    }

    public Producto(String nombre, String tamaño, double precio, int stock, int idVendedor) {
        this.nombre = nombre;
        this.tamaño = tamaño;
        this.precio = precio;
        this.stock = stock;
        this.idVendedor = idVendedor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTamaño() { return tamaño; }
    public void setTamaño(String tamaño) { this.tamaño = tamaño; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getIdVendedor() { return idVendedor; }
    public void setIdVendedor(int idVendedor) { this.idVendedor = idVendedor; }
}

package donlalo.dao;

import donlalo.modelo.Venta;
import donlalo.util.ConexionBD;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VentaDAOImpl implements VentaDAO {

    @Override
    public void guardar(Venta venta) {
        String sql = "INSERT INTO ventas (cliente, fecha, producto_id, cantidad, total) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, venta.getCliente());
            ps.setDate(2, Date.valueOf(venta.getFecha()));
            ps.setInt(3, venta.getProductoId());
            ps.setInt(4, venta.getCantidad());
            ps.setDouble(5, venta.getTotal());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la venta", e);
        }
    }
}

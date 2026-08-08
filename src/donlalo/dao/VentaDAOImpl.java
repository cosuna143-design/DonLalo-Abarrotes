package donlalo.dao;

import donlalo.modelo.Venta;
import donlalo.util.ConexionBD;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    @Override
    public List<Venta> listarPorRango(LocalDate desde, LocalDate hasta) {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas WHERE fecha BETWEEN ? AND ? ORDER BY fecha";
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(desde));
            ps.setDate(2, Date.valueOf(hasta));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Venta v = new Venta();
                    v.setId(rs.getInt("id"));
                    v.setCliente(rs.getString("cliente"));
                    v.setFecha(rs.getDate("fecha").toLocalDate());
                    v.setProductoId(rs.getInt("producto_id"));
                    v.setCantidad(rs.getInt("cantidad"));
                    v.setTotal(rs.getDouble("total"));
                    lista.add(v);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar las ventas", e);
        }
        return lista;
    }
}

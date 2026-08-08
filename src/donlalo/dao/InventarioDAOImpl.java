package donlalo.dao;

import donlalo.modelo.MovimientoInventario;
import donlalo.util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventarioDAOImpl implements InventarioDAO {

    @Override
    public void registrarMovimiento(MovimientoInventario movimiento) {
        String sql = "INSERT INTO movimientos_inventario (producto_id, tipo, cantidad, motivo) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, movimiento.getProductoId());
            ps.setString(2, movimiento.getTipo());
            ps.setInt(3, movimiento.getCantidad());
            ps.setString(4, movimiento.getMotivo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el movimiento de inventario", e);
        }
    }

    @Override
    public List<MovimientoInventario> listarPorProducto(int productoId) {
        List<MovimientoInventario> lista = new ArrayList<>();
        String sql = "SELECT * FROM movimientos_inventario WHERE producto_id = ? ORDER BY fecha DESC";
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MovimientoInventario m = new MovimientoInventario();
                    m.setId(rs.getInt("id"));
                    m.setProductoId(rs.getInt("producto_id"));
                    m.setTipo(rs.getString("tipo"));
                    m.setCantidad(rs.getInt("cantidad"));
                    m.setMotivo(rs.getString("motivo"));
                    lista.add(m);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar los movimientos de inventario", e);
        }
        return lista;
    }
}

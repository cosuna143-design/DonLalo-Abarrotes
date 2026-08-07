/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donlalo;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author cosun
 */
public class Favorito {
    public int id;
    public int id_usuario;
    public int id_producto;

    public static ArrayList<Favorito> buscar(int n) {
        ArrayList<Favorito> lista = new ArrayList();
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/donlalo", "postgres", "carlo1s257");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM favoritos LIMIT " + n);
            while (rs.next()) {
                Favorito f = new Favorito();
                f.id = rs.getInt("id");
                f.id_usuario = rs.getInt("id_usuario");
                f.id_producto = rs.getInt("id_producto");
                lista.add(f);
            }
            con.close();
        } catch (Exception e) {
    e.printStackTrace();
}
        return lista;
    }
}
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
public class Vendedor {
     public int id;
    public String nombre;
    public String correo;

    public static ArrayList<Vendedor> buscar(int n) {
        ArrayList<Vendedor> lista = new ArrayList();
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/donlalo", "postgres", "carlo1s257");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM vendedores LIMIT " + n);
            while (rs.next()) {
                Vendedor v = new Vendedor();
                v.id = rs.getInt("id");
                v.nombre = rs.getString("nombre");
                v.correo = rs.getString("correo");
                lista.add(v);
            }
            con.close();
        } catch (Exception e) {
    e.printStackTrace();
}
        return lista;
    }
}

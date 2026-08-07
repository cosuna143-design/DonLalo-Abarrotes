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
public class Usuario {
public int id;
    public String nombre;
    public String correo;
    public String contraseña;

    public static ArrayList<Usuario> buscar(int n) {
        ArrayList<Usuario> lista = new ArrayList();
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/donlalo", "postgres", "carlo1s257");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM usuarios LIMIT " + n);
            while (rs.next()) {
                Usuario u = new Usuario();
                u.id = rs.getInt("id");
                u.nombre = rs.getString("nombre");
                u.correo = rs.getString("correo");
                u.contraseña = rs.getString("contraseña");
                lista.add(u);
            }
            con.close();
        } catch (Exception e) {
    e.printStackTrace();
}
        return lista;
    }
}    


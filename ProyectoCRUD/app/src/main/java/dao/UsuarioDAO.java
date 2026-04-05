package dao;

import conexion.Conexion;
import modelo.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre_usuario, apellido_usuario, pass_usuario) VALUES (?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getPassword());

            ps.executeUpdate();
            System.out.println("Usuario insertado");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre_usuario"),
                        rs.getString("apellido_usuario"),
                        rs.getString("pass_usuario")
                );
                lista.add(u);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    public void actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre_usuario=?, apellido_usuario=?, pass_usuario=? WHERE id_usuario=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getPassword());
            ps.setInt(4, u.getId());

            ps.executeUpdate();
            System.out.println("Usuario actualizado");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Usuario eliminado");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
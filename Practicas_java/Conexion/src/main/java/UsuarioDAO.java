import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    public UsuarioDAO() {
    }

    public boolean insertUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (id, nombre, email) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (!usuario.getNombre().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
                throw new SQLException("El nombre solo debe contener letras");
            }
            if (!usuario.getEmail().contains("@")) {
                throw new SQLException("El email debe contener @");
            }

            pstmt.setInt(1, usuario.getId());
            pstmt.setString(2, usuario.getNombre());
            pstmt.setString(3, usuario.getEmail());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al borrar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean updateUsuarios(int id, String nuevoEmail) {
        String sql = "UPDATE usuarios SET email = ? WHERE id = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (!nuevoEmail.contains("@")) {
                throw new SQLException("El email debe contener @");
            }

            stmt.setString(1, nuevoEmail);
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al modificar email: " + e.getMessage());
            return false;
        }
    }

    public List<Usuario> getAllUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection conn = ConexionDB.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario usuario = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.err.println("Error al leer usuarios: " + e.getMessage());
        }
        return usuarios;
    }
}
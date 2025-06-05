package dao;

import Modelo.Usuario;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO implements IUusuarioDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/empresa_origen";
    private static final String USUARIO = "frabaigar";
    private static final String CONTRASENA = "foc";

    private final Connection conexion;

    public UsuarioDAO() throws SQLException {
        this.conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    @Override
    public List<Usuario> getAllUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String query = "SELECT * FROM usuarios";

        try (PreparedStatement statement = conexion.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Usuario usuario = new Usuario(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("email"),
                        resultSet.getDate("fecha_nacimiento").toLocalDate()
                );
                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            System.err.println("Error al recuperar usuarios:");
            System.err.println("Código de error: " + e.getErrorCode());
            System.err.println("Estado SQL: " + e.getSQLState());
            System.err.println("Mensaje: " + e.getMessage());
        }

        return usuarios;
    }
}
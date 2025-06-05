package dao;

import Main.ResultadoOperacion;
import Modelo.Usuario;

import java.sql.*;
import java.util.List;

public class UsuarioDestinoDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/empresa_destino";
    private static final String USUARIO = "frabaigar";
    private static final String CONTRASENA = "foc";
    private static final String INSERT_QUERY = "INSERT INTO usuarios (id, nombre, email, fecha_nacimiento) VALUES (?, ?, ?, ?)";

    private Connection conexion;

    public UsuarioDestinoDAO() {
        try {
            this.conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (SQLException e) {
            System.err.println("Error al conectar a empresa_destino:");
            System.err.println("Código de error: " + e.getErrorCode());
            System.err.println("Estado SQL: " + e.getSQLState());
            System.err.println("Mensaje: " + e.getMessage());
        }
    }

    private void insertUsuario(Usuario usuario) {
        try (PreparedStatement statement = conexion.prepareStatement(INSERT_QUERY)) {
            statement.setInt(1, usuario.getId());
            statement.setString(2, usuario.getNombre());
            statement.setString(3, usuario.getEmail());
            statement.setDate(4, java.sql.Date.valueOf(usuario.getFechaNacimiento()));
            statement.executeUpdate();
        } catch(SQLIntegrityConstraintViolationException e) {

                if (e.getErrorCode() == 1062) {
                    System.err.println("El usuario con ID " + usuario.getId() +
                            " o email " + usuario.getEmail() + " ya existe en la base de datos.");
                } else {
                    System.err.println("Error de integridad: " + e.getMessage());
                }
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario:");
            System.err.println("Código de error: " + e.getErrorCode());
            System.err.println("Estado SQL: " + e.getSQLState());
            System.err.println("Mensaje: " + e.getMessage());
        }
    }


   public ResultadoOperacion insertarUsuariosValidos(List<Usuario> usuarios) {
       int insertados = 0;
       int duplicados = 0;
       int errores = 0;
       PreparedStatement statement = null;
       long tiempoInicio = System.currentTimeMillis();

       System.out.println("Iniciando carga de " + usuarios.size() + " usuarios...");

       try {
           conexion.setAutoCommit(false);
           statement = conexion.prepareStatement(INSERT_QUERY);

           for (Usuario usuario : usuarios) {
               if (usuario.getNombre() == null || usuario.getEmail() == null || usuario.getFechaNacimiento() == null) {
                   throw new SQLException("Error: Campo requerido es nulo en usuario con ID " + usuario.getId());
               }

               statement.setInt(1, usuario.getId());
               statement.setString(2, usuario.getNombre());
               statement.setString(3, usuario.getEmail());
               statement.setDate(4, java.sql.Date.valueOf(usuario.getFechaNacimiento()));
               statement.executeUpdate();
               insertados++;
           }

           conexion.commit();
           System.out.println("Operación exitosa: " + insertados + " usuarios insertados.");

       } catch (SQLException e) {
           insertados = 0;
           try {
               if (conexion != null) {
                   conexion.rollback();
                   System.out.println("Error en usuario con ID " + usuarios.get(insertados).getId() + ": " + e.getMessage());
                   System.out.println("Rollback ejecutado. Ningún usuario fue insertado.");
               }
           } catch (SQLException ex) {
               System.err.println("Error al ejecutar rollback: " + ex.getMessage());
           }
           errores++;
       } finally {
           try {
               if (statement != null) {
                   statement.close();
               }
               conexion.setAutoCommit(true);
           } catch (SQLException e) {
               System.err.println("Error al cerrar recursos: " + e.getMessage());
           }

           long tiempoFinal = System.currentTimeMillis();
           System.out.println("Tiempo total: " + (tiempoFinal - tiempoInicio) + " ms");
       }

       return new ResultadoOperacion(usuarios.size(), insertados, duplicados, errores);
   }

    public boolean probarConexion() {
        try {
            return conexion != null && !conexion.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
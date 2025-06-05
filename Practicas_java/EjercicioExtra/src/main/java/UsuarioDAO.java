import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class UsuarioDAO {
    private String oracleUrl = "jdbc:oracle:thin:@//172.16.90.11:1521/XEPDB1";
    private String oracleUser = "CIMDATA";
    private String oraclePassword = "ATADMIC";

    private String mariaUrl = "jdbc:mariadb://localhost:3306/empresa_destino";
    private String mariaUser = "frabaigar";
    private String mariaPassword = "foc";

    private static boolean esDniValido(String dni) {
        if (dni == null) return false;
        String dniRegex = "^[0-9]{8}[A-Z]$";
        if (!Pattern.matches(dniRegex, dni)) {
            return false;
        }
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        int numeros = Integer.parseInt(dni.substring(0, 8));
        char letraCalculada = letras.charAt(numeros % 23);
        char letraDni = dni.charAt(8);
        return letraCalculada == letraDni;
    }

    public void migrarDatos() {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Error al cargar el driver de la base de datos: " + e.getMessage());
            throw new RuntimeException(e);
        }

        try (
            Connection connOracle = DriverManager.getConnection(oracleUrl, oracleUser, oraclePassword);
            Statement stmtOracle = connOracle.createStatement();
            ResultSet rsOracle = stmtOracle.executeQuery(
                "SELECT id, nombre, apellido1, apellido2, dni, fecha_nacimiento " +
                "FROM USUARIOS_TEST " +
                "WHERE MONTHS_BETWEEN(SYSDATE, fecha_nacimiento)/12 >= 18 " +
                "AND MONTHS_BETWEEN(SYSDATE, fecha_nacimiento)/12 < 65");
            Connection connMaria = DriverManager.getConnection(mariaUrl, mariaUser, mariaPassword);
            PreparedStatement pstmtMaria = connMaria.prepareStatement(
                "INSERT INTO usuario_destino (id, nombre_completo, documento, tipo_documento, fecha_nacimiento, edad) " +
                "VALUES (?, ?, ?, ?, ?, ?)")
        ) {
            int countTotal = 0;
            int countPasaporte = 0;

            while (rsOracle.next()) {
                Date fechaNacimiento = rsOracle.getDate("fecha_nacimiento");
                int edad = calcularEdad(fechaNacimiento);

                if (edad >= 18 && edad < 65) {
                    int id = rsOracle.getInt("id");
                    String nombre = rsOracle.getString("nombre");
                    String apellido1 = rsOracle.getString("apellido1");
                    String apellido2 = rsOracle.getString("apellido2");
                    String documento = rsOracle.getString("dni");

                    String nombreCompleto = nombre + " " + apellido1;
                    if (apellido2 != null && !apellido2.trim().isEmpty()) {
                        nombreCompleto += " " + apellido2;
                    }

                    String tipoDocumento = esDniValido(documento) ? "DNI" : "PASAPORTE";
                    if (!esDniValido(documento)) countPasaporte++;

                    pstmtMaria.setInt(1, id);
                    pstmtMaria.setString(2, nombreCompleto);
                    pstmtMaria.setString(3, documento);
                    pstmtMaria.setString(4, tipoDocumento);
                    pstmtMaria.setDate(5, fechaNacimiento);
                    pstmtMaria.setInt(6, edad);

                    pstmtMaria.executeUpdate();
                    countTotal++;
                }
            }
            System.out.println("Migración completada:");
            System.out.println("Total registros migrados: " + countTotal);
            System.out.println("Total pasaportes: " + countPasaporte);

        } catch (SQLException e) {
            System.err.println("Error SQL: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            throw new RuntimeException(e);
        }
    }

    private int calcularEdad(Date fechaNacimiento) {
        if (fechaNacimiento == null) return 0;
        LocalDate birthDate = fechaNacimiento.toLocalDate();
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
package ETL.service.extractor.loader;

import ETL.config.DatabaseConfig;
import ETL.exception.LoadException;
import ETL.model.Post;
import ETL.service.extractor.loader.DataBaseManager;
import ETL.util.LoggingUtils;

import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DataLoader {
    private final DataBaseManager databaseManager;

    public DataLoader() {
        this.databaseManager = new DataBaseManager();
    }

    public void initializeDatabase() throws LoadException {
        databaseManager.initializeDatabase();
    }

    public void loadData(List<Post> posts) throws LoadException {
        LoggingUtils.logInfo(" Iniciando carga de " + posts.size() + " posts en la base de datos");

        databaseManager.clearData();

        try (Connection conn = databaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DatabaseConfig.INSERT_POST)) {

            conn.setAutoCommit(false);

            int batchCount = 0;
            for (Post post : posts) {
                setPostParameters(pstmt, post);
                pstmt.addBatch();
                batchCount++;

                if (batchCount % DatabaseConfig.BATCH_SIZE == 0) {
                    pstmt.executeBatch();
                }
            }

            pstmt.executeBatch();
            conn.commit();

            LoggingUtils.logSuccess(" Carga completada: " + posts.size() + " posts insertados");

        } catch (SQLException e) {
            LoggingUtils.logError(" Error durante la carga", e);
            throw new LoadException("Error al cargar datos en la base de datos", e);
        }
    }

    private void setPostParameters(PreparedStatement pstmt, Post post) throws SQLException {
        pstmt.setInt(1, post.getId());
        pstmt.setInt(2, post.getUserId());
        pstmt.setString(3, post.getTitle());
        pstmt.setString(4, post.getBody());
        pstmt.setString(5, post.getTitleUpper());
        pstmt.setString(6, post.getBodyTruncated());
        pstmt.setString(7, post.getCategory());
        pstmt.setBoolean(8, post.isLongPost());
        pstmt.setString(9, post.getExtractionDate().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    public void verifyData() throws LoadException {
        LoggingUtils.logInfo(" Verificando datos cargados...");

        try (Connection conn = databaseManager.getConnection()) {
            showDataSummary(conn);
            showSampleData(conn);
        } catch (SQLException e) {
            LoggingUtils.logError(" Error al verificar datos", e);
            throw new LoadException("Error al verificar datos cargados", e);
        }
    }

    private void showDataSummary(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(DatabaseConfig.COUNT_POSTS)) {

            if (rs.next()) {
                System.out.println(" Resumen de datos cargados:");
                System.out.println("   • Total de posts: " + rs.getInt("total_posts"));
                System.out.println("   • Posts PREMIUM: " + rs.getInt("premium_posts"));
                System.out.println("   • Posts STANDARD: " + rs.getInt("standard_posts"));
                System.out.println("   • Posts BASIC: " + rs.getInt("basic_posts"));
                System.out.println("   • Posts largos: " + rs.getInt("long_posts"));
            }
        }
    }

    private void showSampleData(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(DatabaseConfig.SAMPLE_POSTS)) {

            System.out.println("\n Ejemplos de posts transformados:");
            while (rs.next()) {
                System.out.printf("   • ID: %d | Categoría: %s | Post largo: %s | Título: %.50s%s%n",
                        rs.getInt("id"),
                        rs.getString("category"),
                        rs.getBoolean("is_long_post") ? "Sí" : "No",
                        rs.getString("title_upper"),
                        rs.getString("title_upper").length() > 50 ? "..." : ""
                );
            }
        }
    }
}
package ETL.service.extractor.loader;


import ETL.config.DatabaseConfig;
import ETL.exception.LoadException;
import ETL.model.Post;
import ETL.service.extractor.loader.DataBaseManager;
import ETL.util.LoggingUtils;
import ETL.util.FileLogger;

import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

public class IncrementalLoader {
    private final DataBaseManager databaseManager;
    private final FileLogger fileLogger;

    public IncrementalLoader() {
        this.databaseManager = new DataBaseManager();
        this.fileLogger = FileLogger.getInstance();
    }

    public void loadDataIncremental(List<Post> posts) throws LoadException {
        LoggingUtils.logInfo(" Iniciando carga incremental de " + posts.size() + " posts");
        fileLogger.log("INFO", "Iniciando carga incremental de " + posts.size() + " posts", "INCREMENTAL_LOAD");

        try {

            Set<Integer> existingIds = getExistingPostIds();
            LoggingUtils.logInfo("📊 Posts existentes en BD: " + existingIds.size());


            List<Post> newPosts = posts.stream()
                    .filter(post -> !existingIds.contains(post.getId()))
                    .collect(Collectors.toList());

            int duplicateCount = posts.size() - newPosts.size();

            if (duplicateCount > 0) {
                String duplicateMsg = "Se encontraron " + duplicateCount + " posts duplicados (se omitirán)";
                LoggingUtils.logWarning("⚠ " + duplicateMsg);
                fileLogger.log("WARNING", duplicateMsg, "INCREMENTAL_LOAD");
            }

            if (newPosts.isEmpty()) {
                String noNewMsg = "No hay posts nuevos para insertar";
                LoggingUtils.logInfo("ℹ " + noNewMsg);
                fileLogger.log("INFO", noNewMsg, "INCREMENTAL_LOAD");
                return;
            }


            insertNewPosts(newPosts);

            String successMsg = String.format("Carga incremental completada: %d nuevos posts insertados, %d duplicados omitidos",
                    newPosts.size(), duplicateCount);
            LoggingUtils.logSuccess("✅ " + successMsg);
            fileLogger.log("SUCCESS", successMsg, "INCREMENTAL_LOAD");

        } catch (SQLException e) {
            String errorMsg = "Error durante la carga incremental: " + e.getMessage();
            LoggingUtils.logError("❌ " + errorMsg, e);
            fileLogger.log("ERROR", errorMsg, "INCREMENTAL_LOAD", e);
            throw new LoadException(errorMsg, e);
        }
    }

    private Set<Integer> getExistingPostIds() throws SQLException {
        Set<Integer> existingIds = new HashSet<>();

        try (Connection conn = databaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id FROM posts")) {

            while (rs.next()) {
                existingIds.add(rs.getInt("id"));
            }
        } catch (LoadException e) {
            throw new RuntimeException(e);
        }

        return existingIds;
    }

    private void insertNewPosts(List<Post> newPosts) throws SQLException {
        try (Connection conn = databaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DatabaseConfig.INSERT_POST)) {

            conn.setAutoCommit(false);

            int batchCount = 0;
            for (Post post : newPosts) {
                setPostParameters(pstmt, post);
                pstmt.addBatch();
                batchCount++;

                if (batchCount % DatabaseConfig.BATCH_SIZE == 0) {
                    pstmt.executeBatch();
                }
            }

            pstmt.executeBatch();
            conn.commit();
        } catch (LoadException e) {
            throw new RuntimeException(e);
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

    public void initializeDatabase() throws LoadException {
        databaseManager.initializeDatabase();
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
                System.out.println(" Resumen de datos en BD:");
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

            System.out.println("\n Ejemplos de posts en BD:");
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

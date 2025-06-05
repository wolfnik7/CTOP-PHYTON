package ETL.config;

public class DatabaseConfig {

    public static final String DB_HOST = "localhost";
    public static final String DB_PORT = "3306";
    public static final String DB_NAME = "etl_database";
    public static final String DB_USER = "frabaigar";
    public static final String DB_PASSWORD = "foc";
    public static final String DB_URL = String.format("jdbc:mariadb://%s:%s/%s", DB_HOST, DB_PORT, DB_NAME);
    public static final String DB_DRIVER = "org.mariadb.jdbc.Driver";
    public static final int BATCH_SIZE = 50;
    public static final int CONNECTION_TIMEOUT = 30000;


    public static final String POSTS_TABLE = "posts";


    public static final String CREATE_POSTS_TABLE = """
        CREATE TABLE IF NOT EXISTS posts (
            id BIGINT PRIMARY KEY,
            user_id BIGINT NOT NULL,
            title TEXT NOT NULL,
            body TEXT NOT NULL,
            title_upper TEXT NOT NULL,
            body_truncated TEXT NOT NULL,
            category VARCHAR(50) NOT NULL,
            is_long_post BOOLEAN NOT NULL,
            extraction_date VARCHAR(50) NOT NULL,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
        """;

    public static final String INSERT_POST = """
        INSERT INTO posts (
            id, user_id, title, body, title_upper, body_truncated,
            category, is_long_post, extraction_date
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

    public static final String CLEAR_POSTS = "TRUNCATE TABLE posts";

    public static final String COUNT_POSTS = """
        SELECT
            COUNT(*) as total_posts,
            COUNT(CASE WHEN category = 'PREMIUM' THEN 1 END) as premium_posts,
            COUNT(CASE WHEN category = 'STANDARD' THEN 1 END) as standard_posts,
            COUNT(CASE WHEN category = 'BASIC' THEN 1 END) as basic_posts,
            COUNT(CASE WHEN is_long_post = TRUE THEN 1 END) as long_posts
        FROM posts
        """;

    public static final String SAMPLE_POSTS = """
        SELECT id, title_upper, category, is_long_post
        FROM posts
        LIMIT 5
        """;
}
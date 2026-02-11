/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eap.thedbpart;

/**
 *
 * @author spongy
 */
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class DB {
    private DB() {}

    private static final String DB_NAME = "derbydb";
    private static final String URL;

    static {
        Path dbPath = Path.of("data", DB_NAME).toAbsolutePath();
        URL = "jdbc:derby:" + dbPath + ";create=true";
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initSchema() {
        try (Connection con = getConnection(); Statement st = con.createStatement()) {

            executeIgnoreIfExists(st, """
                CREATE TABLE categories (
                    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    categoryname VARCHAR(200) NOT NULL UNIQUE
                )
            """);

            executeIgnoreIfExists(st, """
                CREATE TABLE articles (
                    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    pageid INT NOT NULL,
                    categoryid INT NOT NULL,
                    comments VARCHAR(2000),
                    score INT,
                    CONSTRAINT fk_articles_category
                        FOREIGN KEY (categoryid) REFERENCES categories(id)
                )
            """);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void executeIgnoreIfExists(Statement st, String sql) throws SQLException {
        try {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            if (!"X0Y32".equals(e.getSQLState())) {
                throw e;
            }
        }
    }
}
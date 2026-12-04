package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBHelper {

    private static Connection connection;
    private static String lastError = "";

    public static void openConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                String url = "jdbc:mariadb://127.0.0.1:3306/dbperpus";
                String user = "library_admin";
                String password = "4312";

                connection = DriverManager.getConnection(url, user, password);
                lastError = "";
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }

    public static String getLastError() {
        return lastError;
    }

    public static int insertQueryGetId(String query) {
        openConnection();
        int result = -1;
        lastError = "";

        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    result = rs.getInt(1);
                }
            }
        } catch (Exception e) {
            lastError = e.getMessage();
            e.printStackTrace();
            result = -1;
        }

        return result;
    }

    public static boolean executeQuery(String query) {
        openConnection();
        boolean result = false;
        lastError = "";

        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(query);
            result = true;
        } catch (Exception e) {
            lastError = e.getMessage();
            e.printStackTrace();
        }

        return result;
    }

    public static ResultSet selectQuery(String query) {
        openConnection();
        ResultSet rs = null;
        lastError = "";

        try {
            Statement stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (Exception e) {
            lastError = e.getMessage();
            e.printStackTrace();
        }

        return rs;
    }

    public static int countQuery(String query) {
        ResultSet rs = selectQuery(query);
        if (rs == null) {
            return 0;
        }

        try (Statement stmt = rs.getStatement()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            lastError = e.getMessage();
            e.printStackTrace();
        }

        return 0;
    }

    public static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\").replace("'", "''");
    }
}

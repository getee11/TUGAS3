package databse;

import java.sql.Connection;

public class DatabaseConnection {
    private static final String DB_NAME = "pewarisan";
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/" + DB_NAME;
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = java.sql.DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
            System.out.println("✅ Koneksi ke database berhasil!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL belum ditambahkan ke project!");
            e.printStackTrace();
        } catch (java.sql.SQLException e) {
            System.err.println("❌ Gagal konek ke database.");
            e.printStackTrace();
        }
        return connection;
    }

    public static void main(String[] args) {
        getConnection();
    }
}

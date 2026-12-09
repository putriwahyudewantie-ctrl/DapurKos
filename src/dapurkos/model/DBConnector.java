
package dapurkos.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {

    private static final String URL =
        "jdbc:mysql://localhost:3306/dapur_kost";//Menunjukkan koneksi menggunakan JDBC ke MySQL
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "MySQL Connector tidak ditemukan.", e
            );
        }

        return DriverManager.getConnection(
            URL, USER, PASSWORD//untuk membuat koneksi ke database
        );
    }
}

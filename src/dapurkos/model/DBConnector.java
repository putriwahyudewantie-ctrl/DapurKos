
package dapurkos.model;

import java.sql.*;

public class DBConnector {

    private Connection Connect;
    private Statement Sttment;

    public DBConnector() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connect = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/dapur_kost",
                    "root",
                    ""
            );

            Sttment = Connect.createStatement();

        } catch (SQLException | ClassNotFoundException ex) {
            System.out.println("Connection Failed : " + ex.getMessage());
            javax.swing.JOptionPane.showMessageDialog(
                    null, "Koneksi Gagal: " + ex.getMessage()
            );
        }
    }

    public boolean InsertSQL(String SQLStatement) {
        try {
            return Sttment.executeUpdate(SQLStatement) > 0;
        } catch (SQLException ex) {
            System.out.println("Insert Failed : " + ex.getMessage());
            return false;
        }
    }

    public boolean DeleteSQL(String SQLStatement) {
        try {
            return Sttment.executeUpdate(SQLStatement) > 0;
        } catch (SQLException ex) {
            System.out.println("Delete Failed : " + ex.getMessage());
            return false;
        }
    }

    public ResultSet SelectSQL(String SQLStatement) {
        try {
            return Sttment.executeQuery(SQLStatement);
        } catch (SQLException ex) {
            System.out.println("Select Failed : " + ex.getMessage());
            return null;
        }
    }

    public boolean UpdateSQL(String SQLStatement) {
        try {
            return Sttment.executeUpdate(SQLStatement) > 0;
        } catch (SQLException ex) {
            System.out.println("Update Failed : " + ex.getMessage());
            return false;
        }
    }
}

//enguji apakah aplikasi Java berhasil terhubung ke database MySQL
package dapurkos.controller;

import dapurkos.model.DBConnector;
import java.sql.Connection;
import javax.swing.JOptionPane;

public class TestKoneksi {

    public static void main(String[] args) {

        DBConnector db = new DBConnector();

        try (Connection conn = db.getConnection()) {

            JOptionPane.showMessageDialog(
                null,
                "Koneksi database berhasil!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                null,
                "Koneksi database gagal: " + e.getMessage()
            );
        }
    }
}

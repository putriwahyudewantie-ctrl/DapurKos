//DAO adalah bagian yang bertugas menjalankan perintah untuk mengakses database
package dapurkos.model;

import java.sql.*;
import java.util.ArrayList;

public class BahanTersediaDAO {

    private final DBConnector db = new DBConnector();

    public boolean tambahBahan(BahanTersedia bahan) {
        String sql =
            "INSERT INTO bahan_tersedia (nama_bahan) VALUES (?)";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bahan.getNamaBahan().trim());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Tambah bahan gagal: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<BahanTersedia> tampilBahan() {
        ArrayList<BahanTersedia> daftar = new ArrayList<>();

        String sql =
            "SELECT * FROM bahan_tersedia ORDER BY id_bahan_tersedia";

        try (Connection conn = db.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                BahanTersedia bahan = new BahanTersedia(
                    rs.getInt("id_bahan_tersedia"),
                    rs.getString("nama_bahan")
                );

                daftar.add(bahan);
            }

        } catch (SQLException e) {
            System.out.println("Tampil bahan gagal: " + e.getMessage());
        }

        return daftar;
    }

    public boolean ubahBahan(BahanTersedia bahan) {
        String sql =
            "UPDATE bahan_tersedia SET nama_bahan = ? " +
            "WHERE id_bahan_tersedia = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bahan.getNamaBahan().trim());
            ps.setInt(2, bahan.getIdBahanTersedia());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Ubah bahan gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusBahan(int id) {
        String sql =
            "DELETE FROM bahan_tersedia WHERE id_bahan_tersedia = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Hapus bahan gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean bahanSudahAda(String nama) {
        String sql =
            "SELECT id_bahan_tersedia FROM bahan_tersedia " +
            "WHERE LOWER(nama_bahan) = LOWER(?)";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama.trim());

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Cek bahan gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusSemuaBahan() {
        String sql = "DELETE FROM bahan_tersedia";

        try (Connection conn = db.getConnection();
             Statement st = conn.createStatement()) {

            st.executeUpdate(sql);

            st.executeUpdate(
                "ALTER TABLE bahan_tersedia AUTO_INCREMENT = 1"
            );

            return true;

        } catch (SQLException e) {
            System.out.println(
                "Kosongkan bahan gagal: " + e.getMessage()
            );
            return false;
        }
    }
}

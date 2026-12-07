
package dapurkos.model;

import java.sql.*;
import java.util.ArrayList;

public class ResepDAO {

    private final DBConnector db = new DBConnector();

    public ArrayList<HasilResep> cariResep() {
        ArrayList<HasilResep> daftar = new ArrayList<>();

        String sql =
            "SELECT r.id_resep, r.nama_resep, " +
            "COUNT(DISTINCT CASE " +
            "WHEN bt.id_bahan_tersedia IS NOT NULL " +
            "THEN b.id_bahan END) AS bahan_cocok, " +
            "COUNT(DISTINCT b.id_bahan) AS total_bahan " +
            "FROM resep r " +
            "JOIN detail_resep d ON r.id_resep = d.id_resep " +
            "JOIN bahan b ON d.id_bahan = b.id_bahan " +
            "LEFT JOIN bahan_tersedia bt " +
            "ON LOWER(TRIM(bt.nama_bahan)) = LOWER(TRIM(b.nama_bahan)) " +
            "GROUP BY r.id_resep, r.nama_resep " +
            "HAVING bahan_cocok >= 3 " +
            "ORDER BY bahan_cocok DESC, r.nama_resep ASC";

        try (Connection conn = db.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                HasilResep hasil = new HasilResep(
                    rs.getInt("id_resep"),
                    rs.getString("nama_resep"),
                    rs.getInt("bahan_cocok"),
                    rs.getInt("total_bahan")
                );

                daftar.add(hasil);
            }

        } catch (SQLException e) {
            System.out.println("Cari resep gagal: " + e.getMessage());
        }

        return daftar;
    }

    public Resep tampilResep(int idResep) {
        String sql = "SELECT * FROM resep WHERE id_resep = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idResep);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Resep(
                        rs.getInt("id_resep"),
                        rs.getString("nama_resep"),
                        rs.getString("deskripsi"),
                        rs.getString("cara_memasak")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Detail resep gagal: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<DetailBahanResep> tampilDetail(int idResep) {
        ArrayList<DetailBahanResep> daftar = new ArrayList<>();

        String sql =
            "SELECT b.nama_bahan, d.jumlah_dibutuhkan, d.satuan, " +
            "CASE WHEN bt.id_bahan_tersedia IS NULL " +
            "THEN 0 ELSE 1 END AS tersedia " +
            "FROM detail_resep d " +
            "JOIN bahan b ON d.id_bahan = b.id_bahan " +
            "LEFT JOIN bahan_tersedia bt " +
            "ON LOWER(TRIM(bt.nama_bahan)) = LOWER(TRIM(b.nama_bahan)) " +
            "WHERE d.id_resep = ? " +
            "ORDER BY b.nama_bahan";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idResep);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailBahanResep bahan = new DetailBahanResep(
                        rs.getString("nama_bahan"),
                        rs.getDouble("jumlah_dibutuhkan"),
                        rs.getString("satuan"),
                        rs.getInt("tersedia") == 1
                    );

                    daftar.add(bahan);
                }
            }

        } catch (SQLException e) {
            System.out.println(
                "Tampil detail bahan gagal: " + e.getMessage()
            );
        }

        return daftar;
    }
}


package dapurkos.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DetailResepDAO {

    private final DBConnector DbConnect;

    public DetailResepDAO() {
        DbConnect = new DBConnector();
    }

    // Menambahkan bahan ke resep
    public boolean tambahDetail(DetailResep detail) {
        return DbConnect.InsertSQL(
            "INSERT INTO detail_resep "
            + "(id_resep, id_bahan, jumlah_dibutuhkan) VALUES ("
            + detail.getIdResep() + ", "
            + detail.getIdBahan() + ", "
            + detail.getJumlahDibutuhkan() + ")"
        );
    }

    // Menampilkan bahan berdasarkan resep
    public ArrayList<DetailResep> tampilDetail(int idResep) {
        ArrayList<DetailResep> daftarDetail = new ArrayList<>();

        ResultSet RSet = DbConnect.SelectSQL(
            "SELECT * FROM detail_resep WHERE id_resep = " + idResep
        );

        try {
            if (RSet != null) {
                while (RSet.next()) {
                    daftarDetail.add(new DetailResep(
                        RSet.getInt("id_detail"),
                        RSet.getInt("id_resep"),
                        RSet.getInt("id_bahan"),
                        RSet.getInt("jumlah_dibutuhkan")
                    ));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Load Detail Resep Gagal: " + ex.getMessage());
        }

        return daftarDetail;
    }

    // Menghapus detail resep
    public boolean hapusDetail(int idDetail) {
        return DbConnect.DeleteSQL(
            "DELETE FROM detail_resep WHERE id_detail = " + idDetail
        );
    }
}

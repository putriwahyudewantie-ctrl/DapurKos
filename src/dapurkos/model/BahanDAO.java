
package dapurkos.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BahanDAO {

    private final DBConnector DbConnect;

    public BahanDAO() {
        DbConnect = new DBConnector();
    }

    public boolean tambahBahan(Bahan bahan) {
        return DbConnect.InsertSQL(
            "INSERT INTO bahan (nama_bahan, jumlah_stok, satuan) "
            + "VALUES ('" + bahan.getNamaBahan().replace("'", "''") + "', "
            + bahan.getJumlahStok() + ", '"
            + bahan.getSatuan().replace("'", "''") + "')"
        );
    }

    public ArrayList<Bahan> tampilBahan() {
        ArrayList<Bahan> daftarBahan = new ArrayList<>();

        ResultSet RSet = DbConnect.SelectSQL(
            "SELECT * FROM bahan"
        );

        try {
            if (RSet != null) {
                while (RSet.next()) {
                    daftarBahan.add(new Bahan(
                        RSet.getInt("id_bahan"),
                        RSet.getString("nama_bahan"),
                        RSet.getInt("jumlah_stok"),
                        RSet.getString("satuan")
                    ));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Load Data Bahan Gagal: " + ex.getMessage());
        }

        return daftarBahan;
    }

    public boolean ubahBahan(Bahan bahan) {
        return DbConnect.UpdateSQL(
            "UPDATE bahan SET "
            + "nama_bahan = '" + bahan.getNamaBahan().replace("'", "''") + "', "
            + "jumlah_stok = " + bahan.getJumlahStok() + ", "
            + "satuan = '" + bahan.getSatuan().replace("'", "''") + "' "
            + "WHERE id_bahan = " + bahan.getIdBahan()
        );
    }

    public boolean hapusBahan(int idBahan) {
        return DbConnect.DeleteSQL(
            "DELETE FROM bahan WHERE id_bahan = " + idBahan
        );
    }
}

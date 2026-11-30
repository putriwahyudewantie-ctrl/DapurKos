
package dapurkos.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResepDAO {

    private final DBConnector DbConnect;

    public ResepDAO() {
        DbConnect = new DBConnector();
    }

    // Menambahkan resep
    public boolean tambahResep(Resep resep) {
        return DbConnect.InsertSQL(
            "INSERT INTO resep (nama_resep, deskripsi, cara_memasak) "
            + "VALUES ('"
            + resep.getNamaResep().replace("'", "''") + "', '"
            + resep.getDeskripsi().replace("'", "''") + "', '"
            + resep.getCaraMemasak().replace("'", "''") + "')"
        );
    }

    // Menampilkan semua resep
    public ArrayList<Resep> tampilResep() {
        ArrayList<Resep> daftarResep = new ArrayList<>();

        ResultSet RSet = DbConnect.SelectSQL(
            "SELECT * FROM resep"
        );

        try {
            if (RSet != null) {
                while (RSet.next()) {
                    daftarResep.add(new Resep(
                        RSet.getInt("id_resep"),
                        RSet.getString("nama_resep"),
                        RSet.getString("deskripsi"),
                        RSet.getString("cara_memasak")
                    ));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Load Data Resep Gagal: " + ex.getMessage());
        }

        return daftarResep;
    }

    // Mengubah resep
    public boolean ubahResep(Resep resep) {
        return DbConnect.UpdateSQL(
            "UPDATE resep SET "
            + "nama_resep = '" + resep.getNamaResep().replace("'", "''") + "', "
            + "deskripsi = '" + resep.getDeskripsi().replace("'", "''") + "', "
            + "cara_memasak = '" + resep.getCaraMemasak().replace("'", "''") + "' "
            + "WHERE id_resep = " + resep.getIdResep()
        );
    }

    // Menghapus resep
    public boolean hapusResep(int idResep) {
        return DbConnect.DeleteSQL(
            "DELETE FROM resep WHERE id_resep = " + idResep
        );
    }
}

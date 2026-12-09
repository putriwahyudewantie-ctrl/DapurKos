
package dapurkos.controller;

import dapurkos.model.ResepDAO;
import dapurkos.model.Resep;
import dapurkos.model.HasilResep;
import dapurkos.model.DetailBahanResep;
import java.util.ArrayList;

public class ResepController {

    private final ResepDAO dao = new ResepDAO();

    public ArrayList<HasilResep> cariResep() {
        return dao.cariResep();//ketika View meminta pencarian resep, Controller meneruskan permintaan ke ResepDAO
    }

    public Resep tampilResep(int idResep) {
        return dao.tampilResep(idResep);//mengambil informasi resep berdasarkan ID
    }

    public ArrayList<DetailBahanResep> tampilDetail(int idResep) {
        return dao.tampilDetail(idResep);//mengambil daftar bahan yang dibutuhkan resep
    }
}

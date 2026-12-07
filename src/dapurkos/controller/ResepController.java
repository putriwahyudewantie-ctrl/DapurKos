
package dapurkos.controller;

import dapurkos.model.ResepDAO;
import dapurkos.model.Resep;
import dapurkos.model.HasilResep;
import dapurkos.model.DetailBahanResep;
import java.util.ArrayList;

public class ResepController {

    private final ResepDAO dao = new ResepDAO();

    public ArrayList<HasilResep> cariResep() {
        return dao.cariResep();
    }

    public Resep tampilResep(int idResep) {
        return dao.tampilResep(idResep);
    }

    public ArrayList<DetailBahanResep> tampilDetail(int idResep) {
        return dao.tampilDetail(idResep);
    }
}

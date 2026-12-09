
package dapurkos.controller;

import dapurkos.model.BahanTersedia;
import dapurkos.model.BahanTersediaDAO;
import java.util.ArrayList;

public class BahanController {

    private final BahanTersediaDAO dao = new BahanTersediaDAO();

    public ArrayList<BahanTersedia> tampilBahan() {
        return dao.tampilBahan();
    }

    public String normalisasiNama(String nama) {
        nama = nama.trim().toLowerCase();

        switch (nama) {//untuk memeriksa beberapa kemungkinan nama bahan
            case "cabe":
                return "cabai";
            case "baput":
                return "bawang putih";
            case "bamer":
                return "bawang merah";
            default:
                return nama;//Sistem menyamakan penulisan bahan supaya lebih konsisten
        }
    }

    public String tambahBahan(String nama) {
        nama = normalisasiNama(nama);

        if (nama.isEmpty()) {
            return "Nama bahan tidak boleh kosong.";
        }

        if (dao.bahanSudahAda(nama)) {
            return "Bahan tersebut sudah ada.";
        }

        boolean berhasil = dao.tambahBahan(
            new BahanTersedia(0, nama)
        );

        if (berhasil) {
            return "Bahan berhasil ditambahkan.";
        }

        return "Bahan gagal ditambahkan.";
    }

    public String ubahBahan(int id, String nama) {
        nama = normalisasiNama(nama);

        if (nama.isEmpty()) {
            return "Nama bahan tidak boleh kosong.";
        }

        for (BahanTersedia bahan : dao.tampilBahan()) {
            if (bahan.getNamaBahan().equalsIgnoreCase(nama)
                    && bahan.getIdBahanTersedia() != id) {
                return "Nama bahan tersebut sudah digunakan.";
            }
        }

        boolean berhasil = dao.ubahBahan(
            new BahanTersedia(id, nama)
        );

        if (berhasil) {
            return "Bahan berhasil diubah.";
        }

        return "Bahan gagal diubah.";
    }

    public String hapusBahan(int id) {
        boolean berhasil = dao.hapusBahan(id);

        if (berhasil) {
            return "Bahan berhasil dihapus.";
        }

        return "Bahan gagal dihapus.";
    }

    public boolean kosongkanBahan() {
        return dao.hapusSemuaBahan();
    }
}

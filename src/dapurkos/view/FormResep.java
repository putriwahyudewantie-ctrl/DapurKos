
package dapurkos.view;

import dapurkos.controller.ResepController;
import dapurkos.model.HasilResep;
import dapurkos.model.Resep;
import dapurkos.model.DetailBahanResep;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormResep extends JPanel {

    private final ResepController controller = new ResepController();

    private final CardLayout layout = new CardLayout();
    private final JPanel isi = new JPanel(layout);

    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID Resep", "Nama Resep", "Bahan Cocok", "Total Bahan"},
        0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);//menampilkan data berbentuk tabel
    private final JTextArea areaDetail = new JTextArea();

    private Runnable aksiKembali;

    public FormResep() {
        setLayout(new BorderLayout());

        JPanel halamanHasil = new JPanel(new BorderLayout(10, 10));
        halamanHasil.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel judul = new JLabel("Rekomendasi Resep");
        judul.setFont(new Font("Arial", Font.BOLD, 22));

        JButton btnKembali = new JButton("Kembali");
        JButton btnCariUlang = new JButton("Cari Ulang");
        JButton btnDetail = new JButton("Lihat Detail Resep");

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombol.add(btnKembali);
        tombol.add(btnCariUlang);
        tombol.add(btnDetail);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(judul, BorderLayout.WEST);
        atas.add(tombol, BorderLayout.EAST);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(25);

        JLabel keterangan = new JLabel(
            "Resep ditampilkan jika minimal 3 bahan cocok."
        );

        halamanHasil.add(atas, BorderLayout.NORTH);
        halamanHasil.add(new JScrollPane(tabel), BorderLayout.CENTER);
        halamanHasil.add(keterangan, BorderLayout.SOUTH);

        JPanel halamanDetail = new JPanel(new BorderLayout(10, 10));
        halamanDetail.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel judulDetail = new JLabel("Detail Resep");
        judulDetail.setFont(new Font("Arial", Font.BOLD, 22));

        areaDetail.setEditable(false);
        areaDetail.setLineWrap(true);
        areaDetail.setWrapStyleWord(true);
        areaDetail.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnKembaliDetail =
            new JButton("Kembali ke Hasil Resep");

        halamanDetail.add(judulDetail, BorderLayout.NORTH);
        halamanDetail.add(
            new JScrollPane(areaDetail), BorderLayout.CENTER
        );
        halamanDetail.add(btnKembaliDetail, BorderLayout.SOUTH);

        isi.add(halamanHasil, "hasil");
        isi.add(halamanDetail, "detail");

        add(isi, BorderLayout.CENTER);

        btnCariUlang.addActionListener(e -> cariResep());
        btnDetail.addActionListener(e -> tampilkanDetail());

        btnKembaliDetail.addActionListener(e ->
            layout.show(isi, "hasil")
        );

        btnKembali.addActionListener(e -> {
            if (aksiKembali != null) {
                aksiKembali.run();
            }
        });
    }

    public void setAksiKembali(Runnable aksi) {
        this.aksiKembali = aksi;
    }

    public void cariResep() {
        model.setRowCount(0);//mengosongkan hasil pencarian sebelumnya

        ArrayList<HasilResep> daftar = controller.cariResep();
//meminta sistem melakukan pencarian
//Hasil pencarian dimasukkan ke dalam ArrayList dan hasil dimasukkan ke tabel
        for (HasilResep resep : daftar) {
            model.addRow(new Object[]{
                resep.getIdResep(),
                resep.getNamaResep(),
                resep.getBahanCocok(),
                resep.getTotalBahan()
            });
        }

        if (daftar.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Belum ada resep dengan minimal 3 bahan yang cocok.");
        }

        layout.show(isi, "hasil");
    }

    private void tampilkanDetail() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih resep terlebih dahulu.");
            return;
        }

        int idResep = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );

        Resep resep = controller.tampilResep(idResep);

        if (resep == null) {
            JOptionPane.showMessageDialog(this,
                "Data resep tidak ditemukan.");
            return;
        }

        ArrayList<DetailBahanResep> daftarBahan =
            controller.tampilDetail(idResep);

        StringBuilder teks = new StringBuilder();

        teks.append("NAMA RESEP\n");
        teks.append(resep.getNamaResep());

        teks.append("\n\nDESKRIPSI\n");
        teks.append(resep.getDeskripsi());

        teks.append("\n\nDAFTAR BAHAN");

        teks.append("\n\nBAHAN YANG TERSEDIA\n");

        boolean semuaTersedia = true;

        for (DetailBahanResep bahan : daftarBahan) {
            if (bahan.isTersedia()) {
                teks.append("- ")
                    .append(bahan.getNamaBahan())
                    .append(" : ")
                    .append(bahan.getJumlah())
                    .append(" ")
                    .append(bahan.getSatuan())
                    .append("\n");
            } else {
                semuaTersedia = false;
            }
        }

        if (semuaTersedia) {
            teks.append("Semua bahan sudah tersedia.\n");
        }

        teks.append("\nBAHAN YANG BELUM TERSEDIA\n");

        boolean adaYangKurang = false;

        for (DetailBahanResep bahan : daftarBahan) {
            if (!bahan.isTersedia()) {
                adaYangKurang = true;

                teks.append("- ")
                    .append(bahan.getNamaBahan())
                    .append(" : ")
                    .append(bahan.getJumlah())
                    .append(" ")
                    .append(bahan.getSatuan())
                    .append("\n");
            }
        }

        if (!adaYangKurang) {
            teks.append("Tidak ada bahan yang kurang.\n");
        }

        teks.append("\nCARA MEMASAK\n");
        teks.append(resep.getCaraMemasak());

        areaDetail.setText(teks.toString());
        areaDetail.setCaretPosition(0);

        layout.show(isi, "detail");
    }
}

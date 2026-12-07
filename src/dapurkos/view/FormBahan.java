
package dapurkos.view;

import dapurkos.controller.BahanController;
import dapurkos.model.BahanTersedia;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormBahan extends JPanel {

    private final BahanController controller = new BahanController();

    private final JTextField txtBahan = new JTextField(20);

    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID", "Nama Bahan"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);

    private Runnable aksiCariResep;

    public FormBahan() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel judul = new JLabel("Bahan yang Tersedia");
        judul.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel input = new JPanel(new FlowLayout(FlowLayout.LEFT));
        input.add(new JLabel("Nama bahan:"));
        input.add(txtBahan);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnCari = new JButton("Cari Resep");

        input.add(btnTambah);
        input.add(btnUbah);
        input.add(btnHapus);
        input.add(btnCari);

        JPanel atas = new JPanel(new BorderLayout(5, 10));
        atas.add(judul, BorderLayout.NORTH);
        atas.add(input, BorderLayout.CENTER);

        add(atas, BorderLayout.NORTH);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(25);

        add(new JScrollPane(tabel), BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahBahan());
        btnUbah.addActionListener(e -> ubahBahan());
        btnHapus.addActionListener(e -> hapusBahan());

        btnCari.addActionListener(e -> {
            if (aksiCariResep != null) {
                aksiCariResep.run();
            }
        });

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int baris = tabel.getSelectedRow();

                if (baris != -1) {
                    txtBahan.setText(
                        model.getValueAt(baris, 1).toString()
                    );
                }
            }
        });

        tampilkanBahan();
    }

    public void setAksiCariResep(Runnable aksi) {
        this.aksiCariResep = aksi;
    }

    public void tampilkanBahan() {
        model.setRowCount(0);

        for (BahanTersedia bahan : controller.tampilBahan()) {
            model.addRow(new Object[]{
                bahan.getIdBahanTersedia(),
                bahan.getNamaBahan()
            });
        }
    }

    private void tambahBahan() {
        String pesan = controller.tambahBahan(txtBahan.getText());

        JOptionPane.showMessageDialog(this, pesan);

        if (pesan.equals("Bahan berhasil ditambahkan.")) {
            txtBahan.setText("");
            tampilkanBahan();
        }
    }

    private void ubahBahan() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih bahan yang ingin diubah.");
            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );

        String pesan = controller.ubahBahan(
            id, txtBahan.getText()
        );

        JOptionPane.showMessageDialog(this, pesan);

        if (pesan.equals("Bahan berhasil diubah.")) {
            txtBahan.setText("");
            tampilkanBahan();
        }
    }

    private void hapusBahan() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih bahan yang ingin dihapus.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus bahan ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );

        String pesan = controller.hapusBahan(id);

        JOptionPane.showMessageDialog(this, pesan);

        txtBahan.setText("");
        tampilkanBahan();
    }
}

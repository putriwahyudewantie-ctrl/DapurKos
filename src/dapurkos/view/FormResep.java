package dapurkos.view;

import dapurkos.model.Bahan;
import dapurkos.model.BahanDAO;
import dapurkos.model.DetailResep;
import dapurkos.model.DetailResepDAO;
import dapurkos.model.Resep;
import dapurkos.model.ResepDAO;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * Halaman Data Resep dan Detail Resep (bagian Moe).
 * Hanya memakai ResepDAO, DetailResepDAO, dan BahanDAO yang sudah ada.
 */
public class FormResep extends javax.swing.JFrame {

    // DAO dibuat sekali saja supaya tidak membuka koneksi berkali-kali
    private final ResepDAO resepDAO = new ResepDAO();
    private final DetailResepDAO detailDAO = new DetailResepDAO();
    private final BahanDAO bahanDAO = new BahanDAO();

    // id_bahan -> Bahan, untuk menampilkan nama & satuan di tabel detail
    private final Map<Integer, Bahan> mapBahan = new HashMap<>();

    // ===== Komponen Resep =====
    private JTextField txtIdResep;
    private JTextField txtNamaResep;
    private JTextArea txtDeskripsi;
    private JTextArea txtCaraMemasak;
    private JTextField txtCari;
    private JTable tblResep;
    private DefaultTableModel modelResep;
    private TableRowSorter<DefaultTableModel> sorterResep;

    // ===== Komponen Detail Resep =====
    private JLabel lblResepTerpilih;
    private JComboBox<BahanItem> cmbBahan;
    private JSpinner spnJumlah;
    private JTable tblDetail;
    private DefaultTableModel modelDetail;

    public FormResep() {
        initComponents();
        muatBahan();
        tampilResep();
        setSize(1100, 700);
        setLocationRelativeTo(null);
    }

    // =====================================================================
    // TAMPILAN
    // =====================================================================
    private void initComponents() {
        setTitle("DapurKos - Data Resep");
        // DISPOSE supaya saat ditutup hanya halaman ini yang tertutup (Dashboard tetap ada)
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel judul = new JLabel("Data Resep");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        root.add(judul, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                buatPanelResep(), buatPanelDetail());
        split.setResizeWeight(0.55);
        split.setBorder(null);
        root.add(split, BorderLayout.CENTER);

        setContentPane(root);
    }

    private JPanel buatPanelResep() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        // ----- Form input -----
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Resep"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.anchor = GridBagConstraints.NORTHWEST;

        txtIdResep = new JTextField();
        txtIdResep.setEditable(false);
        txtIdResep.setBackground(new Color(235, 235, 235));
        txtNamaResep = new JTextField();
        txtDeskripsi = new JTextArea(3, 20);
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);
        txtCaraMemasak = new JTextArea(4, 20);
        txtCaraMemasak.setLineWrap(true);
        txtCaraMemasak.setWrapStyleWord(true);

        tambahBaris(form, g, 0, "ID Resep", txtIdResep);
        tambahBaris(form, g, 1, "Nama Resep", txtNamaResep);
        JScrollPane spDeskripsi = new JScrollPane(txtDeskripsi);
        spDeskripsi.setPreferredSize(new Dimension(300, 60));
        spDeskripsi.setMinimumSize(new Dimension(200, 60));
        JScrollPane spCara = new JScrollPane(txtCaraMemasak);
        spCara.setPreferredSize(new Dimension(300, 90));
        spCara.setMinimumSize(new Dimension(200, 90));

        tambahBaris(form, g, 2, "Deskripsi", spDeskripsi);
        tambahBaris(form, g, 3, "Cara Memasak", spCara);

        // ----- Tombol -----
        JPanel tombol = new JPanel(new GridLayout(1, 4, 6, 0));
        tombol.setPreferredSize(new Dimension(420, 30));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        btnTambah.addActionListener(e -> tambahResep());
        btnUbah.addActionListener(e -> ubahResep());
        btnHapus.addActionListener(e -> hapusResep());
        btnBersih.addActionListener(e -> bersihkanForm());
        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersih);

        g.gridx = 1; g.gridy = 4; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        form.add(tombol, g);

        // ----- Pencarian + tabel -----
        JPanel bawah = new JPanel(new BorderLayout(6, 6));
        bawah.setBorder(BorderFactory.createTitledBorder("Daftar Resep"));

        JPanel cari = new JPanel(new BorderLayout(6, 0));
        txtCari = new JTextField();
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> {
            txtCari.setText("");
            tampilResep();
        });
        cari.add(new JLabel("Cari resep:"), BorderLayout.WEST);
        cari.add(txtCari, BorderLayout.CENTER);
        cari.add(btnRefresh, BorderLayout.EAST);

        modelResep = new DefaultTableModel(
                new Object[]{"ID", "Nama Resep", "Deskripsi", "Cara Memasak"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblResep = new JTable(modelResep);
        tblResep.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblResep.getColumnModel().getColumn(0).setMaxWidth(50);
        // kolom "Cara Memasak" disembunyikan dari tabel (tetap disimpan di model)
        tblResep.removeColumn(tblResep.getColumnModel().getColumn(3));
        sorterResep = new TableRowSorter<>(modelResep);
        tblResep.setRowSorter(sorterResep);
        tblResep.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihResepDariTabel();
            }
        });

        // Pencarian langsung saat mengetik
        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { cariResep(); }
            @Override public void removeUpdate(DocumentEvent e) { cariResep(); }
            @Override public void changedUpdate(DocumentEvent e) { cariResep(); }
        });

        bawah.add(cari, BorderLayout.NORTH);
        bawah.add(new JScrollPane(tblResep), BorderLayout.CENTER);

        panel.add(form, BorderLayout.NORTH);
        panel.add(bawah, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelDetail() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Detail Resep (Bahan yang Dibutuhkan)"));

        lblResepTerpilih = new JLabel("Pilih resep di tabel sebelah kiri");
        lblResepTerpilih.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPanel input = new JPanel(new GridLayout(2, 1, 0, 2));
        JPanel baris1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        JPanel baris2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        cmbBahan = new JComboBox<>();
        cmbBahan.setPreferredSize(new Dimension(200, 26));
        spnJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 100000, 1));
        spnJumlah.setPreferredSize(new Dimension(80, 26));
        JButton btnTambahBahan = new JButton("Tambah Bahan");
        JButton btnHapusBahan = new JButton("Hapus Bahan");
        btnTambahBahan.addActionListener(e -> tambahDetail());
        btnHapusBahan.addActionListener(e -> hapusDetail());
        baris1.add(new JLabel("Bahan:"));
        baris1.add(cmbBahan);
        baris1.add(new JLabel("Jumlah:"));
        baris1.add(spnJumlah);
        baris2.add(btnTambahBahan);
        baris2.add(btnHapusBahan);
        input.add(baris1);
        input.add(baris2);

        JPanel atas = new JPanel(new BorderLayout(4, 4));
        atas.add(lblResepTerpilih, BorderLayout.NORTH);
        atas.add(input, BorderLayout.CENTER);

        modelDetail = new DefaultTableModel(
                new Object[]{"ID Detail", "Nama Bahan", "Jumlah", "Satuan"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDetail = new JTable(modelDetail);
        tblDetail.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(atas, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblDetail), BorderLayout.CENTER);
        return panel;
    }

    private void tambahBaris(JPanel form, GridBagConstraints g, int baris,
                             String label, java.awt.Component komponen) {
        g.gridx = 0; g.gridy = baris; g.weightx = 0; g.fill = GridBagConstraints.NONE;
        form.add(new JLabel(label), g);
        g.gridx = 1; g.weightx = 1; g.fill = GridBagConstraints.HORIZONTAL;
        form.add(komponen, g);
    }

    // =====================================================================
    // RESEP (ResepDAO)
    // =====================================================================
    private void tampilResep() {
        modelResep.setRowCount(0);
        ArrayList<Resep> daftar = resepDAO.tampilResep();
        for (Resep r : daftar) {
            modelResep.addRow(new Object[]{
                r.getIdResep(), r.getNamaResep(), r.getDeskripsi(), r.getCaraMemasak()
            });
        }
    }

    private void tambahResep() {
        if (!validasiForm()) {
            return;
        }
        Resep resep = new Resep();
        resep.setNamaResep(txtNamaResep.getText().trim());
        resep.setDeskripsi(txtDeskripsi.getText().trim());
        resep.setCaraMemasak(txtCaraMemasak.getText().trim());

        if (resepDAO.tambahResep(resep)) {
            JOptionPane.showMessageDialog(this, "Resep berhasil ditambahkan.");
            tampilResep();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubahResep() {
        if (txtIdResep.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih resep yang mau diubah di tabel dulu.");
            return;
        }
        if (!validasiForm()) {
            return;
        }
        Resep resep = new Resep(
                Integer.parseInt(txtIdResep.getText()),
                txtNamaResep.getText().trim(),
                txtDeskripsi.getText().trim(),
                txtCaraMemasak.getText().trim()
        );

        if (resepDAO.ubahResep(resep)) {
            JOptionPane.showMessageDialog(this, "Resep berhasil diubah.");
            tampilResep();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusResep() {
        if (txtIdResep.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih resep yang mau dihapus di tabel dulu.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus resep \"" + txtNamaResep.getText() + "\" beserta detail bahannya?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        int idResep = Integer.parseInt(txtIdResep.getText());

        // Hapus detail resep dulu supaya tidak bentrok dengan foreign key
        for (DetailResep d : detailDAO.tampilDetail(idResep)) {
            detailDAO.hapusDetail(d.getIdDetail());
        }

        if (resepDAO.hapusResep(idResep)) {
            JOptionPane.showMessageDialog(this, "Resep berhasil dihapus.");
            tampilResep();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cariResep() {
        String kata = txtCari.getText().trim();
        if (kata.isEmpty()) {
            sorterResep.setRowFilter(null);
        } else {
            // (?i) = tidak membedakan huruf besar/kecil, kolom 1 = Nama Resep
            sorterResep.setRowFilter(RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(kata), 1));
        }
    }

    private void pilihResepDariTabel() {
        int barisView = tblResep.getSelectedRow();
        if (barisView < 0) {
            return;
        }
        int baris = tblResep.convertRowIndexToModel(barisView);
        txtIdResep.setText(String.valueOf(modelResep.getValueAt(baris, 0)));
        txtNamaResep.setText(String.valueOf(modelResep.getValueAt(baris, 1)));
        txtDeskripsi.setText(nilai(modelResep.getValueAt(baris, 2)));
        txtCaraMemasak.setText(nilai(modelResep.getValueAt(baris, 3)));

        lblResepTerpilih.setText("Resep: " + txtNamaResep.getText());
        tampilDetail();
    }

    private boolean validasiForm() {
        if (txtNamaResep.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama resep wajib diisi.");
            txtNamaResep.requestFocus();
            return false;
        }
        return true;
    }

    private void bersihkanForm() {
        txtIdResep.setText("");
        txtNamaResep.setText("");
        txtDeskripsi.setText("");
        txtCaraMemasak.setText("");
        tblResep.clearSelection();
        modelDetail.setRowCount(0);
        lblResepTerpilih.setText("Pilih resep di tabel sebelah kiri");
    }

    // =====================================================================
    // DETAIL RESEP (DetailResepDAO + BahanDAO)
    // =====================================================================
    private void muatBahan() {
        mapBahan.clear();
        cmbBahan.removeAllItems();
        for (Bahan b : bahanDAO.tampilBahan()) {
            mapBahan.put(b.getIdBahan(), b);
            cmbBahan.addItem(new BahanItem(b));
        }
    }

    private void tampilDetail() {
        modelDetail.setRowCount(0);
        if (txtIdResep.getText().isEmpty()) {
            return;
        }
        muatBahan(); // ambil ulang, siapa tahu ada bahan baru dari halaman Data Bahan
        int idResep = Integer.parseInt(txtIdResep.getText());
        for (DetailResep d : detailDAO.tampilDetail(idResep)) {
            Bahan b = mapBahan.get(d.getIdBahan());
            modelDetail.addRow(new Object[]{
                d.getIdDetail(),
                b != null ? b.getNamaBahan() : "(bahan id " + d.getIdBahan() + ")",
                d.getJumlahDibutuhkan(),
                b != null ? b.getSatuan() : "-"
            });
        }
    }

    private void tambahDetail() {
        if (txtIdResep.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih resep dulu di tabel sebelah kiri.");
            return;
        }
        BahanItem item = (BahanItem) cmbBahan.getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Belum ada data bahan. Isi dulu di halaman Data Bahan.");
            return;
        }

        DetailResep detail = new DetailResep();
        detail.setIdResep(Integer.parseInt(txtIdResep.getText()));
        detail.setIdBahan(item.bahan.getIdBahan());
        detail.setJumlahDibutuhkan((Integer) spnJumlah.getValue());

        if (detailDAO.tambahDetail(detail)) {
            tampilDetail();
            spnJumlah.setValue(1);
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan bahan ke resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusDetail() {
        int baris = tblDetail.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih bahan yang mau dihapus di tabel detail.");
            return;
        }
        int idDetail = (Integer) modelDetail.getValueAt(baris, 0);
        if (detailDAO.hapusDetail(idDetail)) {
            tampilDetail();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus bahan dari resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static String nilai(Object o) {
        return o == null ? "" : o.toString();
    }

    /** Pembungkus Bahan untuk ComboBox, supaya yang tampil nama bahannya. */
    private static class BahanItem {
        final Bahan bahan;

        BahanItem(Bahan bahan) {
            this.bahan = bahan;
        }

        @Override
        public String toString() {
            return bahan.getNamaBahan() + " (" + bahan.getSatuan() + ")";
        }
    }

    // Untuk mencoba halaman ini sendiri: klik kanan FormResep.java -> Run File
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormResep().setVisible(true));
    }
}
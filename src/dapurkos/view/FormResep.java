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
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SpinnerNumberModel;
import javax.swing.JSpinner;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * Halaman Cari Resep (bagian Moe).
 * Halaman referensi masakan: pengguna mencari resep, lalu melihat
 * bahan yang dibutuhkan dan cara memasaknya.
 * Tersedia juga CRUD resep (Tambah, Ubah, Hapus) dan bahan per resep.
 *
 * Dibuka dari halaman Data Bahan / Dashboard dengan:
 *     new FormResep().setVisible(true);
 *
 * Hanya memakai method yang sudah ada:
 *  - ResepDAO: tampilResep(), tambahResep(), ubahResep(), hapusResep()
 *  - DetailResepDAO: tampilDetail(), tambahDetail(), hapusDetail()
 *  - BahanDAO: tampilBahan()
 */
public class FormResep extends javax.swing.JFrame {

    // Warna disamakan dengan Dashboard
    private static final Color HIJAU_GELAP = new Color(24, 56, 45);
    private static final Color HIJAU_TERANG = new Color(243, 246, 243);
    private static final Color HIJAU_MUDA = new Color(232, 242, 235);
    private static final Color GARIS = new Color(220, 230, 222);
    private static final Color TEKS_JUDUL = new Color(75, 95, 80);
    private static final Color TEKS_ABU = new Color(100, 115, 105);
    private static final Color MERAH = new Color(150, 55, 55);

    private final ResepDAO resepDAO = new ResepDAO();
    private final DetailResepDAO detailDAO = new DetailResepDAO();
    private final BahanDAO bahanDAO = new BahanDAO();

    // id_bahan -> Bahan, untuk menampilkan nama & satuan bahan
    private final Map<Integer, Bahan> mapBahan = new HashMap<>();

    // Kolom tabel resep. Yang tampil hanya Nama Resep & Deskripsi,
    // kolom lain disimpan tersembunyi (ID tidak ditampilkan ke pengguna).
    private static final int KOL_ID = 0;
    private static final int KOL_NAMA = 1;
    private static final int KOL_DESKRIPSI = 2;
    private static final int KOL_CARA = 3;
    private static final int KOL_BAHAN = 4; // daftar nama bahan, untuk pencarian

    private JTextField txtCari;
    private JLabel lblJumlahResep;
    private JTable tblResep;
    private DefaultTableModel modelResep;
    private TableRowSorter<DefaultTableModel> sorterResep;

    private JLabel lblNamaResep;
    private JTextArea txtDeskripsi;
    private JTable tblBahan;
    private DefaultTableModel modelBahan;
    private JTextArea txtCaraMemasak;
    private JComboBox<BahanItem> cmbBahan;
    private JSpinner spnJumlah;

    public FormResep() {
        initComponents();
        muatData();
        setSize(1100, 700);
        setLocationRelativeTo(null);
    }

    // =====================================================================
    // TAMPILAN
    // =====================================================================
    private void initComponents() {
        setTitle("DapurKos - Cari Resep");
        // DISPOSE: saat ditutup hanya halaman ini yang tertutup
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBackground(HIJAU_TERANG);
        root.setBorder(BorderFactory.createEmptyBorder(22, 30, 20, 30));

        root.add(buatHeader(), BorderLayout.NORTH);

        JPanel isi = new JPanel(new GridBagLayout());
        isi.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.BOTH;
        g.weighty = 1;
        g.gridx = 0; g.weightx = 0.4; g.insets = new Insets(0, 0, 0, 14);
        isi.add(buatPanelDaftar(), g);
        g.gridx = 1; g.weightx = 0.6; g.insets = new Insets(0, 0, 0, 0);
        isi.add(buatPanelDetail(), g);
        root.add(isi, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bawah.setOpaque(false);
        JButton btnKembali = buatTombol("Kembali", HIJAU_GELAP, Color.WHITE);
        btnKembali.addActionListener(e -> dispose());
        bawah.add(btnKembali);
        root.add(bawah, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JPanel buatHeader() {
        JPanel header = new JPanel(new BorderLayout(10, 14));
        header.setOpaque(false);

        JPanel judul = new JPanel();
        judul.setOpaque(false);
        judul.setLayout(new BoxLayout(judul, BoxLayout.Y_AXIS));
        JLabel lblJudul = new JLabel("Cari Resep Masakan");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 27));
        lblJudul.setForeground(HIJAU_GELAP);
        JLabel lblSub = new JLabel("Ide masakan rumahan & anak kos, lengkap dengan bahan dan cara memasaknya.");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(TEKS_ABU);
        judul.add(lblJudul);
        judul.add(lblSub);

        JPanel cari = new JPanel(new BorderLayout(10, 0));
        cari.setOpaque(false);
        txtCari = new JTextField();
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtCari.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        txtCari.setToolTipText("Ketik nama masakan atau nama bahan, misalnya: telur, tempe, mie");
        JButton btnSemua = buatTombol("Tampilkan Semua", HIJAU_MUDA, HIJAU_GELAP);
        btnSemua.addActionListener(e -> {
            txtCari.setText("");
            muatData();
        });
        JLabel lblCari = new JLabel("Cari resep / bahan:");
        lblCari.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblCari.setForeground(HIJAU_GELAP);
        cari.add(lblCari, BorderLayout.WEST);
        cari.add(txtCari, BorderLayout.CENTER);
        cari.add(btnSemua, BorderLayout.EAST);

        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { cariResep(); }
            @Override public void removeUpdate(DocumentEvent e) { cariResep(); }
            @Override public void changedUpdate(DocumentEvent e) { cariResep(); }
        });

        header.add(judul, BorderLayout.NORTH);
        header.add(cari, BorderLayout.CENTER);
        return header;
    }

    private JPanel buatPanelDaftar() {
        JPanel panel = buatKartu("Daftar Resep");

        modelResep = new DefaultTableModel(
                new Object[]{"ID", "Nama Resep", "Deskripsi", "Cara Memasak", "Bahan"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblResep = new JTable(modelResep);
        tblResep.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        gayaTabel(tblResep);

        // Sembunyikan kolom ID, Cara Memasak, dan Bahan dari tampilan
        // (dihapus dari belakang supaya urutan indeks tidak bergeser)
        tblResep.removeColumn(tblResep.getColumnModel().getColumn(KOL_BAHAN));
        tblResep.removeColumn(tblResep.getColumnModel().getColumn(KOL_CARA));
        tblResep.removeColumn(tblResep.getColumnModel().getColumn(KOL_ID));

        sorterResep = new TableRowSorter<>(modelResep);
        tblResep.setRowSorter(sorterResep);
        tblResep.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanResepTerpilih();
            }
        });

        lblJumlahResep = new JLabel(" ");
        lblJumlahResep.setForeground(TEKS_ABU);
        lblJumlahResep.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JPanel tombol = new JPanel(new GridLayout(1, 3, 8, 0));
        tombol.setOpaque(false);
        JButton btnTambah = buatTombol("Tambah Resep", HIJAU_GELAP, Color.WHITE);
        JButton btnUbah = buatTombol("Ubah Resep", HIJAU_MUDA, HIJAU_GELAP);
        JButton btnHapus = buatTombol("Hapus Resep", MERAH, Color.WHITE);
        btnTambah.addActionListener(e -> tambahResep());
        btnUbah.addActionListener(e -> ubahResep());
        btnHapus.addActionListener(e -> hapusResep());
        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);

        JPanel bawah = new JPanel(new BorderLayout(4, 6));
        bawah.setOpaque(false);
        bawah.add(tombol, BorderLayout.NORTH);
        bawah.add(lblJumlahResep, BorderLayout.SOUTH);

        panel.add(scrollTabel(tblResep), BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelDetail() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setOpaque(false);

        // ----- Nama + deskripsi -----
        JPanel atas = new JPanel(new BorderLayout(4, 6));
        atas.setBackground(Color.WHITE);
        atas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)));
        lblNamaResep = new JLabel("Pilih resep di sebelah kiri");
        lblNamaResep.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblNamaResep.setForeground(HIJAU_GELAP);
        txtDeskripsi = buatAreaBaca();
        txtDeskripsi.setForeground(TEKS_ABU);
        txtDeskripsi.setBorder(null);
        atas.add(lblNamaResep, BorderLayout.NORTH);
        atas.add(txtDeskripsi, BorderLayout.CENTER);

        // ----- Bahan yang dibutuhkan -----
        JPanel panelBahan = buatKartu("Bahan yang Dibutuhkan");
        modelBahan = new DefaultTableModel(new Object[]{"Nama Bahan", "Jumlah", "Satuan", "ID Detail"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblBahan = new JTable(modelBahan);
        // kolom ID Detail disembunyikan (hanya dipakai untuk Hapus Bahan)
        tblBahan.removeColumn(tblBahan.getColumnModel().getColumn(3));
        gayaTabel(tblBahan);
        tblBahan.setRowSelectionAllowed(true);
        tblBahan.setFocusable(true);
        tblBahan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel inputBahan = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        inputBahan.setOpaque(false);
        cmbBahan = new JComboBox<>();
        cmbBahan.setPreferredSize(new Dimension(160, 28));
        spnJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 100000, 1));
        spnJumlah.setPreferredSize(new Dimension(56, 28));
        JButton btnTambahBahan = buatTombol("Tambah Bahan", HIJAU_GELAP, Color.WHITE);
        JButton btnHapusBahan = buatTombol("Hapus Bahan", MERAH, Color.WHITE);
        btnTambahBahan.addActionListener(e -> tambahDetail());
        btnHapusBahan.addActionListener(e -> hapusDetail());
        inputBahan.add(cmbBahan);
        JLabel lblJml = new JLabel("Jumlah:");
        lblJml.setForeground(TEKS_JUDUL);
        inputBahan.add(lblJml);
        inputBahan.add(spnJumlah);
        inputBahan.add(btnTambahBahan);

        // tombol Hapus Bahan diletakkan di kanan judul kartu supaya tidak terpotong
        java.awt.Component judulBahan = ((BorderLayout) panelBahan.getLayout())
                .getLayoutComponent(BorderLayout.NORTH);
        JPanel kepalaBahan = new JPanel(new BorderLayout());
        kepalaBahan.setOpaque(false);
        kepalaBahan.add(judulBahan, BorderLayout.WEST);
        kepalaBahan.add(btnHapusBahan, BorderLayout.EAST);
        panelBahan.add(kepalaBahan, BorderLayout.NORTH);

        panelBahan.add(scrollTabel(tblBahan), BorderLayout.CENTER);
        panelBahan.add(inputBahan, BorderLayout.SOUTH);

        // ----- Cara memasak -----
        JPanel panelCara = buatKartu("Cara Memasak");
        txtCaraMemasak = buatAreaBaca();
        txtCaraMemasak.setOpaque(true);
        txtCaraMemasak.setBackground(Color.WHITE);
        txtCaraMemasak.setForeground(new Color(40, 50, 45));
        txtCaraMemasak.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        JScrollPane spCara = new JScrollPane(txtCaraMemasak);
        spCara.setBorder(null);
        panelCara.add(spCara, BorderLayout.CENTER);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.BOTH;
        g.weightx = 1;
        g.gridy = 0; g.weighty = 0.58; g.insets = new Insets(0, 0, 12, 0);
        tengah.add(panelBahan, g);
        g.gridy = 1; g.weighty = 0.42; g.insets = new Insets(0, 0, 0, 0);
        tengah.add(panelCara, g);

        panel.add(atas, BorderLayout.NORTH);
        panel.add(tengah, BorderLayout.CENTER);
        panel.setMinimumSize(new Dimension(400, 300));
        return panel;
    }

    /** Kartu putih bergaris dengan judul, gaya sama seperti kartu di Dashboard. */
    private JPanel buatKartu(String judul) {
        JPanel kartu = new JPanel(new BorderLayout(6, 10));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        JLabel lbl = new JLabel(judul);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lbl.setForeground(HIJAU_GELAP);
        kartu.add(lbl, BorderLayout.NORTH);
        return kartu;
    }

    /** Tombol datar berwarna, gaya sama seperti tombol di Dashboard. */
    private JButton buatTombol(String teks, Color latar, Color tulisan) {
        JButton b = new JButton(teks);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBackground(latar);
        b.setForeground(tulisan);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));
        b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return b;
    }

    /** Gaya tabel: header hijau gelap, baris putih, pilihan hijau muda. */
    private void gayaTabel(JTable t) {
        t.setRowHeight(28);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setForeground(new Color(40, 50, 45));
        t.setBackground(Color.WHITE);
        t.setGridColor(GARIS);
        t.setShowVerticalLines(false);
        t.setSelectionBackground(HIJAU_MUDA);
        t.setSelectionForeground(HIJAU_GELAP);
        t.getTableHeader().setReorderingAllowed(false);
        // renderer sendiri supaya warna header tetap tampil di semua tema
        javax.swing.table.DefaultTableCellRenderer header = new javax.swing.table.DefaultTableCellRenderer();
        header.setBackground(HIJAU_GELAP);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        for (int i = 0; i < t.getColumnModel().getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setHeaderRenderer(header);
        }
    }

    private JScrollPane scrollTabel(JTable t) {
        JScrollPane sp = new JScrollPane(t);
        sp.setBorder(BorderFactory.createLineBorder(GARIS));
        sp.getViewport().setBackground(Color.WHITE);
        return sp;
    }

    /** JTextArea yang hanya untuk dibaca (tidak bisa diketik pengguna). */
    private JTextArea buatAreaBaca() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setOpaque(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return area;
    }

    // =====================================================================
    // DATA
    // =====================================================================
    private void muatData() {
        muatData(-1);
    }

    /** Muat ulang data, lalu pilih resep dengan id tertentu (-1 = baris pertama). */
    private void muatData(int idDipilih) {
        // Bahan dimuat dulu supaya nama & satuannya bisa ditampilkan
        mapBahan.clear();
        cmbBahan.removeAllItems();
        for (Bahan b : bahanDAO.tampilBahan()) {
            mapBahan.put(b.getIdBahan(), b);
            cmbBahan.addItem(new BahanItem(b));
        }

        modelResep.setRowCount(0);
        ArrayList<Resep> daftar = resepDAO.tampilResep();
        for (Resep r : daftar) {
            modelResep.addRow(new Object[]{
                r.getIdResep(),
                r.getNamaResep(),
                r.getDeskripsi(),
                r.getCaraMemasak(),
                daftarNamaBahan(r.getIdResep())
            });
        }

        cariResep();
        if (idDipilih != -1) {
            pilihResep(idDipilih);
        }
    }

    private void pilihResep(int idResep) {
        for (int i = 0; i < tblResep.getRowCount(); i++) {
            int baris = tblResep.convertRowIndexToModel(i);
            if ((Integer) modelResep.getValueAt(baris, KOL_ID) == idResep) {
                tblResep.setRowSelectionInterval(i, i);
                tblResep.scrollRectToVisible(tblResep.getCellRect(i, 0, true));
                return;
            }
        }
    }

    /** id resep yang sedang dipilih, atau -1 kalau belum ada yang dipilih. */
    private int idResepTerpilih() {
        int barisView = tblResep.getSelectedRow();
        if (barisView < 0) {
            return -1;
        }
        return (Integer) modelResep.getValueAt(tblResep.convertRowIndexToModel(barisView), KOL_ID);
    }

    /** Gabungan nama bahan sebuah resep, dipakai agar resep bisa dicari lewat bahan. */
    private String daftarNamaBahan(int idResep) {
        StringBuilder sb = new StringBuilder();
        for (DetailResep d : detailDAO.tampilDetail(idResep)) {
            Bahan b = mapBahan.get(d.getIdBahan());
            if (b != null) {
                sb.append(b.getNamaBahan()).append(' ');
            }
        }
        return sb.toString();
    }

    private void cariResep() {
        String kata = txtCari.getText().trim();
        if (kata.isEmpty()) {
            sorterResep.setRowFilter(null);
        } else {
            // Cari di nama resep, deskripsi, dan nama bahan (tidak membedakan huruf besar/kecil)
            sorterResep.setRowFilter(RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(kata),
                    KOL_NAMA, KOL_DESKRIPSI, KOL_BAHAN));
        }
        perbaruiJumlah();
        if (tblResep.getRowCount() > 0) {
            tblResep.setRowSelectionInterval(0, 0);
        } else {
            kosongkanDetail();
            if (kata.isEmpty()) {
                lblNamaResep.setText("Belum ada resep");
                txtDeskripsi.setText("Klik \"Tambah Resep\" untuk menambahkan resep pertama.");
            } else {
                lblNamaResep.setText("Resep tidak ditemukan");
                txtDeskripsi.setText("Coba kata lain, misalnya nama bahan seperti \"telur\" atau \"tempe\".");
            }
        }
    }

    private void tampilkanResepTerpilih() {
        int barisView = tblResep.getSelectedRow();
        if (barisView < 0) {
            return;
        }
        int baris = tblResep.convertRowIndexToModel(barisView);
        int idResep = (Integer) modelResep.getValueAt(baris, KOL_ID);

        lblNamaResep.setText(nilai(modelResep.getValueAt(baris, KOL_NAMA)));
        txtDeskripsi.setText(nilai(modelResep.getValueAt(baris, KOL_DESKRIPSI)));
        txtCaraMemasak.setText(nilai(modelResep.getValueAt(baris, KOL_CARA)));
        txtCaraMemasak.setCaretPosition(0);

        modelBahan.setRowCount(0);
        for (DetailResep d : detailDAO.tampilDetail(idResep)) {
            Bahan b = mapBahan.get(d.getIdBahan());
            modelBahan.addRow(new Object[]{
                b != null ? b.getNamaBahan() : "(bahan tidak ditemukan)",
                d.getJumlahDibutuhkan(),
                b != null ? b.getSatuan() : "-",
                d.getIdDetail()
            });
        }
    }

    // =====================================================================
    // CRUD RESEP (ResepDAO)
    // =====================================================================
    private void tambahResep() {
        Resep resep = formResep("Tambah Resep", new Resep(0, "", "", ""));
        if (resep == null) {
            return;
        }
        if (resepDAO.tambahResep(resep)) {
            txtCari.setText("");
            muatData();
            // pilih resep baru (ID terbesar), supaya bahannya bisa langsung ditambahkan
            int idBaru = -1;
            for (int i = 0; i < modelResep.getRowCount(); i++) {
                idBaru = Math.max(idBaru, (Integer) modelResep.getValueAt(i, KOL_ID));
            }
            pilihResep(idBaru);
            JOptionPane.showMessageDialog(this,
                    "Resep berhasil ditambahkan.\nSekarang tambahkan bahan-bahannya di bagian \"Bahan yang Dibutuhkan\".");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubahResep() {
        int idResep = idResepTerpilih();
        if (idResep == -1) {
            JOptionPane.showMessageDialog(this, "Pilih resep yang mau diubah dulu.");
            return;
        }
        int baris = tblResep.convertRowIndexToModel(tblResep.getSelectedRow());
        Resep lama = new Resep(idResep,
                nilai(modelResep.getValueAt(baris, KOL_NAMA)),
                nilai(modelResep.getValueAt(baris, KOL_DESKRIPSI)),
                nilai(modelResep.getValueAt(baris, KOL_CARA)));

        Resep resep = formResep("Ubah Resep", lama);
        if (resep == null) {
            return;
        }
        resep.setIdResep(idResep);
        if (resepDAO.ubahResep(resep)) {
            muatData(idResep);
            JOptionPane.showMessageDialog(this, "Resep berhasil diubah.");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusResep() {
        int idResep = idResepTerpilih();
        if (idResep == -1) {
            JOptionPane.showMessageDialog(this, "Pilih resep yang mau dihapus dulu.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus resep \"" + lblNamaResep.getText() + "\"?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }
        // Hapus bahan-bahan resep dulu supaya tidak bentrok dengan foreign key
        for (DetailResep d : detailDAO.tampilDetail(idResep)) {
            detailDAO.hapusDetail(d.getIdDetail());
        }
        if (resepDAO.hapusResep(idResep)) {
            muatData();
            JOptionPane.showMessageDialog(this, "Resep berhasil dihapus.");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Menampilkan form isian resep dalam jendela kecil (tanpa ID).
     * Mengembalikan Resep berisi data yang diisi, atau null kalau dibatalkan.
     */
    private Resep formResep(String judul, Resep awal) {
        JTextField txtNama = new JTextField(awal.getNamaResep(), 30);
        JTextArea txtDesk = new JTextArea(awal.getDeskripsi(), 3, 30);
        JTextArea txtCara = new JTextArea(awal.getCaraMemasak(), 8, 30);
        for (JTextArea a : new JTextArea[]{txtDesk, txtCara}) {
            a.setLineWrap(true);
            a.setWrapStyleWord(true);
        }

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.NORTHWEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.gridy = 0; form.add(new JLabel("Nama Resep"), g);
        g.gridx = 1; form.add(txtNama, g);
        g.gridx = 0; g.gridy = 1; form.add(new JLabel("Deskripsi"), g);
        g.gridx = 1; form.add(new JScrollPane(txtDesk), g);
        g.gridx = 0; g.gridy = 2; form.add(new JLabel("Cara Memasak"), g);
        g.gridx = 1; form.add(new JScrollPane(txtCara), g);
        g.gridx = 1; g.gridy = 3;
        JLabel tips = new JLabel("Tips: tulis tiap langkah di baris baru (1. ..., 2. ...)");
        tips.setForeground(new Color(110, 110, 110));
        form.add(tips, g);

        while (true) {
            int hasil = JOptionPane.showConfirmDialog(this, form, judul,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (hasil != JOptionPane.OK_OPTION) {
                return null;
            }
            if (txtNama.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama resep wajib diisi.");
                continue;
            }
            return new Resep(0, txtNama.getText().trim(),
                    txtDesk.getText().trim(), txtCara.getText().trim());
        }
    }

    // =====================================================================
    // BAHAN PER RESEP (DetailResepDAO)
    // =====================================================================
    private void tambahDetail() {
        int idResep = idResepTerpilih();
        if (idResep == -1) {
            JOptionPane.showMessageDialog(this, "Pilih resep dulu di daftar sebelah kiri.");
            return;
        }
        BahanItem item = (BahanItem) cmbBahan.getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Belum ada data bahan. Isi dulu di halaman Data Bahan.");
            return;
        }
        DetailResep detail = new DetailResep();
        detail.setIdResep(idResep);
        detail.setIdBahan(item.bahan.getIdBahan());
        detail.setJumlahDibutuhkan((Integer) spnJumlah.getValue());

        if (detailDAO.tambahDetail(detail)) {
            spnJumlah.setValue(1);
            muatData(idResep);
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan bahan ke resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusDetail() {
        int idResep = idResepTerpilih();
        int baris = tblBahan.getSelectedRow();
        if (idResep == -1 || baris < 0) {
            JOptionPane.showMessageDialog(this, "Klik dulu bahan yang mau dihapus di tabel bahan.");
            return;
        }
        int idDetail = (Integer) modelBahan.getValueAt(baris, 3);
        if (detailDAO.hapusDetail(idDetail)) {
            muatData(idResep);
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus bahan dari resep.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void kosongkanDetail() {
        lblNamaResep.setText("Pilih resep di sebelah kiri");
        txtDeskripsi.setText("");
        txtCaraMemasak.setText("");
        modelBahan.setRowCount(0);
    }

    private void perbaruiJumlah() {
        lblJumlahResep.setText(tblResep.getRowCount() + " resep ditampilkan");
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
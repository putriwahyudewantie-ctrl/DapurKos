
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class FormDetailResep extends JFrame {

    private static final Color HIJAU_GELAP =
            new Color(24, 56, 45);

    private static final Color HIJAU_TERANG =
            new Color(243, 246, 243);

    private static final Color HIJAU_MUDA =
            new Color(232, 242, 235);

    private static final Color GARIS =
            new Color(220, 230, 222);

    private static final Color TEKS_ABU =
            new Color(100, 115, 105);

    // Menggunakan DAO yang sudah tersedia
    private final ResepDAO resepDAO = new ResepDAO();
    private final DetailResepDAO detailDAO = new DetailResepDAO();
    private final BahanDAO bahanDAO = new BahanDAO();

    private final Map<Integer, Bahan> mapBahan =
            new HashMap<>();

    private JComboBox<ResepItem> cmbResep;
    private JLabel lblNamaResep;
    private JTextArea txtDeskripsi;
    private JTextArea txtCaraMemasak;

    private JTable tblBahan;
    private DefaultTableModel modelBahan;

    public FormDetailResep() {
        initComponents();
        muatData();

        setSize(1000, 700);
        setLocationRelativeTo(null);
    }

    // =========================================
    // TAMPILAN UTAMA
    // =========================================

    private void initComponents() {

        setTitle("DapurKos - Detail Resep");

        setDefaultCloseOperation(
                WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(
                new BorderLayout(15, 15));

        root.setBackground(HIJAU_TERANG);

        root.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 30, 20, 30));

        root.add(buatHeader(), BorderLayout.NORTH);

        JPanel isi = new JPanel();

        isi.setOpaque(false);

        isi.setLayout(
                new BoxLayout(isi, BoxLayout.Y_AXIS));

        isi.add(buatPanelInformasi());

        isi.add(Box.createVerticalStrut(12));

        isi.add(buatPanelBahan());

        isi.add(Box.createVerticalStrut(12));

        isi.add(buatPanelCaraMemasak());

        JScrollPane scrollIsi =
                new JScrollPane(isi);

        scrollIsi.setBorder(null);

        scrollIsi.getViewport()
                .setBackground(HIJAU_TERANG);

        scrollIsi.getVerticalScrollBar()
                .setUnitIncrement(16);

        root.add(scrollIsi, BorderLayout.CENTER);

        JPanel bawah = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        bawah.setOpaque(false);

        JButton btnKembali = buatTombol(
                "Kembali", HIJAU_GELAP, Color.WHITE);

        btnKembali.addActionListener(e -> dispose());

        bawah.add(btnKembali);

        root.add(bawah, BorderLayout.SOUTH);

        setContentPane(root);
    }

    // =========================================
    // HEADER
    // =========================================

    private JPanel buatHeader() {

        JPanel header = new JPanel(
                new BorderLayout(10, 12));

        header.setOpaque(false);

        JPanel judul = new JPanel();

        judul.setOpaque(false);

        judul.setLayout(
                new BoxLayout(judul, BoxLayout.Y_AXIS));

        JLabel lblJudul =
                new JLabel("Detail Resep");

        lblJudul.setFont(new Font(
                "Segoe UI", Font.BOLD, 27));

        lblJudul.setForeground(HIJAU_GELAP);

        JLabel lblSub = new JLabel(
                "Lihat informasi resep, bahan, dan cara memasak.");

        lblSub.setFont(new Font(
                "Segoe UI", Font.PLAIN, 14));

        lblSub.setForeground(TEKS_ABU);

        judul.add(lblJudul);
        judul.add(lblSub);

        JPanel pilihan = new JPanel(
                new BorderLayout(10, 0));

        pilihan.setOpaque(false);

        JLabel lblPilih =
                new JLabel("Pilih Resep:");

        lblPilih.setFont(new Font(
                "Segoe UI", Font.BOLD, 14));

        lblPilih.setForeground(HIJAU_GELAP);

        cmbResep = new JComboBox<>();

        cmbResep.setFont(new Font(
                "Segoe UI", Font.PLAIN, 14));

        cmbResep.setPreferredSize(
                new Dimension(300, 34));

        cmbResep.addActionListener(
                e -> tampilkanDetail());

        pilihan.add(lblPilih, BorderLayout.WEST);

        pilihan.add(cmbResep, BorderLayout.CENTER);

        header.add(judul, BorderLayout.NORTH);

        header.add(pilihan, BorderLayout.SOUTH);

        return header;
    }

    // =========================================
    // INFORMASI RESEP
    // =========================================

    private JPanel buatPanelInformasi() {

        JPanel panel =
                buatKartu("Informasi Resep");

        lblNamaResep = new JLabel(
                "Belum Ada Resep Dipilih");

        lblNamaResep.setFont(new Font(
                "Segoe UI", Font.BOLD, 22));

        lblNamaResep.setForeground(HIJAU_GELAP);

        txtDeskripsi = buatAreaBaca();

        JPanel isi = new JPanel(
                new BorderLayout(5, 10));

        isi.setOpaque(false);

        isi.add(lblNamaResep, BorderLayout.NORTH);

        isi.add(txtDeskripsi, BorderLayout.CENTER);

        panel.add(isi, BorderLayout.CENTER);

        return panel;
    }

    // =========================================
    // TABEL BAHAN
    // =========================================

    private JPanel buatPanelBahan() {

        JPanel panel =
                buatKartu("Bahan yang Dibutuhkan");

        modelBahan = new DefaultTableModel(
                new Object[]{
                    "No", "Nama Bahan",
                    "Jumlah", "Satuan"
                }, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        tblBahan = new JTable(modelBahan);

        tblBahan.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        gayaTabel(tblBahan);

        panel.add(
                scrollTabel(tblBahan),
                BorderLayout.CENTER);

        return panel;
    }

    // =========================================
    // CARA MEMASAK
    // =========================================

    private JPanel buatPanelCaraMemasak() {

        JPanel panel =
                buatKartu("Cara Memasak");

        txtCaraMemasak = buatAreaBaca();

        txtCaraMemasak.setOpaque(true);

        txtCaraMemasak.setBackground(Color.WHITE);

        txtCaraMemasak.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 8, 8, 8));

        panel.add(
                scrollArea(txtCaraMemasak),
                BorderLayout.CENTER);

        return panel;
    }

    // =========================================
    // KOMPONEN BANTUAN
    // =========================================

    private JPanel buatKartu(String judul) {

        JPanel kartu = new JPanel(
                new BorderLayout(8, 12));

        kartu.setBackground(Color.WHITE);

        kartu.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(GARIS),
                        BorderFactory.createEmptyBorder(
                                15, 18, 15, 18)));

        JLabel lbl = new JLabel(judul);

        lbl.setFont(new Font(
                "Segoe UI", Font.BOLD, 17));

        lbl.setForeground(HIJAU_GELAP);

        kartu.add(lbl, BorderLayout.NORTH);

        return kartu;
    }

    private JButton buatTombol(
            String teks, Color latar, Color tulisan) {

        JButton tombol = new JButton(teks);

        tombol.setFont(new Font(
                "Segoe UI", Font.BOLD, 13));

        tombol.setBackground(latar);

        tombol.setForeground(tulisan);

        tombol.setFocusPainted(false);

        tombol.setOpaque(true);

        tombol.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 16, 8, 16));

        return tombol;
    }

    private void gayaTabel(JTable tabel) {

        tabel.setRowHeight(30);

        tabel.setFont(new Font(
                "Segoe UI", Font.PLAIN, 13));

        tabel.setForeground(
                new Color(40, 50, 45));

        tabel.setBackground(Color.WHITE);

        tabel.setGridColor(GARIS);

        tabel.setShowVerticalLines(false);

        tabel.setSelectionBackground(HIJAU_MUDA);

        tabel.setSelectionForeground(HIJAU_GELAP);

        tabel.getTableHeader()
                .setReorderingAllowed(false);

        DefaultTableCellRenderer header =
                new DefaultTableCellRenderer();

        header.setBackground(HIJAU_GELAP);

        header.setForeground(Color.WHITE);

        header.setFont(new Font(
                "Segoe UI", Font.BOLD, 13));

        for (int i = 0;
                i < tabel.getColumnModel()
                        .getColumnCount(); i++) {

            tabel.getColumnModel()
                    .getColumn(i)
                    .setHeaderRenderer(header);
        }
    }

    private JScrollPane scrollTabel(JTable tabel) {

        JScrollPane scroll =
                new JScrollPane(tabel);

        scroll.setBorder(
                BorderFactory.createLineBorder(GARIS));

        scroll.getViewport()
                .setBackground(Color.WHITE);

        return scroll;
    }

    private JScrollPane scrollArea(JTextArea area) {

        JScrollPane scroll =
                new JScrollPane(area);

        scroll.setBorder(
                BorderFactory.createLineBorder(GARIS));

        scroll.setPreferredSize(
                new Dimension(500, 130));

        return scroll;
    }

    private JTextArea buatAreaBaca() {

        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setLineWrap(true);

        area.setWrapStyleWord(true);

        area.setFont(new Font(
                "Segoe UI", Font.PLAIN, 14));

        area.setForeground(
                new Color(40, 50, 45));

        area.setBackground(Color.WHITE);

        return area;
    }

    // =========================================
    // MEMUAT DATA DATABASE
    // =========================================

    private void muatData() {

        try {

            mapBahan.clear();

            ArrayList<Bahan> daftarBahan =
                    bahanDAO.tampilBahan();

            for (Bahan b : daftarBahan) {

                mapBahan.put(
                        b.getIdBahan(), b);
            }

            ArrayList<Resep> daftarResep =
                    resepDAO.tampilResep();

            DefaultComboBoxModel<ResepItem> modelCombo =
                    new DefaultComboBoxModel<>();

            for (Resep r : daftarResep) {

                modelCombo.addElement(
                        new ResepItem(r));
            }

            cmbResep.setModel(modelCombo);

            // Kondisi awal: belum ada resep dipilih
            cmbResep.setSelectedIndex(-1);

            tampilkanPlaceholder();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal memuat data: "
                    + ex.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================
    // TAMPILAN AWAL SEBELUM MEMILIH RESEP
    // =========================================

    private void tampilkanPlaceholder() {

        lblNamaResep.setText(
                "Belum Ada Resep Dipilih");

        if (cmbResep.getItemCount() == 0) {

            txtDeskripsi.setText(
                    "Belum ada data resep yang tersimpan. "
                    + "Silakan tambahkan resep melalui "
                    + "halaman Form Resep.");

            txtCaraMemasak.setText(
                    "Cara memasak akan ditampilkan "
                    + "setelah resep tersedia.");

        } else {

            txtDeskripsi.setText(
                    "Silakan pilih salah satu resep pada "
                    + "kotak pilihan di atas untuk melihat "
                    + "informasi lengkap resep.");

            txtCaraMemasak.setText(
                    "Cara memasak akan ditampilkan di sini "
                    + "setelah kamu memilih salah satu resep.");
        }

        txtDeskripsi.setCaretPosition(0);

        txtCaraMemasak.setCaretPosition(0);

        modelBahan.setRowCount(0);

        modelBahan.addRow(new Object[]{
            "-", "Pilih resep terlebih dahulu", "-", "-"
        });
    }

    // =========================================
    // MENAMPILKAN DETAIL RESEP
    // =========================================

    private void tampilkanDetail() {

        ResepItem item =
                (ResepItem) cmbResep.getSelectedItem();

        if (item == null) {

            tampilkanPlaceholder();

            return;
        }

        try {

            Resep resep = item.resep;

            lblNamaResep.setText(
                    resep.getNamaResep());

            txtDeskripsi.setText(
                    resep.getDeskripsi() == null
                    ? "" : resep.getDeskripsi());

            txtDeskripsi.setCaretPosition(0);

            txtCaraMemasak.setText(
                    resep.getCaraMemasak() == null
                    ? "" : resep.getCaraMemasak());

            txtCaraMemasak.setCaretPosition(0);

            modelBahan.setRowCount(0);

            ArrayList<DetailResep> daftarDetail =
                    detailDAO.tampilDetail(
                            resep.getIdResep());

            int nomor = 1;

            for (DetailResep d : daftarDetail) {

                Bahan bahan =
                        mapBahan.get(d.getIdBahan());

                String namaBahan = bahan != null
                        ? bahan.getNamaBahan()
                        : "(Bahan tidak ditemukan)";

                String satuan = bahan != null
                        ? bahan.getSatuan()
                        : "-";

                modelBahan.addRow(new Object[]{
                    nomor++,
                    namaBahan,
                    d.getJumlahDibutuhkan(),
                    satuan
                });
            }

            if (daftarDetail.isEmpty()) {

                modelBahan.addRow(new Object[]{
                    "-", "Belum ada bahan untuk resep ini",
                    "-", "-"
                });
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menampilkan detail resep: "
                    + ex.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================
    // ITEM COMBOBOX
    // =========================================

    private static class ResepItem {

        final Resep resep;

        ResepItem(Resep resep) {
            this.resep = resep;
        }

        @Override
        public String toString() {
            return resep.getNamaResep();
        }
    }

    // =========================================
    // MAIN
    // =========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new FormDetailResep().setVisible(true);

        });
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package dapurkos.view;

import dapurkos.model.BahanDAO;
import dapurkos.model.ResepDAO;
import dapurkos.model.DetailResepDAO;
import dapurkos.model.Resep;
import dapurkos.model.Bahan;

/**
 *
 * @author ASUS VIVOBOOK
 */
public class Dashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Dashboard.class.getName());

    /**
 * Creates new form Dashboard
 */
public Dashboard() {
    initComponents();

    buatDashboard();

    setSize(1100, 700);
    setLocationRelativeTo(null);
}


private void buatDashboard() {

    // Warna utama aplikasi
    java.awt.Color hijauGelap =
            new java.awt.Color(24, 56, 45);

    java.awt.Color hijauTerang =
            new java.awt.Color(243, 246, 243);

    java.awt.Color putih =
            new java.awt.Color(255, 255, 255);

    // Layout utama
    getContentPane().removeAll();
    getContentPane().setLayout(new java.awt.BorderLayout());

    // ==============================
    // SIDEBAR
    // ==============================

    javax.swing.JPanel panelSidebar =
            new javax.swing.JPanel();

    panelSidebar.setBackground(hijauGelap);
    panelSidebar.setPreferredSize(
            new java.awt.Dimension(235, 700));

    panelSidebar.setLayout(
            new javax.swing.BoxLayout(
                    panelSidebar,
                    javax.swing.BoxLayout.Y_AXIS
            )
    );

    // Nama aplikasi
    javax.swing.JLabel lblNama =
            new javax.swing.JLabel("DapurKos");

    lblNama.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

    lblNama.setForeground(putih);
    lblNama.setAlignmentX(
            javax.swing.JComponent.CENTER_ALIGNMENT);

    // Deskripsi aplikasi
    javax.swing.JLabel lblDeskripsi =
            new javax.swing.JLabel("Sistem Informasi Dapur Kos");

    lblDeskripsi.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));

    lblDeskripsi.setForeground(
            new java.awt.Color(200, 215, 205));

    lblDeskripsi.setAlignmentX(
            javax.swing.JComponent.CENTER_ALIGNMENT);

    // Jarak dan identitas aplikasi
    panelSidebar.add(javax.swing.Box.createVerticalStrut(35));
    panelSidebar.add(lblNama);
    panelSidebar.add(javax.swing.Box.createVerticalStrut(5));
    panelSidebar.add(lblDeskripsi);
    panelSidebar.add(javax.swing.Box.createVerticalStrut(40));

    // Judul menu
    javax.swing.JLabel lblMenu =
            new javax.swing.JLabel("MENU UTAMA");

    lblMenu.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 11));

    lblMenu.setForeground(
            new java.awt.Color(170, 190, 178));

    lblMenu.setAlignmentX(
            javax.swing.JComponent.LEFT_ALIGNMENT);

    lblMenu.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(0, 22, 12, 0));

    panelSidebar.add(lblMenu);

    // Tombol navigasi
    String[] daftarMenu = {
        "Dashboard",
        "Data Bahan",
        "Data Resep",
        "Detail Resep"
    };

    for (String namaMenu : daftarMenu) {

        javax.swing.JButton tombol =
                new javax.swing.JButton(namaMenu);

        tombol.setFont(
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        tombol.setForeground(putih);
        tombol.setBackground(hijauGelap);

        tombol.setHorizontalAlignment(
                javax.swing.SwingConstants.LEFT);

        tombol.setFocusPainted(false);
        tombol.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(12, 22, 12, 10));

        tombol.setMaximumSize(
                new java.awt.Dimension(235, 48));

        tombol.setAlignmentX(
                javax.swing.JComponent.LEFT_ALIGNMENT);

        
tombol.setCursor(
        new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

// Event navigasi menu
tombol.addActionListener(e -> {

    switch (namaMenu) {

        case "Dashboard":
            // Tetap berada di Dashboard
            break;

        case "Data Bahan":
            new FormBahan().setVisible(true);
            dispose();
            break;

        case "Data Resep":
            new FormResep().setVisible(true);
            dispose();
            break;

        case "Detail Resep":
    new FormDetailResep().setVisible(true);
    dispose();
    break;
    }

});

panelSidebar.add(tombol);

    }

    // Mendorong tombol keluar ke bagian bawah
    panelSidebar.add(javax.swing.Box.createVerticalGlue());

    javax.swing.JButton tombolKeluar =
            new javax.swing.JButton("Keluar");

    tombolKeluar.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));

    tombolKeluar.setForeground(putih);
    tombolKeluar.setBackground(
            new java.awt.Color(150, 55, 55));

    tombolKeluar.setFocusPainted(false);
    tombolKeluar.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(12, 22, 12, 10));

    tombolKeluar.setMaximumSize(
            new java.awt.Dimension(235, 48));

    tombolKeluar.setAlignmentX(
            javax.swing.JComponent.LEFT_ALIGNMENT);

    tombolKeluar.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    tombolKeluar.addActionListener(e -> {
        System.exit(0);
    });

    panelSidebar.add(tombolKeluar);
    panelSidebar.add(javax.swing.Box.createVerticalStrut(20));


    // ==============================
    // AREA KONTEN
    // ==============================

    javax.swing.JPanel panelKonten =
            new javax.swing.JPanel();

    panelKonten.setBackground(hijauTerang);
    panelKonten.setLayout(new java.awt.BorderLayout());

    // Mengambil jumlah data dari database
    BahanDAO bahanDAO = new BahanDAO();
ResepDAO resepDAO = new ResepDAO();
DetailResepDAO detailResepDAO = new DetailResepDAO();

java.util.ArrayList<Bahan> daftarBahan =
        bahanDAO.tampilBahan();

int jumlahBahan = daftarBahan.size();

java.util.ArrayList<Resep> daftarResep =
        resepDAO.tampilResep();

int jumlahResep = daftarResep.size();

// Panel header
javax.swing.JPanel panelHeader =
        new javax.swing.JPanel();

int jumlahDetail = 0;

for (Resep resep : daftarResep) {
    jumlahDetail += detailResepDAO
            .tampilDetail(resep.getIdResep())
            .size();
}

    panelHeader.setBackground(hijauTerang);
    panelHeader.setLayout(
            new javax.swing.BoxLayout(
                    panelHeader,
                    javax.swing.BoxLayout.Y_AXIS
            )
    );

    panelHeader.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    35, 35, 20, 35
            )
    );

    javax.swing.JLabel lblJudul =
            new javax.swing.JLabel("Selamat Datang di DapurKos!");

    lblJudul.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 27));

    lblJudul.setForeground(hijauGelap);

    javax.swing.JLabel lblSubjudul =
            new javax.swing.JLabel(
                    "Berikut ringkasan informasi dapur Anda."
            );

    lblSubjudul.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

    lblSubjudul.setForeground(
            new java.awt.Color(100, 115, 105));

    // Masukkan judul dan subjudul ke panel header
panelHeader.add(lblJudul);

panelHeader.add(
        javax.swing.Box.createVerticalStrut(8)
);

panelHeader.add(lblSubjudul);

    // Tampilkan header di bagian atas
    panelKonten.add(
            panelHeader,
            java.awt.BorderLayout.NORTH
    );

    // ======================================
    // PANEL KARTU STATISTIK
    // ======================================

    javax.swing.JPanel panelStatistik =
            new javax.swing.JPanel();

    panelStatistik.setBackground(hijauTerang);

    panelStatistik.setLayout(
            new java.awt.GridLayout(1, 3, 15, 0)
    );

    panelStatistik.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    20, 35, 25, 35
            )
    );


javax.swing.JPanel kartuBahan =
        buatKartuStatistik(
                "▦",
                "Total Bahan",
                jumlahBahan,
                "Jumlah bahan tersimpan"
        );

javax.swing.JPanel kartuResep =
        buatKartuStatistik(
                "▤",
                "Total Resep",
                jumlahResep,
                "Jumlah resep tersimpan"
        );

javax.swing.JPanel kartuDetail =
        buatKartuStatistik(
                "☷",
                "Total Detail Resep",
                jumlahDetail,
                "Jumlah komposisi resep"
        );


    panelStatistik.add(kartuBahan);
    panelStatistik.add(kartuResep);
    panelStatistik.add(kartuDetail);

    // ======================================
    // PANEL UTAMA ISI DASHBOARD
    // ======================================

    javax.swing.JPanel panelIsi =
            new javax.swing.JPanel();

    panelIsi.setBackground(hijauTerang);

    panelIsi.setLayout(
            new javax.swing.BoxLayout(
                    panelIsi,
                    javax.swing.BoxLayout.Y_AXIS
            )
    );

    // Atur ukuran kartu statistik
panelStatistik.setPreferredSize(
        new java.awt.Dimension(800, 210)
);

panelStatistik.setMaximumSize(
        new java.awt.Dimension(Integer.MAX_VALUE, 210)
);

    panelIsi.add(panelStatistik);

    // ======================================
    // PANEL INFORMASI BAHAN DAN RESEP
    // ======================================

    javax.swing.JPanel panelInformasi =
            new javax.swing.JPanel();

    panelInformasi.setBackground(hijauTerang);

    panelInformasi.setLayout(
            new java.awt.GridLayout(1, 2, 15, 0)
    );

    panelInformasi.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    0, 35, 30, 35
            )
    );

    // ======================================
    // PANEL STOK BAHAN
    // ======================================

    javax.swing.JPanel panelStok =
            new javax.swing.JPanel();

    panelStok.setBackground(putih);

    panelStok.setLayout(
            new java.awt.BorderLayout()
    );

    panelStok.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            new java.awt.Color(220, 230, 222)
                    ),
                    javax.swing.BorderFactory.createEmptyBorder(
                            18, 18, 18, 18
                    )
            )
    );

    javax.swing.JLabel lblStok =
            new javax.swing.JLabel("Informasi Stok Bahan");

    lblStok.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17)
    );

    lblStok.setForeground(hijauGelap);

    panelStok.add(
            lblStok,
            java.awt.BorderLayout.NORTH
    );



javax.swing.DefaultListModel<String> modelBahan =
        new javax.swing.DefaultListModel<>();

for (Bahan bahan : daftarBahan) {

    String namaBahan = bahan.getNamaBahan();
    int stok = bahan.getJumlahStok();
    String satuan = bahan.getSatuan();

    if (stok <= 2) {

        modelBahan.addElement(
                "<html><font color='#C0392B'>"
                + "⚠ " + namaBahan
                + " - " + stok + " " + satuan
                + " (Stok Rendah)"
                + "</font></html>"
        );

    } else {

        modelBahan.addElement(
                "<html><font color='#245B43'>"
                + namaBahan
                + " - " + stok + " " + satuan
                + "</font></html>"
        );
    }
}


    javax.swing.JList<String> listBahan =
            new javax.swing.JList<>(modelBahan);

    listBahan.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13)
    );

    listBahan.setFixedCellHeight(38);

    javax.swing.JScrollPane scrollBahan =
            new javax.swing.JScrollPane(listBahan);

    scrollBahan.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    12, 0, 0, 0
            )
    );

    panelStok.add(
            scrollBahan,
            java.awt.BorderLayout.CENTER
    );

    // ======================================
    // PANEL RESEP TERBARU
    // ======================================

    javax.swing.JPanel panelResep =
            new javax.swing.JPanel();

    panelResep.setBackground(putih);

    panelResep.setLayout(
            new java.awt.BorderLayout()
    );

    panelResep.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            new java.awt.Color(220, 230, 222)
                    ),
                    javax.swing.BorderFactory.createEmptyBorder(
                            18, 18, 18, 18
                    )
            )
    );

    javax.swing.JLabel lblResep =
            new javax.swing.JLabel("Resep Terbaru");

    lblResep.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17)
    );

    lblResep.setForeground(hijauGelap);

    panelResep.add(
            lblResep,
            java.awt.BorderLayout.NORTH
    );

    javax.swing.DefaultListModel<String> modelResep =
            new javax.swing.DefaultListModel<>();

    for (int i = daftarResep.size() - 1; i >= 0; i--) {

        modelResep.addElement(
                daftarResep.get(i).getNamaResep()
        );
    }

    javax.swing.JList<String> listResep =
            new javax.swing.JList<>(modelResep);

    listResep.setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13)
    );

    listResep.setFixedCellHeight(30);

    javax.swing.JScrollPane scrollResep =
            new javax.swing.JScrollPane(listResep);

    scrollResep.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    12, 0, 0, 0
            )
    );

    panelResep.add(
            scrollResep,
            java.awt.BorderLayout.CENTER
    );

    // Masukkan panel informasi
    panelInformasi.add(panelStok);
    panelInformasi.add(panelResep);

    panelInformasi.setPreferredSize(
            new java.awt.Dimension(800, 300)
    );

    panelInformasi.setMaximumSize(
            new java.awt.Dimension(Integer.MAX_VALUE, 300)
    );

    panelIsi.add(panelInformasi);

    // Tampilkan seluruh isi dashboard
    panelKonten.add(
            panelIsi,
            java.awt.BorderLayout.CENTER
    );

    // Masukkan panel ke JFrame
    getContentPane().add(
            panelSidebar,
            java.awt.BorderLayout.WEST);

    getContentPane().add(
            panelKonten,
            java.awt.BorderLayout.CENTER);

    revalidate();
    repaint();
}



private javax.swing.JPanel buatKartuStatistik(
        String ikon,
        String judul,
        int jumlah,
        String keterangan) {

    java.awt.Color hijauGelap =
            new java.awt.Color(24, 56, 45);

    java.awt.Color hijauIkon =
            new java.awt.Color(232, 242, 235);

    // Panel utama kartu
    javax.swing.JPanel kartu =
            new javax.swing.JPanel();

    kartu.setBackground(java.awt.Color.WHITE);

    kartu.setLayout(
            new javax.swing.BoxLayout(
                    kartu,
                    javax.swing.BoxLayout.Y_AXIS
            )
    );

    kartu.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            new java.awt.Color(220, 230, 222)
                    ),
                    javax.swing.BorderFactory.createEmptyBorder(
                            18, 20, 18, 20
                    )
            )
    );

    // Baris ikon dan judul
    javax.swing.JPanel panelAtas =
            new javax.swing.JPanel(
                    new java.awt.FlowLayout(
                            java.awt.FlowLayout.LEFT,
                            0, 0
                    )
            );

    panelAtas.setBackground(java.awt.Color.WHITE);
    panelAtas.setAlignmentX(
            javax.swing.JComponent.LEFT_ALIGNMENT
    );

    // Kotak ikon
    javax.swing.JPanel panelIkon =
            new javax.swing.JPanel(
                    new java.awt.GridBagLayout()
            );

    panelIkon.setBackground(hijauIkon);

    panelIkon.setPreferredSize(
            new java.awt.Dimension(42, 42)
    );

    javax.swing.JLabel lblIkon =
            new javax.swing.JLabel(ikon);

    lblIkon.setFont(
            new java.awt.Font(
                    "Segoe UI Symbol",
                    java.awt.Font.BOLD,
                    22
            )
    );

    lblIkon.setForeground(hijauGelap);

    panelIkon.add(lblIkon);

    // Judul kartu
    javax.swing.JLabel lblJudul =
            new javax.swing.JLabel(judul);

    lblJudul.setFont(
            new java.awt.Font(
                    "Segoe UI",
                    java.awt.Font.BOLD,
                    15
            )
    );

    lblJudul.setForeground(
            new java.awt.Color(75, 95, 80)
    );

    lblJudul.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    0, 12, 0, 0
            )
    );

    panelAtas.add(panelIkon);
    panelAtas.add(lblJudul);

    // Angka statistik
    javax.swing.JLabel lblJumlah =
            new javax.swing.JLabel(
                    String.valueOf(jumlah)
            );

    lblJumlah.setFont(
            new java.awt.Font(
                    "Segoe UI",
                    java.awt.Font.BOLD,
                    38
            )
    );

    lblJumlah.setForeground(hijauGelap);

    lblJumlah.setAlignmentX(
            javax.swing.JComponent.LEFT_ALIGNMENT
    );

    // Keterangan kartu
    javax.swing.JLabel lblKeterangan =
            new javax.swing.JLabel(keterangan);

    lblKeterangan.setFont(
            new java.awt.Font(
                    "Segoe UI",
                    java.awt.Font.PLAIN,
                    12
            )
    );

    lblKeterangan.setForeground(
            new java.awt.Color(120, 130, 120)
    );

    lblKeterangan.setAlignmentX(
            javax.swing.JComponent.LEFT_ALIGNMENT
    );

    // Susun seluruh komponen
    kartu.add(panelAtas);

    kartu.add(
            javax.swing.Box.createVerticalStrut(12)
    );

    kartu.add(lblJumlah);

    kartu.add(
            javax.swing.Box.createVerticalStrut(5)
    );

    kartu.add(lblKeterangan);

    return kartu;
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("DapurKos - Dashboard");
        setResizable(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Dashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}

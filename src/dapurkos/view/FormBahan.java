/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package dapurkos.view;
import java.awt.*;
import javax.swing.*;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableCellRenderer;
import dapurkos.model.Bahan;
import dapurkos.model.BahanDAO;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author acer
 */
public class FormBahan extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormBahan.class.getName());
    private final BahanDAO dao = new BahanDAO();
    private int selectedId = -1;

    /**
     * Creates new form FormBahan
     */
    public FormBahan() {
        initComponents();
        setLocationRelativeTo(null);
        percantikTampilan();
        tampilData();
    }
    
    private void percantikTampilan() {
        Color hijauTua = new Color(26, 61, 47);
        Color hijauSedang = new Color(53, 94, 75);
        Color emasAksen = new Color(214, 158, 46);
        Color merahLembut = new Color(178, 64, 64);
        Color abuNetral = new Color(108, 117, 125);
        Color latarForm = new Color(244, 246, 245);
        Color sorotTabel = new Color(216, 230, 223);
        Color garisHalus = new Color(200, 208, 204);

        setTitle("DapurKos - Daftar Bahan Tersedia");
        getContentPane().setBackground(latarForm);

        // Judul Atas
        jLabel1.setText("Daftar Bahan di Kos");
        jLabel1.setForeground(hijauTua);
        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 24));

        // Label & Input Nama Bahan
        jLabel3.setText("Nama Bahan");
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel3.setForeground(hijauTua);

        txtNama.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNama.setBackground(Color.WHITE);
        txtNama.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(garisHalus, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        // Tombol Cari Resep -> masuk ke FormResep milik Moe
        JButton btnCariResep = new JButton("Cari Resep →");
        btnCariResep.addActionListener(e -> {
            new FormResep().setVisible(true);
            this.dispose();
        });

        // Styling 4 Tombol CRUD
        JButton[] tombolCrud = {btnTambah, btnUbah, btnHapus, btnRefresh};
        Color[] warnaCrud = {hijauTua, hijauSedang, merahLembut, abuNetral};
        Cursor handCursor = new Cursor(Cursor.HAND_CURSOR);

        for (int i = 0; i < tombolCrud.length; i++) {
            tombolCrud[i].setContentAreaFilled(false);
            tombolCrud[i].setOpaque(true);
            tombolCrud[i].setBorderPainted(true);
            tombolCrud[i].setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
            tombolCrud[i].setBackground(warnaCrud[i]);
            tombolCrud[i].setForeground(Color.WHITE);
            tombolCrud[i].setFont(new Font("Segoe UI", Font.BOLD, 12));
            tombolCrud[i].setCursor(handCursor);
        }

        // Styling Tombol Cari Resep
        btnCariResep.setContentAreaFilled(false);
        btnCariResep.setOpaque(true);
        btnCariResep.setBorderPainted(true);
        btnCariResep.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        btnCariResep.setBackground(emasAksen);
        btnCariResep.setForeground(new Color(26, 32, 29));
        btnCariResep.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCariResep.setCursor(handCursor);

        // Styling Tabel & Grid Garis Antar Kolom/Baris
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(garisHalus, 1));

        tblBahan.setRowHeight(32);
        tblBahan.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblBahan.setBackground(Color.WHITE);
        tblBahan.setSelectionBackground(sorotTabel);
        tblBahan.setSelectionForeground(Color.BLACK);
        tblBahan.setShowGrid(true);
        tblBahan.setShowHorizontalLines(true);
        tblBahan.setShowVerticalLines(true);
        tblBahan.setGridColor(new Color(208, 214, 211));
        tblBahan.setIntercellSpacing(new Dimension(1, 1));

        JTableHeader header = tblBahan.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 34));
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(hijauTua);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font("Segoe UI", Font.BOLD, 13));
        headerRenderer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(53, 94, 75)),
            BorderFactory.createEmptyBorder(0, 10, 0, 10)
        ));
        header.setDefaultRenderer(headerRenderer);

        // Susun Ulang Layout Kartu Kiri & Kanan
        Container cp = getContentPane();
        cp.removeAll();
        cp.setLayout(new BorderLayout(16, 12));
        ((JComponent) cp).setBorder(BorderFactory.createEmptyBorder(16, 20, 20, 20));
        cp.add(jLabel1, BorderLayout.NORTH);

        JPanel panelTengah = new JPanel(new GridBagLayout());
        panelTengah.setOpaque(false);
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.fill = GridBagConstraints.BOTH;
        gbcMain.gridy = 0;
        gbcMain.weighty = 1.0;

        // Kartu Kiri
        JPanel panelKiri = new JPanel(new GridBagLayout());
        panelKiri.setBackground(Color.WHITE);
        panelKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(garisHalus, 1),
                "Input Bahan yang Tersedia",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13),
                hijauTua
            ),
            BorderFactory.createEmptyBorder(14, 16, 16, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelKiri.add(jLabel3, gbc);

        gbc.gridy = 1;
        panelKiri.add(txtNama, gbc);

        JPanel panelTombol = new JPanel(new GridLayout(1, 4, 6, 0));
        panelTombol.setOpaque(false);
        for (JButton btn : tombolCrud) {
            panelTombol.add(btn);
        }
        gbc.gridy = 2;
        gbc.insets = new Insets(14, 4, 6, 4);
        panelKiri.add(panelTombol, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(16, 4, 6, 4);
        panelKiri.add(btnCariResep, gbc);

        gbc.gridy = 4;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panelKiri.add(Box.createGlue(), gbc);

        // Kartu Kanan
        JPanel panelKanan = new JPanel(new BorderLayout());
        panelKanan.setBackground(Color.WHITE);
        panelKanan.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(garisHalus, 1),
                "List Bahan Tersedia",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13),
                hijauTua
            ),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        panelKanan.add(jScrollPane1, BorderLayout.CENTER);

        gbcMain.gridx = 0;
        gbcMain.weightx = 0.40;
        gbcMain.insets = new Insets(0, 0, 0, 12);
        panelTengah.add(panelKiri, gbcMain);

        gbcMain.gridx = 1;
        gbcMain.weightx = 0.60;
        gbcMain.insets = new Insets(0, 0, 0, 0);
        panelTengah.add(panelKanan, gbcMain);

        cp.add(panelTengah, BorderLayout.CENTER);
        setSize(920, 520);
        setLocationRelativeTo(null);
    }

    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "No", "Nama Bahan"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<Bahan> list = dao.tampilBahan();
        int no = 1;
        for (Bahan b : list) {
            model.addRow(new Object[]{
                b.getIdBahan(),
                no++,
                b.getNamaBahan()
            });
        }
        tblBahan.setModel(model);

        // Sembunyikan kolom ID asli database
        tblBahan.getColumnModel().getColumn(0).setMinWidth(0);
        tblBahan.getColumnModel().getColumn(0).setMaxWidth(0);
        tblBahan.getColumnModel().getColumn(0).setWidth(0);

        // Lebar kolom No
        tblBahan.getColumnModel().getColumn(1).setMaxWidth(60);

        // Padding sel tabel
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        tblBahan.getColumnModel().getColumn(1).setCellRenderer(cellRenderer);
        tblBahan.getColumnModel().getColumn(2).setCellRenderer(cellRenderer);
    }

    private void resetForm() {
        selectedId = -1;
        txtNama.setText("");
        tblBahan.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBahan = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Data Bahan DapurKos");

        jLabel3.setText("Nama Bahan");

        txtNama.addActionListener(this::txtNamaActionPerformed);

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(this::btnUbahActionPerformed);

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);

        tblBahan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblBahan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBahanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBahan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(35, 35, 35)
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRefresh)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 388, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61))
            .addGroup(layout.createSequentialGroup()
                .addGap(336, 336, 336)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtNama, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTambah)
                            .addComponent(btnUbah)
                            .addComponent(btnHapus)
                            .addComponent(btnRefresh)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(60, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih bahan dari daftar terlebih dahulu!");
            return;
        }

        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama bahan wajib diisi!");
            return;
        }

        Bahan b = new Bahan(selectedId, nama, 1, "-");
        if (dao.ubahBahan(b)) {
            JOptionPane.showMessageDialog(this, "Nama bahan berhasil diubah!");
            resetForm();
            tampilData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data bahan.");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        resetForm();
        tampilData();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        String nama = txtNama.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama bahan wajib diisi!");
            return;
        }

        Bahan b = new Bahan(0, nama, 1, "-");
        if (dao.tambahBahan(b)) {
            JOptionPane.showMessageDialog(this, "Bahan berhasil ditambahkan ke daftar!");
            resetForm();
            tampilData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan bahan.");
        }
    
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih bahan dari daftar yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus bahan \"" + txtNama.getText() + "\"?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            if (dao.hapusBahan(selectedId)) {
                JOptionPane.showMessageDialog(this, "Data bahan berhasil dihapus!");
                resetForm();
                tampilData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data bahan.");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void tblBahanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBahanMouseClicked
        int baris = tblBahan.getSelectedRow();
        if (baris != -1) {
            selectedId = Integer.parseInt(tblBahan.getValueAt(baris, 0).toString());
            txtNama.setText(tblBahan.getValueAt(baris, 2).toString());
        }
    }//GEN-LAST:event_tblBahanMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new FormBahan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblBahan;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}

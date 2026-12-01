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
        Color merahLembut = new Color(178, 64, 64);
        Color abuNetral = new Color(108, 117, 125);
        Color latarForm = new Color(244, 246, 245);
        Color sorotTabel = new Color(216, 230, 223);
        Color garisHalus = new Color(200, 208, 204);

        setTitle("DapurKos - Data Bahan");
        getContentPane().setBackground(latarForm);

        // Styling Judul Atas (Rata Kiri seperti Data Resep & Dashboard)
        jLabel1.setText("Data Bahan");
        jLabel1.setForeground(hijauTua);
        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 24));

        // Styling Label Input
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        JLabel[] labels = {jLabel2, jLabel3, jLabel4, jLabel5};
        for (JLabel lbl : labels) {
            lbl.setFont(labelFont);
            lbl.setForeground(hijauTua);
        }

        // Styling Kotak Input
        JTextField[] fields = {txtId, txtNama, txtStok, txtSatuan};
        for (JTextField tf : fields) {
            tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(garisHalus, 1),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
            ));
        }
        txtId.setBackground(new Color(230, 234, 232));
        txtNama.setBackground(Color.WHITE);
        txtStok.setBackground(Color.WHITE);
        txtSatuan.setBackground(Color.WHITE);

        // Styling 4 Tombol Aksi
        JButton[] tombol = {btnTambah, btnUbah, btnHapus, btnRefresh};
        Color[] warnaTombol = {hijauTua, hijauSedang, merahLembut, abuNetral};
        Cursor handCursor = new Cursor(Cursor.HAND_CURSOR);

        for (int i = 0; i < tombol.length; i++) {
            tombol[i].setContentAreaFilled(false);
            tombol[i].setOpaque(true);
            tombol[i].setBorderPainted(true);
            tombol[i].setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
            tombol[i].setBackground(warnaTombol[i]);
            tombol[i].setForeground(Color.WHITE);
            tombol[i].setFont(new Font("Segoe UI", Font.BOLD, 12));
            tombol[i].setCursor(handCursor);
        }

        // Styling Tabel & Header Tabel (Dengan garis grid jelas antar kolom & baris)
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
            BorderFactory.createEmptyBorder(0, 8, 0, 8)
        ));
        header.setDefaultRenderer(headerRenderer);

        // --- SUSUN ULANG LAYOUT AGAR RESPONSIF & BERBINGKAI RAPI ---
        Container cp = getContentPane();
        cp.removeAll();
        cp.setLayout(new BorderLayout(16, 12));
        ((JComponent) cp).setBorder(BorderFactory.createEmptyBorder(16, 20, 20, 20));

        // Header Judul Atas
        cp.add(jLabel1, BorderLayout.NORTH);

        // Panel Utama Kiri (Form) & Kanan (Tabel)
        JPanel panelTengah = new JPanel(new GridBagLayout());
        panelTengah.setOpaque(false);
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.fill = GridBagConstraints.BOTH;
        gbcMain.gridy = 0;
        gbcMain.weighty = 1.0;

        // Kartu Kiri: Form Input Bahan
        JPanel panelKiri = new JPanel(new GridBagLayout());
        panelKiri.setBackground(Color.WHITE);
        panelKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(garisHalus, 1),
                "Form Data Bahan",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13),
                hijauTua
            ),
            BorderFactory.createEmptyBorder(14, 16, 16, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0;
            gbc.fill = GridBagConstraints.NONE;
            panelKiri.add(labels[i], gbc);

            gbc.gridx = 1;
            gbc.weightx = 1.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            panelKiri.add(fields[i], gbc);
        }

        // Baris Tombol di dalam Kartu Kiri
        JPanel panelTombol = new JPanel(new GridLayout(1, 4, 8, 0));
        panelTombol.setOpaque(false);
        for (JButton btn : tombol) {
            panelTombol.add(btn);
        }
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(18, 4, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelKiri.add(panelTombol, gbc);

        // Spacer biar form rapi di atas
        gbc.gridy = 5;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panelKiri.add(Box.createGlue(), gbc);

        // Kartu Kanan: Daftar Stok Bahan (Tabel)
        JPanel panelKanan = new JPanel(new BorderLayout());
        panelKanan.setBackground(Color.WHITE);
        panelKanan.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(garisHalus, 1),
                "Daftar Stok Bahan",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13),
                hijauTua
            ),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        panelKanan.add(jScrollPane1, BorderLayout.CENTER);

        // Proporsi Lebar: Kiri 38%, Kanan 62%
        gbcMain.gridx = 0;
        gbcMain.weightx = 0.38;
        gbcMain.insets = new Insets(0, 0, 0, 12);
        panelTengah.add(panelKiri, gbcMain);

        gbcMain.gridx = 1;
        gbcMain.weightx = 0.62;
        gbcMain.insets = new Insets(0, 0, 0, 0);
        panelTengah.add(panelKanan, gbcMain);

        cp.add(panelTengah, BorderLayout.CENTER);
        setSize(980, 560);
        setLocationRelativeTo(null);
    }
    
    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID Bahan", "Nama Bahan", "Jumlah Stok", "Satuan"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<Bahan> list = dao.tampilBahan();
        for (Bahan b : list) {
            model.addRow(new Object[]{
                b.getIdBahan(),
                b.getNamaBahan(),
                b.getJumlahStok(),
                b.getSatuan()
            });
        }
        tblBahan.setModel(model);
    }

    private void resetForm() {
        txtId.setText("");
        txtNama.setText("");
        txtStok.setText("");
        txtSatuan.setText("");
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
        jLabel2 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtStok = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtSatuan = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBahan = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Data Bahan DapurKos");

        jLabel2.setText("ID Bahan");

        txtId.setEditable(false);
        txtId.addActionListener(this::txtIdActionPerformed);

        jLabel3.setText("Nama Bahan");

        txtNama.addActionListener(this::txtNamaActionPerformed);

        jLabel4.setText("Jumlah Stok");

        txtStok.addActionListener(this::txtStokActionPerformed);

        jLabel5.setText("Satuan");

        txtSatuan.addActionListener(this::txtSatuanActionPerformed);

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
                        .addComponent(btnTambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRefresh))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtId)
                            .addComponent(txtNama)
                            .addComponent(txtStok, javax.swing.GroupLayout.DEFAULT_SIZE, 205, Short.MAX_VALUE)
                            .addComponent(txtSatuan))))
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
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtNama, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(23, 23, 23)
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

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void txtStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStokActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStokActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data bahan dari tabel terlebih dahulu!");
            return;
        }

        String nama = txtNama.getText().trim();
        String stokStr = txtStok.getText().trim();
        String satuan = txtSatuan.getText().trim();

        if (nama.isEmpty() || stokStr.isEmpty() || satuan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama bahan, jumlah stok, dan satuan wajib diisi!");
            return;
        }

        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int stok = Integer.parseInt(stokStr);
            Bahan b = new Bahan(id, nama, stok, satuan);

            if (dao.ubahBahan(b)) {
                JOptionPane.showMessageDialog(this, "Data bahan berhasil diubah!");
                resetForm();
                tampilData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengubah data bahan.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah stok harus berupa angka!");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        resetForm();
        tampilData();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        String nama = txtNama.getText().trim();
        String stokStr = txtStok.getText().trim();
        String satuan = txtSatuan.getText().trim();

        if (nama.isEmpty() || stokStr.isEmpty() || satuan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama bahan, jumlah stok, dan satuan wajib diisi!");
            return;
        }

        try {
            int stok = Integer.parseInt(stokStr);
            Bahan b = new Bahan(0, nama, stok, satuan);

            if (dao.tambahBahan(b)) {
                JOptionPane.showMessageDialog(this, "Data bahan berhasil ditambahkan!");
                resetForm();
                tampilData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data bahan.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah stok harus berupa angka!");
        }
    
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data bahan dari tabel yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus bahan \"" + txtNama.getText() + "\"?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText().trim());
            if (dao.hapusBahan(id)) {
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
            txtId.setText(tblBahan.getValueAt(baris, 0).toString());
            txtNama.setText(tblBahan.getValueAt(baris, 1).toString());
            txtStok.setText(tblBahan.getValueAt(baris, 2).toString());
            txtSatuan.setText(tblBahan.getValueAt(baris, 3).toString());
        }
    }//GEN-LAST:event_tblBahanMouseClicked

    private void txtSatuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSatuanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSatuanActionPerformed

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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblBahan;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtSatuan;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}

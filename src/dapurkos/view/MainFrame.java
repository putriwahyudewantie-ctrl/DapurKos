
package dapurkos.view;

import dapurkos.controller.BahanController;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel halaman = new JPanel(cardLayout);

    private final FormBahan formBahan = new FormBahan();
    private final FormResep formResep = new FormResep();

    private final BahanController bahanController =
        new BahanController();

    public MainFrame() {
        setTitle("DapurKos");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        buatDashboard();

        halaman.add(formBahan, "bahan");
        halaman.add(formResep, "resep");

        add(halaman);

        formBahan.setAksiCariResep(() -> {
            formResep.cariResep();
            cardLayout.show(halaman, "resep");
        });

        formResep.setAksiKembali(() ->
            cardLayout.show(halaman, "dashboard")
        );

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                tutupAplikasi();
            }
        });

        cardLayout.show(halaman, "dashboard");
    }

    private void buatDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(15, 15));

        dashboard.setBorder(
            BorderFactory.createEmptyBorder(50, 40, 50, 40)
        );

        JLabel judul = new JLabel(
            "DapurKos", SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 34));

        JLabel deskripsi = new JLabel(
            "Temukan ide masakan dari bahan yang kamu punya.",
            SwingConstants.CENTER
        );

        deskripsi.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton btnBahan = new JButton("Kelola Bahan");
        JButton btnResep = new JButton("Cari Resep");

        btnBahan.setPreferredSize(new Dimension(160, 40));
        btnResep.setPreferredSize(new Dimension(160, 40));

        JPanel tombol = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 20)
        );

        tombol.add(btnBahan);
        tombol.add(btnResep);

        JPanel bagianAtas = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        bagianAtas.add(judul);
        bagianAtas.add(deskripsi);

        dashboard.add(bagianAtas, BorderLayout.NORTH);
        dashboard.add(tombol, BorderLayout.CENTER);

        btnBahan.addActionListener(e -> {
            formBahan.tampilkanBahan();
            cardLayout.show(halaman, "bahan");
        });

        btnResep.addActionListener(e -> {
            formResep.cariResep();
            cardLayout.show(halaman, "resep");
        });

        halaman.add(dashboard, "dashboard");
    }

    private void tutupAplikasi() {
        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin keluar dari DapurKos?\n"
            + "Daftar bahan yang kamu masukkan akan dikosongkan.",
            "Konfirmasi Keluar",
            JOptionPane.YES_NO_OPTION
        );

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        if (bahanController.kosongkanBahan()) {
            JOptionPane.showMessageDialog(this,
                "Data bahan berhasil dikosongkan.");

            dispose();
            System.exit(0);

        } else {
            JOptionPane.showMessageDialog(this,
                "Data bahan gagal dikosongkan.\n"
                + "Aplikasi tidak jadi ditutup.");
        }
    }
}


package dapurkos;

import dapurkos.view.MainFrame;
import javax.swing.SwingUtilities;

public class DapurKos {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {//Menjalankan pembuatan tampilan Swing pada jalur kerja UI
            MainFrame aplikasi = new MainFrame();//Membuat objek jendela utama
            aplikasi.setVisible(true);//Menampilkan aplikasi ke layar
        });
    }
}

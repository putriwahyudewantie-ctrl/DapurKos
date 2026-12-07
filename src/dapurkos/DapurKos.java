
package dapurkos;

import dapurkos.view.MainFrame;
import javax.swing.SwingUtilities;

public class DapurKos {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame aplikasi = new MainFrame();
            aplikasi.setVisible(true);
        });
    }
}

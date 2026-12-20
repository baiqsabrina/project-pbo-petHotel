import view.*;
import javax.swing.*;

/**
 * Titik masuk utama aplikasi Pet Hotel Management System.
 */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new PilihHewanFrame().setVisible(true));
    }
}

  coba jelasin ini buat apa kodenya
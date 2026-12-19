import view.*;
import javax.swing.*;

/**
 * Titik masuk utama aplikasi Pet Hotel Management System.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PilihHewanFrame().setVisible(true));
    }
}
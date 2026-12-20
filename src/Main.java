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

<<<<<<< HEAD
  
=======

>>>>>>> 707f4d04313cde0634e7ee3020bf62aac1cbd03b

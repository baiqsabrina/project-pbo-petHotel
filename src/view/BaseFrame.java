package view;

import javax.swing.*;

/**
 * Abstract class induk untuk semua frame utama: pengaturan jendela yang sama ada di sini.
 */
public abstract class BaseFrame extends JFrame {
    protected BaseFrame(String judul, int lebar, int tinggi) {
        setTitle(judul);
        setSize(lebar, tinggi);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    /** Tiap frame menyusun isi tampilannya sendiri. */
    protected abstract void susunTampilan();
}
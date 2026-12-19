package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Kelas utilitas untuk palet warna, format Rupiah, serta helper tombol dan popup.
 */
public final class theme_pethotel {
    // Palet warna aplikasi
    public static final Color BG_KREM = new Color(0xFD, 0xF6, 0xEC);
    public static final Color HEADER_BIRU = new Color(0x2E, 0x86, 0xC1);
    public static final Color TOMBOL_HIJAU = new Color(0x27, 0xAE, 0x60);
    public static final Color TOMBOL_ABU = new Color(0x95, 0xA5, 0xA6);
    public static final Color TEKS_NAVY = new Color(0x1B, 0x4F, 0x72);
    public static final Color ORANYE = new Color(0xE6, 0x7E, 0x22);
    public static final Color BORDER_ABU = new Color(0xD5, 0xD8, 0xDC);

    private theme_pethotel() {
    }
    /**
     * Memformat angka menjadi format Rupiah dengan pemisah ribuan titik (contoh: Rp 300.000).
     */
    public static String formatRupiah(long nominal) {
        return "Rp " + pisahRibuan(nominal);
    }

    /**
     * Memformat angka menjadi format Rupiah tanpa spasi untuk tabel riwayat (contoh: Rp300.000).
     */
    public static String formatRupiahTabel(long nominal) {
        return "Rp" + pisahRibuan(nominal);
    }

    /**
     * Menyisipkan titik pemisah ribuan secara manual (contoh: 300000 menjadi 300.000).
     */
    private static String pisahRibuan(long nominal) {
        String angka = String.valueOf(Math.abs(nominal));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < angka.length(); i++) {
            if (i > 0 && (angka.length() - i) % 3 == 0) {
                sb.append('.');
            }
            sb.append(angka.charAt(i));
        }
        return (nominal < 0 ? "-" : "") + sb;
    }

    /**
     * Membuat tombol berwarna solid dengan teks putih.
     */
    public static JButton buatTombol(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        return btn;
    }

    /**
     * Membuat tombol sekunder berlatar putih dengan border tipis.
     */
    public static JButton buatTombolSekunder(String teks) {
        JButton btn = new JButton(teks);
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(0x2C, 0x3E, 0x50));
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_ABU, 1),
                new EmptyBorder(7, 14, 7, 14)
        ));
        return btn;
    }

    // Popup 1 & 3: Peringatan
    public static void tampilPeringatan(Component parent, String pesan) {
        JOptionPane.showMessageDialog(parent, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    // Popup 2: Info pembayaran berhasil dengan ikon centang
    public static void tampilSukses(Component parent, String judul, String pesan) {
        JOptionPane.showMessageDialog(parent, pesan, judul, JOptionPane.INFORMATION_MESSAGE, buatIkonCentang());
    }

    // Popup 4: Error checkout gagal
    public static void tampilError(Component parent, String judul, String pesan) {
        JOptionPane.showMessageDialog(parent, pesan, judul, JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Membuat ikon centang hijau sederhana agar Popup 2 tampil konsisten.
     */
    private static Icon buatIkonCentang() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(TOMBOL_HIJAU);
                g2.fillOval(x, y, 32, 32);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(x + 9, y + 16, x + 14, y + 21);
                g2.drawLine(x + 14, y + 21, x + 23, y + 11);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return 32;
            }

            @Override
            public int getIconHeight() {
                return 32;
            }
        };
    }
}


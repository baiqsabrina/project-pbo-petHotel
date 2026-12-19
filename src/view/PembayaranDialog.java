package view;

import thread.ProsesSimpanPesananTask;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;

/**
 * Frame 3: Dialog Modal Pembayaran (400x320) di atas Frame 2 dengan countdown timer 10 detik.
 */
public class PembayaranDialog extends JDialog {
    private final JFrame parent;
    private int sisaWaktu = 10;
    private final JLabel lblTimer = new JLabel();
    private Timer timer;

    public PembayaranDialog(JFrame parent, String hewan, Kamar kamar, int durasi) {
        super(parent, "Pembayaran", true);
        this.parent = parent;
        setSize(400, 320);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        long totalBayar = (long) kamar.getHargaPerHari() * durasi;

        JPanel root = new JPanel(new BorderLayout(0, 10));
        root.setBackground(theme_pethotel.BG_KREM);
        root.setBorder(new EmptyBorder(12, 16, 12, 16));
        setContentPane(root);

        // Panel Ringkasan Pesanan
        JPanel panelRingkasan = new JPanel(new GridLayout(5, 2, 8, 6));
        panelRingkasan.setBackground(Color.WHITE);
        TitledBorder tb = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(theme_pethotel.BORDER_ABU, 1), "Ringkasan Pesanan");
        tb.setTitleFont(new Font("SansSerif", Font.BOLD, 12));
        tb.setTitleColor(theme_pethotel.TEKS_NAVY);
        panelRingkasan.setBorder(BorderFactory.createCompoundBorder(tb, new EmptyBorder(6, 10, 8, 10)));

        tambahBaris(panelRingkasan, "Hewan", ": " + hewan, false);
        tambahBaris(panelRingkasan, "Kamar", ": " + kamar.getNama(), false);
        tambahBaris(panelRingkasan, "Durasi", ": " + durasi + " hari", false);
        tambahBaris(panelRingkasan, "Tarif per hari", ": " + theme_pethotel.formatRupiah(kamar.getHargaPerHari()), false);
        tambahBaris(panelRingkasan, "Total bayar", ": " + theme_pethotel.formatRupiah(totalBayar), true);

        root.add(panelRingkasan, BorderLayout.CENTER);

        // Panel bawah: Timer, tombol konfirmasi, dan keterangan
        JPanel panelBawah = new JPanel();
        panelBawah.setLayout(new BoxLayout(panelBawah, BoxLayout.Y_AXIS));
        panelBawah.setBackground(theme_pethotel.BG_KREM);

        lblTimer.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTimer.setForeground(theme_pethotel.ORANYE);
        lblTimer.setAlignmentX(Component.CENTER_ALIGNMENT);
        perbaruiLabelTimer();

        JButton btnKonfirmasi = theme_pethotel.buatTombol("Konfirmasi Pembayaran", theme_pethotel.TOMBOL_HIJAU);
        btnKonfirmasi.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnKonfirmasi.addActionListener(e -> prosesKonfirmasi(parent, btnKonfirmasi, hewan, kamar, durasi, totalBayar));

        JLabel lblInfo = new JLabel("Pembayaran otomatis dibatalkan jika waktu habis.");
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblInfo.setForeground(new Color(0x56, 0x65, 0x73));
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelBawah.add(lblTimer);
        panelBawah.add(Box.createVerticalStrut(8));
        panelBawah.add(btnKonfirmasi);
        panelBawah.add(Box.createVerticalStrut(6));
        panelBawah.add(lblInfo);
        root.add(panelBawah, BorderLayout.SOUTH);

        // Timer hitung mundur setiap 1 detik
        timer = new Timer(1000, e -> {
            sisaWaktu--;
            if (sisaWaktu <= 0) {
                timer.stop();
                dispose();
                theme_pethotel.tampilPeringatan(parent, "Waktu pembayaran habis! Pembayaran dibatalkan.");
            } else {
                perbaruiLabelTimer();
            }
        });
        timer.start();
    }

    private void tambahBaris(JPanel panel, String label, String nilai, boolean tebal) {
        Font font = new Font("SansSerif", tebal ? Font.BOLD : Font.PLAIN, tebal ? 13 : 12);
        JLabel lblKiri = new JLabel(label);
        lblKiri.setFont(font);
        JLabel lblKanan = new JLabel(nilai, SwingConstants.RIGHT);
        lblKanan.setFont(font);
        panel.add(lblKiri);
        panel.add(lblKanan);
    }

    private void perbaruiLabelTimer() {
        lblTimer.setText(String.format("Sisa waktu : %02d detik", sisaWaktu));
    }

    private void prosesKonfirmasi(JFrame parent, JButton btnKonfirmasi, String hewan, Kamar kamar, int durasi, long totalBayar) {
        if (timer != null) {
            timer.stop();
        }
        btnKonfirmasi.setEnabled(false); // Cegah klik ganda saat proses simpan berjalan

        // Jalankan penyimpanan ke database di background thread agar UI tidak freeze
        ProsesSimpanPesananTask task = new ProsesSimpanPesananTask(this, hewan, kamar, durasi, totalBayar);
        new Thread(task).start();
    }

    public void selesaiSimpan(int reservationId) {
        dispose();
        theme_pethotel.tampilSukses(parent, "Pembayaran berhasil", "Pesanan #" + reservationId + " berhasil disimpan.");
        new PilihHewanFrame().setVisible(true);
        parent.dispose();
    }

    public void gagalSimpan() {
        dispose();
        theme_pethotel.tampilError(parent, "Checkout gagal",
                "Pesanan gagal disimpan. Periksa koneksi dan skema database.");
    }

    @Override
    public void dispose() {
        if (timer != null) {
            timer.stop();
        }
        super.dispose();
    }
}

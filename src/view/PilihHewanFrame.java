package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Frame 1: Pemilihan Hewan (700x500) beserta jam aktif dan tombol riwayat pesanan.
 */
public class PilihHewanFrame extends BaseFrame {
    private final JLabel lblJam = new JLabel();
    private Timer timerJam;

    public PilihHewanFrame() {
        super("Pet Hotel Management System", 700, 500);
        susunTampilan();
    }

    @Override
    protected void susunTampilan() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(theme_pethotel.BG_KREM);
        root.setBackground(theme_pethotel.BG_KREM);
        setContentPane(root);

        // Header atas
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, theme_pethotel.BORDER_ABU),
                BorderFactory.createMatteBorder(0, 0, 1, 0, theme_pethotel.BORDER_ABU),
                new EmptyBorder(12, 20, 12, 20)
        ));

        JLabel lblJudulApp = new JLabel("PET HOTEL");
        lblJudulApp.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudulApp.setForeground(theme_pethotel.TEKS_NAVY);
        lblJudulApp.setForeground(theme_pethotel.TEKS_NAVY);

        lblJam.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblJam.setForeground(new Color(0x56, 0x65, 0x73));
        perbaruiJam();

        header.add(lblJudulApp, BorderLayout.WEST);
        header.add(lblJam, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        // Konten utama
        JPanel konten = new JPanel(new BorderLayout(0, 14));
        konten.setBackground(theme_pethotel.BG_KREM);
        konten.setBackground(theme_pethotel.BG_KREM);
        konten.setBorder(new EmptyBorder(16, 20, 12, 20));

        JLabel lblSubJudul = new JLabel("Pilih hewan yang akan dititipkan");
        lblSubJudul.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblSubJudul.setForeground(theme_pethotel.TEKS_NAVY);
        lblSubJudul.setForeground(theme_pethotel.TEKS_NAVY);
        konten.add(lblSubJudul, BorderLayout.NORTH);

        JPanel panelKartu = new JPanel(new GridLayout(1, 3, 14, 0));
        panelKartu.setBackground(theme_pethotel.BG_KREM);
        panelKartu.setBackground(theme_pethotel.BG_KREM);
        panelKartu.add(buatKartuHewan("Cat", "assets/kucing.jpg",
                "Kucing rumahan dengan area istirahat tenang dan nyaman."));
        panelKartu.add(buatKartuHewan("Dog", "assets/anjing.jpg",
                "Anjing peliharaan dengan kebutuhan ruang gerak lebih luas."));
        panelKartu.add(buatKartuHewan("Rabbit", "assets/kelinci.jpg",
                "Kelinci peliharaan dengan kandang bersih dan sejuk."));
        konten.add(panelKartu, BorderLayout.CENTER);

        // Footer tombol riwayat di pojok kanan bawah
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setBackground(theme_pethotel.BG_KREM);
        JButton btnRiwayat = theme_pethotel.buatTombolSekunder("List pesanan yang sudah dipesan");
        footer.setBackground(theme_pethotel.BG_KREM);
        JButton btnRiwayat = theme_pethotel.buatTombolSekunder("List pesanan yang sudah dipesan");
        btnRiwayat.addActionListener(e -> {
            new RiwayatFrame().setVisible(true);
            dispose();
        });
        footer.add(btnRiwayat);
        konten.add(footer, BorderLayout.SOUTH);

        root.add(konten, BorderLayout.CENTER);

        // Timer jam berjalan setiap 1 detik
        timerJam = new Timer(1000, e -> perbaruiJam());
        timerJam.start();
    }

    private void perbaruiJam() {
        String waktu = new SimpleDateFormat("HH:mm:ss").format(new Date());
        lblJam.setText("Pet Hotel Aktif \u2022 " + waktu);
    }

    private JPanel buatKartuHewan(String namaHewan, String pathGambar, String deskripsi) {
        JPanel kartu = new JPanel(new BorderLayout(0, 8));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(theme_pethotel.BORDER_ABU, 1),
                BorderFactory.createLineBorder(theme_pethotel.BORDER_ABU, 1),
                new EmptyBorder(14, 12, 14, 12)
        ));

        // Gambar hewan (tetap tampil rapi meski file gambar tidak ditemukan)
        JLabel lblGambar = new JLabel("", SwingConstants.CENTER);
        lblGambar.setPreferredSize(new Dimension(140, 120));
        File fileGambar = new File(pathGambar);
        if (fileGambar.exists()) {
            ImageIcon ikonAsli = new ImageIcon(pathGambar);
            Image imgSkala = ikonAsli.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
            lblGambar.setIcon(new ImageIcon(imgSkala));
        } else {
            lblGambar.setText("[ " + namaHewan + " ]");
            lblGambar.setForeground(theme_pethotel.TOMBOL_ABU);
            lblGambar.setForeground(theme_pethotel.TOMBOL_ABU);
            lblGambar.setFont(new Font("SansSerif", Font.BOLD, 14));
        }
        kartu.add(lblGambar, BorderLayout.NORTH);

        // Nama & deskripsi singkat
        JPanel tengah = new JPanel();
        tengah.setLayout(new BoxLayout(tengah, BoxLayout.Y_AXIS));
        tengah.setBackground(Color.WHITE);

        JLabel lblNama = new JLabel(namaHewan, SwingConstants.CENTER);
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblNama.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblNama.setForeground(theme_pethotel.TEKS_NAVY);
        lblNama.setForeground(theme_pethotel.TEKS_NAVY);

        JLabel lblDesc = new JLabel("<html><div style='text-align:center;'>" + deskripsi + "</div></html>",
                SwingConstants.CENTER);
        lblDesc.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblDesc.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblDesc.setForeground(new Color(0x56, 0x65, 0x73));

        tengah.add(lblNama);
        tengah.add(Box.createVerticalStrut(6));
        tengah.add(lblDesc);
        kartu.add(tengah, BorderLayout.CENTER);

        // Tombol pilih hewan
        JButton btnPilih = theme_pethotel.buatTombol("Pilih hewan", theme_pethotel.TOMBOL_HIJAU);
        JButton btnPilih = theme_pethotel.buatTombol("Pilih hewan", theme_pethotel.TOMBOL_HIJAU);
        btnPilih.addActionListener(e -> {
            if (namaHewan == null || namaHewan.isBlank()) {
                theme_pethotel.tampilPeringatan(this, "Pilih salah satu hewan!");
                theme_pethotel.tampilPeringatan(this, "Pilih salah satu hewan!");
                return;
            }
            new PilihKamarFrame(namaHewan).setVisible(true);
            dispose();
        });
        kartu.add(btnPilih, BorderLayout.SOUTH);

        return kartu;
    }

    @Override
    public void dispose() {
        if (timerJam != null) {
            timerJam.stop();
        }
        super.dispose();
    }
}
package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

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
        setContentPane(root);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lblJudul = new JLabel("PET HOTEL");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudul.setForeground(theme_pethotel.TEKS_NAVY);

        lblJam.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblJam.setForeground(new Color(0x56, 0x65, 0x73));
        perbaruiJam();

        header.add(lblJudul, BorderLayout.WEST);
        header.add(lblJam, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);

        JPanel konten = new JPanel(new BorderLayout(0, 14));
        konten.setBackground(theme_pethotel.BG_KREM);
        konten.setBorder(new EmptyBorder(16, 20, 12, 20));

        JLabel lblSubJudul = new JLabel("Pilih hewan yang akan dititipkan");
        lblSubJudul.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblSubJudul.setForeground(theme_pethotel.TEKS_NAVY);
        konten.add(lblSubJudul, BorderLayout.NORTH);

        JPanel panelKartu = new JPanel(new GridLayout(1, 3, 14, 0));
        panelKartu.setBackground(theme_pethotel.BG_KREM);

        panelKartu.add(buatKartuHewan("Cat", "assets/kucing.jpg",
                "Kucing rumahan dengan area istirahat tenang dan nyaman."));
        panelKartu.add(buatKartuHewan("Dog", "assets/anjing.jpg",
                "Anjing peliharaan dengan kebutuhan ruang gerak lebih luas."));
        panelKartu.add(buatKartuHewan("Rabbit", "assets/kelinci.jpg",
                "Kelinci peliharaan dengan kandang bersih dan sejuk."));

        konten.add(panelKartu, BorderLayout.CENTER);

        JButton btnRiwayat = theme_pethotel.buatTombolSekunder("List pesanan yang sudah dipesan");
        btnRiwayat.addActionListener(e -> {
            new RiwayatFrame().setVisible(true);
            dispose();
        });

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(theme_pethotel.BG_KREM);
        footer.add(btnRiwayat);

        konten.add(footer, BorderLayout.SOUTH);

        root.add(konten, BorderLayout.CENTER);

        timerJam = new Timer(1000, e -> perbaruiJam());
        timerJam.start();
    }

    private void perbaruiJam() {
        lblJam.setText("Pet Hotel Aktif • " +
                new SimpleDateFormat("HH:mm:ss").format(new Date()));
    }

    private JPanel buatKartuHewan(String namaHewan, String pathGambar, String deskripsi) {

        JPanel kartu = new JPanel(new BorderLayout(0, 8));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(theme_pethotel.BORDER_ABU, 1),
                new EmptyBorder(14, 12, 14, 12)
        ));

        JLabel lblGambar = new JLabel("", SwingConstants.CENTER);
        lblGambar.setPreferredSize(new Dimension(140, 120));

        if (new File(pathGambar).exists()) {
            Image img = new ImageIcon(pathGambar)
                    .getImage()
                    .getScaledInstance(110, 110, Image.SCALE_SMOOTH);
            lblGambar.setIcon(new ImageIcon(img));
        } else {
            lblGambar.setText("[ " + namaHewan + " ]");
            lblGambar.setForeground(theme_pethotel.TOMBOL_ABU);
            lblGambar.setFont(new Font("SansSerif", Font.BOLD, 14));
        }

        kartu.add(lblGambar, BorderLayout.NORTH);

        JPanel tengah = new JPanel();
        tengah.setLayout(new BoxLayout(tengah, BoxLayout.Y_AXIS));
        tengah.setBackground(Color.WHITE);

        JLabel lblNama = new JLabel(namaHewan);
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblNama.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblNama.setForeground(theme_pethotel.TEKS_NAVY);

        JLabel lblDesc = new JLabel(deskripsi);
        lblDesc.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblDesc.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblDesc.setForeground(new Color(0x56, 0x65, 0x73));

        tengah.add(lblNama);
        tengah.add(Box.createVerticalStrut(6));
        tengah.add(lblDesc);

        kartu.add(tengah, BorderLayout.CENTER);

        JButton btnPilih = theme_pethotel.buatTombol("Pilih hewan", theme_pethotel.TOMBOL_HIJAU);
        btnPilih.addActionListener(e -> {
            new PilihKamarFrame(namaHewan).setVisible(true);
            dispose();
        });

        kartu.add(btnPilih, BorderLayout.SOUTH);

        return kartu;
    }

    @Override
    public void dispose() {
        if (timerJam != null) timerJam.stop();
        super.dispose();
    }
}
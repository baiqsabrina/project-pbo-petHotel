package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

/**
 * Frame 2: Pemilihan Kamar dan Durasi Penitipan (600x480).
 */
public class PilihKamarFrame extends JFrame {
    private final String hewanDipilih;
    private final JRadioButton rbStandard = new JRadioButton();
    private final JRadioButton rbPremium = new JRadioButton();
    private final JRadioButton rbVip = new JRadioButton();
    private final JComboBox<String> cbDurasi = new JComboBox<>();
    private final JLabel lblTotal = new JLabel();
    private final JLabel lblRincian = new JLabel();

    public PilihKamarFrame(String hewanDipilih) {
        this.hewanDipilih = hewanDipilih;

        setTitle("Pet Hotel - Pilih Kamar");
        setSize(600, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(theme_pethotel.BG_KREM);
        setContentPane(root);

        // Header biru
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 12));
        header.setBackground(theme_pethotel.HEADER_BIRU);
        JLabel lblHeader = new JLabel("PET HOTEL - PILIH KAMAR");
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(lblHeader);
        root.add(header, BorderLayout.NORTH);

        // Konten utama
        JPanel konten = new JPanel();
        konten.setLayout(new BoxLayout(konten, BoxLayout.Y_AXIS));
        konten.setBackground(theme_pethotel.BG_KREM);
        konten.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel lblHewan = new JLabel("Hewan dipilih: " + hewanDipilih);
        lblHewan.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblHewan.setForeground(theme_pethotel.TEKS_NAVY);
        lblHewan.setAlignmentX(Component.LEFT_ALIGNMENT);
        konten.add(lblHewan);
        konten.add(Box.createVerticalStrut(10));

        // Panel Tipe Kamar
        JPanel panelKamar = new JPanel(new GridLayout(3, 1, 0, 6));
        panelKamar.setBackground(Color.WHITE);
        panelKamar.setBorder(buatTitledBorder("Pilih Tipe Kamar"));
        panelKamar.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelKamar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        konfigurasiRadio(rbStandard, Kamar.STANDARD);
        konfigurasiRadio(rbPremium, Kamar.PREMIUM);
        konfigurasiRadio(rbVip, Kamar.VIP);

        ButtonGroup group = new ButtonGroup();
        group.add(rbStandard);
        group.add(rbPremium);
        group.add(rbVip);
        rbPremium.setSelected(true); // Default: Premium

        panelKamar.add(rbStandard);
        panelKamar.add(rbPremium);
        panelKamar.add(rbVip);
        konten.add(panelKamar);
        konten.add(Box.createVerticalStrut(10));

        // Panel Durasi Penitipan
        JPanel panelDurasi = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        panelDurasi.setBackground(Color.WHITE);
        panelDurasi.setBorder(buatTitledBorder("Durasi Penitipan"));
        panelDurasi.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelDurasi.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        JLabel lblLama = new JLabel("Lama menginap:");
        lblLama.setFont(new Font("SansSerif", Font.PLAIN, 12));
        for (int i = 1; i <= 14; i++) {
            cbDurasi.addItem(i + " hari");
        }
        cbDurasi.setSelectedIndex(2); // Default: 3 hari
        cbDurasi.setPreferredSize(new Dimension(140, 26));
        cbDurasi.addActionListener(e -> perbaruiTotal());

        panelDurasi.add(lblLama);
        panelDurasi.add(cbDurasi);
        konten.add(panelDurasi);
        konten.add(Box.createVerticalStrut(10));

        // Panel Total Biaya
        JPanel panelTotal = new JPanel();
        panelTotal.setLayout(new BoxLayout(panelTotal, BoxLayout.Y_AXIS));
        panelTotal.setBackground(Color.WHITE);
        panelTotal.setBorder(buatTitledBorder("Total Biaya"));
        panelTotal.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelTotal.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        lblTotal.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTotal.setForeground(theme_pethotel.TEKS_NAVY);
        lblTotal.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblRincian.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblRincian.setForeground(new Color(0x56, 0x65, 0x73));
        lblRincian.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelTotal.add(Box.createVerticalStrut(6));
        panelTotal.add(lblTotal);
        panelTotal.add(Box.createVerticalStrut(4));
        panelTotal.add(lblRincian);
        panelTotal.add(Box.createVerticalStrut(6));
        konten.add(panelTotal);

        root.add(konten, BorderLayout.CENTER);

        // Footer tombol
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 12));
        footer.setBackground(theme_pethotel.BG_KREM);

        JButton btnKembali = theme_pethotel.buatTombol("Kembali", theme_pethotel.TOMBOL_ABU);
        btnKembali.addActionListener(e -> {
            new PilihHewanFrame().setVisible(true);
            dispose();
        });

        JButton btnLanjut = theme_pethotel.buatTombol("Lanjut ke Pembayaran", theme_pethotel.TOMBOL_HIJAU);
        btnLanjut.addActionListener(e -> {
            Kamar kamar = getKamarTerpilih();
            int durasi = getDurasiTerpilih();
            new PembayaranDialog(this, hewanDipilih, kamar, durasi).setVisible(true);
        });

        footer.add(btnKembali);
        footer.add(btnLanjut);
        root.add(footer, BorderLayout.SOUTH);

        perbaruiTotal();
    }

    private void konfigurasiRadio(JRadioButton rb, Kamar kamar) {
        rb.setBackground(Color.WHITE);
        rb.setFont(new Font("SansSerif", Font.PLAIN, 12));
        rb.setText("<html><b>" + kamar.getNama() + "</b> - " + theme_pethotel.formatRupiah(kamar.getHargaPerHari())
                + "/hari (" + kamar.getKeterangan() + ")</html>");
        rb.addActionListener(e -> perbaruiTotal());
    }

    private TitledBorder buatTitledBorder(String judul) {
        TitledBorder tb = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(theme_pethotel.BORDER_ABU, 1), judul);
        tb.setTitleFont(new Font("SansSerif", Font.BOLD, 12));
        tb.setTitleColor(theme_pethotel.TEKS_NAVY);
        return BorderFactory.createTitledBorder(tb);
    }

    private Kamar getKamarTerpilih() {
        if (rbStandard.isSelected()) return Kamar.STANDARD;
        if (rbVip.isSelected()) return Kamar.VIP;
        return Kamar.PREMIUM;
    }

    private int getDurasiTerpilih() {
        return cbDurasi.getSelectedIndex() + 1;
    }

    private void perbaruiTotal() {
        Kamar kamar = getKamarTerpilih();
        int durasi = getDurasiTerpilih();
        long total = (long) kamar.getHargaPerHari() * durasi;
        lblTotal.setText("Total: " + theme_pethotel.formatRupiah(total));
        lblRincian.setText(durasi + " hari x " + theme_pethotel.formatRupiah(kamar.getHargaPerHari()));
    }
}

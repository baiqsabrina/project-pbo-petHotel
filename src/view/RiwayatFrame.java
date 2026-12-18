package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import thread.MuatRiwayatThread;


public class RiwayatFrame extends JFrame {
    private final DefaultTableModel tableModel;
    private final JLabel lblStatus = new JLabel();
    private int nomorPemuatan = 0;

    public RiwayatFrame() {
        setTitle("Riwayat Pesanan");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 10));
        root.setBackground(Color.WHITE);
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        setContentPane(root);

        // Judul atas
        JLabel lblJudul = new JLabel("List pesanan yang sudah dipesan");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudul.setForeground(theme_pethotel.TEKS_NAVY);
        root.add(lblJudul, BorderLayout.NORTH);

        // Tabel riwayat (tidak bisa diedit)
        String[] kolom = {"No.", "Waktu pesanan", "Hewan", "Kamar", "Durasi", "Total harga"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabel = new JTable(tableModel);
        tabel.setRowHeight(24);
        tabel.getTableHeader().setReorderingAllowed(false);
        tabel.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(tabel);
        root.add(scrollPane, BorderLayout.CENTER);

        // Panel bawah: status + tombol navigasi
        JPanel panelBawah = new JPanel(new BorderLayout(0, 10));
        panelBawah.setBackground(Color.WHITE);

        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblStatus.setForeground(new Color(0x56, 0x65, 0x73));
        panelBawah.add(lblStatus, BorderLayout.NORTH);

        JPanel panelTombol = new JPanel(new BorderLayout());
        panelTombol.setBackground(Color.WHITE);

        JButton btnKembali = theme_pethotel.buatTombolSekunder("Kembali ke pilih hewan");
        btnKembali.addActionListener(e -> {
            new PilihHewanFrame().setVisible(true);
            dispose();
        });

        JButton btnMuatUlang = theme_pethotel.buatTombolSekunder("Muat ulang");
        btnMuatUlang.addActionListener(e -> muatData());

        panelTombol.add(btnKembali, BorderLayout.WEST);
        panelTombol.add(btnMuatUlang, BorderLayout.EAST);
        panelBawah.add(panelTombol, BorderLayout.SOUTH);

        root.add(panelBawah, BorderLayout.SOUTH);

        // Muat data awal saat frame dibuka
        muatData();
    }

    private void muatData() {
        final int idPemuatan = ++nomorPemuatan;
        tableModel.setRowCount(0);
        lblStatus.setText("Memuat pesanan...");
        new MuatRiwayatThread(this, idPemuatan).start();
    }

    
    public void tampilkan(int idPemuatan, List<Object[]> daftar) {
        if (idPemuatan != nomorPemuatan) {
            return; // Abaikan hasil dari thread lama
        }
        if (daftar == null) {
            lblStatus.setText("Gagal memuat pesanan. Periksa koneksi dan skema database.");
            return;
        }
        for (Object[] baris : daftar) {
            tableModel.addRow(baris);
        }
        lblStatus.setText(daftar.size() + " pesanan");
    }
}

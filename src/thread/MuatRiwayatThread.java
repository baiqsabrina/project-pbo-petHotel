package thread;

import database.koneksi_db;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import view.RiwayatFrame;


public class MuatRiwayatThread extends Thread {
    private final RiwayatFrame frame;
    private final int idPemuatan;

    public MuatRiwayatThread(RiwayatFrame frame, int idPemuatan) {
        this.frame = frame;
        this.idPemuatan = idPemuatan;
    }

    @Override
    public void run() {
        try {
            List<Object[]> daftar = koneksi_db.ambilRiwayatPesanan();
            SwingUtilities.invokeLater(() -> frame.tampilkan(idPemuatan, daftar));
        } catch (SQLException ex) {
            SwingUtilities.invokeLater(() -> frame.tampilkan(idPemuatan, null));
        }
    }
}

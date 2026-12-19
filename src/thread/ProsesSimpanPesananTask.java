package thread;

import view.PembayaranDialog;
import view.Kamar;
import javax.swing.*;

import database.koneksi_db;

import java.sql.SQLException;

/**
 * Task background (Runnable) untuk menyimpan pesanan ke database tanpa memblokir UI.
 */
public class ProsesSimpanPesananTask implements Runnable {
    private final PembayaranDialog dialog;
    private final String hewan;
    private final Kamar kamar;
    private final int durasi;
    private final long totalBayar;

    public ProsesSimpanPesananTask(PembayaranDialog dialog, String hewan, Kamar kamar, int durasi, long totalBayar) {
        this.dialog = dialog;
        this.hewan = hewan;
        this.kamar = kamar;
        this.durasi = durasi;
        this.totalBayar = totalBayar;
    }

    @Override
    public void run() {
        try {
            int reservationId = koneksi_db.simpanPesanan(hewan, kamar, durasi, totalBayar);
            SwingUtilities.invokeLater(() -> dialog.selesaiSimpan(reservationId));
        } catch (SQLException ex) {
            SwingUtilities.invokeLater(dialog::gagalSimpan);
        }
    }
}


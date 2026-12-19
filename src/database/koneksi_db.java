package database;

import view.Kamar;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import view.theme_pethotel;


public final class koneksi_db
 {
    private static final String URL = "jdbc:mysql://localhost:3306/pethotel_db?connectTimeout=3000";
    private static final String USER = "root";
    private static final String PASS = "";

    private koneksi_db() {
    }

//    connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

   
    public static int simpanPesanan(String petType, Kamar kamar, int durasi, long totalHarga) throws SQLException {
        String sqlCariPet = "SELECT pet_id FROM pets WHERE pet_type = ?";
        String sqlCariRoom = "SELECT room_id FROM rooms WHERE room_type = ?";
        String sqlInsertReservasi = "INSERT INTO reservations (pet_id, room_id, duration, total_price) VALUES (?, ?, ?, ?)";
        String sqlInsertPayment = "INSERT INTO payments (reservation_id, payment_status, payment_date) VALUES (?, 'Success', NOW())";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try {
                int petId = cariId(conn, sqlCariPet, petType, "Hewan tidak ditemukan: " + petType);
                int roomId = cariId(conn, sqlCariRoom, kamar.getNama(), "Kamar tidak ditemukan: " + kamar.getNama());

                int reservationId;
                try (PreparedStatement ps = conn.prepareStatement(sqlInsertReservasi, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, petId);
                    ps.setInt(2, roomId);
                    ps.setInt(3, durasi);
                    ps.setLong(4, totalHarga);
                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Gagal mendapatkan ID reservasi.");
                        }
                        reservationId = keys.getInt(1);
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlInsertPayment)) {
                    ps.setInt(1, reservationId);
                    ps.executeUpdate();
                }

                conn.commit();
                return reservationId;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    private static int cariId(Connection conn, String sql, String param, String pesanError) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                throw new SQLException(pesanError);
            }
        }
    }

   
    public static List<Object[]> ambilRiwayatPesanan() throws SQLException {
        String sql = "SELECT r.reservation_id, r.reservation_date, p.pet_type, rm.room_type, r.duration, r.total_price " +
                "FROM reservations r " +
                "JOIN pets p ON r.pet_id = p.pet_id " +
                "JOIN rooms rm ON r.room_id = rm.room_id " +
                "JOIN payments py ON r.reservation_id = py.reservation_id " +
                "WHERE py.payment_status = 'Success' " +
                "ORDER BY r.reservation_id DESC";

        List<Object[]> daftar = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("reservation_id");
                Timestamp ts = rs.getTimestamp("reservation_date");
                String waktu = ts != null ? sdf.format(ts) : "-";
                String hewan = rs.getString("pet_type");
                String kamar = rs.getString("room_type");
                int durasi = rs.getInt("duration");
                long total = rs.getBigDecimal("total_price").longValue();

                daftar.add(new Object[]{
                        id,
                        waktu,
                        hewan,
                        kamar,
                        durasi + " hari",
                        theme_pethotel.formatRupiahTabel(total)
                });
            }
        }
        return daftar;
    }
}

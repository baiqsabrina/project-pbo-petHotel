package view;

public class Kamar {
    public static final Kamar STANDARD = new Kamar("Standard", 50_000, "kamar dasar, ventilasi biasa");
    public static final Kamar PREMIUM = new Kamar("Premium", 100_000, "AC, area bermain");
    public static final Kamar VIP = new Kamar("VIP", 150_000, "AC, area bermain, kamera pantau");

    private final String nama;
    private final int hargaPerHari;
    private final String keterangan;

    Kamar(String nama, int hargaPerHari, String keterangan) {
        this.nama = nama;
        this.hargaPerHari = hargaPerHari;
        this.keterangan = keterangan;
    }

    public String getNama() {
        return nama;
    }

    public int getHargaPerHari() {
        return hargaPerHari;
    }

    public String getKeterangan() {
        return keterangan;
    }
}

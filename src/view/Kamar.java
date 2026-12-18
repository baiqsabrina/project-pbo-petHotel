package view;

public enum Kamar {
    STANDARD("Standard", 50_000, "kamar dasar, ventilasi biasa"),
    PREMIUM("Premium", 100_000, "AC, area bermain"),
    VIP("VIP", 150_000, "AC, area bermain, kamera pantau");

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

# Pet Hotel Management System

Aplikasi desktop berbasis **Java Swing + MySQL (JDBC)** untuk memesan penitipan hewan (kucing, anjing, kelinci) di pet hotel. Pengguna memilih hewan, memilih tipe kamar dan durasi, membayar dalam batas waktu 10 detik, lalu pesanan tersimpan ke database dan bisa dilihat di halaman riwayat.

---

## Tim & Pembagian Tugas

| | **Nadine** | **Sabrina** | **Sultan** | **Adit** |
|---|---|---|---|---|
| **File utama** | `Main.java`, `PilihHewanFrame.java`, `assets/` | `PilihKamarFrame.java`, `Kamar.java`, `Ui.java` | `PembayaranDialog.java` | `RiwayatFrame.java`, `Db.java`, `pethotel_db.sql`, `lib/` |
| **Inheritance** | `PilihHewanFrame extends JFrame` | `PilihKamarFrame extends JFrame` | `PembayaranDialog extends JDialog` | `MuatRiwayatThread extends Thread`, `RiwayatFrame extends JFrame` |
| **Abstract** | Membuat `BaseFrame.java` (abstract) | Implement `BaseFrame` di `PilihKamarFrame` | Membuat `BaseDialog.java` (abstract), implement di `PembayaranDialog` | Implement `BaseFrame` di `RiwayatFrame` |
| **GUI** | Frame pilih hewan (kartu hewan, header, tombol riwayat) | Frame pilih kamar (radio, combo durasi, total biaya) + helper UI | Dialog pembayaran (ringkasan, tombol konfirmasi) | Frame riwayat (tabel, status, tombol muat ulang) |
| **Thread** | `Timer` jam berjalan + `SwingUtilities.invokeLater` di `Main` | `ProsesSimpanPesananTask` (`Runnable`) | `Timer` hitung mundur 10 detik + menjalankan `new Thread(task)` | `MuatRiwayatThread` |

### Urutan push

1. **Nadine** push `BaseFrame.java` dan **Sultan** push `BaseDialog.java` lebih dulu (dipakai oleh anggota lain).
2. **Sabrina** dan **Adit** `git pull` dulu, lalu push bagian masing-masing.
3. Tiap orang hanya mengubah file miliknya, sehingga risiko konflik merge kecil.

### Checklist

- [ ] Nadine: `Main.java`, `PilihHewanFrame.java`, `assets/`, `BaseFrame.java`
- [ ] Sabrina: `PilihKamarFrame.java`, `Kamar.java`, `Ui.java`, `ProsesSimpanPesananTask.java`
- [ ] Sultan: `PembayaranDialog.java`, `BaseDialog.java`
- [ ] Adit: `RiwayatFrame.java`, `MuatRiwayatThread.java`, `Db.java`, `pethotel_db.sql`, `lib/`

> **Catatan Abstract:** pada kode saat ini belum ada abstract class. `BaseFrame` dan `BaseDialog` adalah tambahan baru yang berisi pengaturan dasar window (ukuran, posisi, `setResizable`) dan satu method abstrak, misalnya `buatUI()`, yang diisi oleh masing-masing frame/dialog.

---

## 🔄 Alur Aplikasi

```
PilihHewanFrame  ──Pilih hewan──▶  PilihKamarFrame  ──Lanjut ke Pembayaran──▶  PembayaranDialog
      │                                  ▲                                            │
      │                                  └───────────── Kembali ──────────────────────┤
      │                                                                               │
      └──List pesanan──▶ RiwayatFrame                          Konfirmasi ──▶ simpan ke DB (thread)
                              ▲                                                       │
                              └──────────── kembali ke PilihHewanFrame ◀──────────────┘
```

1. **Pilih hewan**: Cat, Dog, atau Rabbit.
2. **Pilih kamar dan durasi**: Standard, Premium, atau VIP, 1 sampai 14 hari. Total biaya dihitung langsung.
3. **Pembayaran**: dialog modal dengan countdown 10 detik. Jika waktu habis, pembayaran dibatalkan.
4. **Konfirmasi**: pesanan disimpan ke database di thread terpisah supaya UI tidak freeze.
5. **Riwayat**: daftar pesanan yang sudah dibayar dimuat dari database di thread terpisah.

---

## 📁 Struktur Project

```
pethotel/
├── assets/                 # gambar kartu hewan (anjing, kelinci, kucing)
├── lib/                    # mysql-connector-j (JDBC driver)
├── src/                    # source code Java
│   ├── Main.java
│   ├── Ui.java
│   ├── Kamar.java
│   ├── Db.java
│   ├── PilihHewanFrame.java
│   ├── PilihKamarFrame.java
│   ├── PembayaranDialog.java
│   ├── RiwayatFrame.java
│   ├── ProsesSimpanPesananTask.java
│   └── MuatRiwayatThread.java
├── pethotel_db.sql         # skema + data awal database
└── bin/                    # hasil kompilasi (.class)
```

---

## 🧩 Penjelasan Kode per File

### `Main.java` (Nadine)
Titik masuk aplikasi. Mengatur Look and Feel sistem, lalu membuka `PilihHewanFrame` lewat `SwingUtilities.invokeLater` agar GUI dibuat di *Event Dispatch Thread* (EDT).

### `PilihHewanFrame.java` (Nadine)
Frame 1 (700x500), `extends JFrame`.
- Header berisi judul **PET HOTEL** dan jam aktif (`HH:mm:ss`) yang diperbarui tiap detik oleh `javax.swing.Timer`.
- Tiga kartu hewan dibuat oleh `buatKartuHewan()`: gambar dari `assets/` (kalau file tidak ada, tampil teks pengganti), nama, deskripsi, dan tombol **Pilih hewan**.
- Tombol **List pesanan yang sudah dipesan** membuka `RiwayatFrame`.
- `dispose()` di-override untuk menghentikan timer agar tidak bocor.

### `PilihKamarFrame.java` (Sabrina)
Frame 2 (600x480), `extends JFrame`.
- `JRadioButton` untuk tipe kamar (default Premium), dikelompokkan dengan `ButtonGroup`.
- `JComboBox` durasi 1 sampai 14 hari (default 3 hari).
- `perbaruiTotal()` menghitung ulang total biaya setiap kali pilihan berubah.
- Tombol **Kembali** ke frame 1 dan **Lanjut ke Pembayaran** membuka `PembayaranDialog`.

### `Kamar.java` (Sabrina)
`enum` tipe kamar: `STANDARD` (Rp 50.000), `PREMIUM` (Rp 100.000), `VIP` (Rp 150.000). Menyimpan nama, harga per hari, dan keterangan fasilitas.

### `Ui.java` (Sabrina)
Kelas utilitas (`final`, constructor private) yang berisi:
- Palet warna aplikasi (`BG_KREM`, `HEADER_BIRU`, `TOMBOL_HIJAU`, dll).
- `formatRupiah()` dan `formatRupiahTabel()` untuk format mata uang lokal Indonesia.
- Pembuat tombol: `buatTombol()` (warna solid) dan `buatTombolSekunder()` (putih, border tipis).
- Popup: `tampilPeringatan()`, `tampilSukses()` (ikon centang hijau digambar dengan `Graphics2D`), dan `tampilError()`.

### `PembayaranDialog.java` (Sultan)
Frame 3 (400x320), `extends JDialog` modal.
- Menampilkan ringkasan pesanan: hewan, kamar, durasi, tarif per hari, total.
- `Timer` hitung mundur 10 detik. Jika habis, dialog ditutup dan muncul peringatan pembayaran dibatalkan.
- `prosesKonfirmasi()` menghentikan timer, menonaktifkan tombol (mencegah klik ganda), lalu menjalankan `ProsesSimpanPesananTask` di thread baru.
- `selesaiSimpan()` dipanggil saat sukses: menampilkan popup sukses lalu kembali ke frame 1. `gagalSimpan()` dipanggil saat gagal: menampilkan popup error.

### `ProsesSimpanPesananTask.java` (Sabrina)
`implements Runnable`. Memanggil `Db.simpanPesanan()` di background. Hasilnya dikirim kembali ke UI lewat `SwingUtilities.invokeLater` (`selesaiSimpan` atau `gagalSimpan`).

### `RiwayatFrame.java` (Adit)
Frame riwayat (700x480), `extends JFrame`.
- `JTable` dengan `DefaultTableModel` yang tidak bisa diedit. Kolom: No., Waktu pesanan, Hewan, Kamar, Durasi, Total harga.
- `muatData()` mengosongkan tabel, lalu menjalankan `MuatRiwayatThread`.
- `tampilkan()` mengisi tabel. Nomor pemuatan (`idPemuatan`) dipakai untuk mengabaikan hasil thread lama jika pengguna menekan **Muat ulang** berkali-kali.

### `MuatRiwayatThread.java` (Adit)
`extends Thread`. Mengambil data lewat `Db.ambilRiwayatPesanan()` di background, lalu mengirim hasilnya ke `RiwayatFrame.tampilkan()` lewat `invokeLater` (berisi `null` jika gagal).

### `Db.java` (Adit)
Akses database MySQL dengan JDBC (kelas `final`, constructor private).
- `getConnection()` membuka koneksi ke `pethotel_db` (`localhost:3306`, user `root`, tanpa password, timeout 3 detik).
- `simpanPesanan()` melakukan satu **transaksi**: cari `pet_id` dan `room_id`, insert ke `reservations`, lalu insert ke `payments` dengan status `Success`. Jika ada error, di-`rollback`.
- `ambilRiwayatPesanan()` mengambil pesanan berstatus `Success` (JOIN `reservations`, `pets`, `rooms`, `payments`), diurutkan dari ID terbesar.

---

## 🧵 Penjelasan Empat Modul

### 1. Inheritance
| Kelas | Mewarisi | Fungsi |
|---|---|---|
| `PilihHewanFrame`, `PilihKamarFrame`, `RiwayatFrame` | `JFrame` | Window utama aplikasi |
| `PembayaranDialog` | `JDialog` | Dialog modal pembayaran |
| `MuatRiwayatThread` | `Thread` | Thread pemuat riwayat |

### 2. Abstract
`BaseFrame` (abstract, turunan `JFrame`) dan `BaseDialog` (abstract, turunan `JDialog`) menyediakan pengaturan dasar window dan method abstrak `buatUI()`. Setiap frame/dialog wajib mengimplementasikannya sesuai tampilannya sendiri.

### 3. GUI (Java Swing)
- Layout: `BorderLayout`, `GridLayout`, `BoxLayout`, `FlowLayout`.
- Komponen: `JLabel`, `JButton`, `JRadioButton`, `JComboBox`, `JTable`, `JScrollPane`, `JOptionPane`.
- Tampilan konsisten lewat palet warna dan helper di `Ui.java`.

### 4. Thread
| Mekanisme | Lokasi | Tujuan |
|---|---|---|
| `javax.swing.Timer` | `PilihHewanFrame` | Jam berjalan tiap 1 detik |
| `javax.swing.Timer` | `PembayaranDialog` | Countdown pembayaran 10 detik |
| `Runnable` + `new Thread()` | `ProsesSimpanPesananTask` | Simpan pesanan ke DB tanpa freeze UI |
| `extends Thread` | `MuatRiwayatThread` | Muat riwayat dari DB tanpa freeze UI |
| `SwingUtilities.invokeLater` | `Main` + kedua thread | Mengembalikan update UI ke EDT |

---

## 🗄️ Database

Nama database: `pethotel_db`. Tabel: `pets`, `rooms`, `reservations`, `payments`.

1. Buat database lebih dulu (file SQL tidak berisi `CREATE DATABASE`):
   ```sql
   CREATE DATABASE pethotel_db;
   ```
2. Import `pethotel_db.sql` ke database tersebut (lewat phpMyAdmin atau `mysql -u root pethotel_db < pethotel_db.sql`).
3. Pastikan MySQL berjalan di `localhost:3306`. Kredensial default ada di `Db.java` (`root`, tanpa password). Sesuaikan jika berbeda.

> ⚠️ Harga di `rooms.daily_price` (30.000 / 45.000 / 60.000) berbeda dengan harga di enum `Kamar` (50.000 / 100.000 / 150.000). Aplikasi memakai harga dari enum `Kamar` untuk menghitung `total_price`, sedangkan `daily_price` tidak dipakai.

---

## ▶️ Cara Menjalankan

Prasyarat: **JDK 11+** dan **MySQL** aktif.

**Linux / macOS**
```bash
javac -cp "lib/*" -d bin src/*.java
java -cp "bin:lib/*" Main
```

**Windows**
```bat
javac -cp "lib/*" -d bin src/*.java
java -cp "bin;lib/*" Main
```

Jalankan dari folder root project agar path `assets/` terbaca. Di VS Code, konfigurasi sudah tersedia di `.vscode/settings.json`.

> 💡 Sebaiknya folder `bin/` dimasukkan ke `.gitignore` karena berisi hasil kompilasi.

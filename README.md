# Pet Hotel Management System

Aplikasi desktop berbasis Java Swing untuk simulasi pemesanan penitipan hewan. Pengguna memilih hewan, tipe kamar, dan durasi, lalu mengonfirmasi pembayaran dalam 10 detik. Transaksi yang berhasil disimpan otomatis ke database MySQL.

Aplikasi ini tidak memakai login maupun halaman CRUD manual.

## Anggota Tim

| Nama | Peran |
|---|---|
| Nadine | Model hewan dan Frame 1 |
| Sabrina | Frame 2 dan perhitungan biaya |
| Sultan | Frame 3 dan hitung mundur |
| Adit | Database dan integrasi |

## Alur Aplikasi

| Frame | Nama | Isi | Tombol |
|---|---|---|---|
| 1 | Pemilihan Hewan | Pilihan Cat, Dog, Rabbit beserta gambar | Next |
| 2 | Kamar dan Durasi | Standard, Premium, VIP, jumlah hari, total otomatis | Payment |
| 3 | Konfirmasi Pembayaran | Ringkasan, total, hitung mundur 10 detik | OK |

Jika OK ditekan sebelum waktu habis, data disimpan. Jika waktu habis, pembayaran dibatalkan dan tidak ada data yang disimpan.

## Teknologi

- Java (JDK 17 atau lebih baru) dan Java Swing
- MySQL melalui Laragon
- MySQL Connector/J (JDBC)

## Struktur Kode

```text
PetHotel/
├── README.md
├── docs/
│   └── PetHotel_UML.drawio
├── lib/
│   └── mysql-connector-j-<versi>.jar
├── database/
│   └── pethotel_db.sql            # hasil export database
├── resources/
│   └── images/
│       ├── cat.png
│       ├── dog.png
│       └── rabbit.png
└── src/
    └── pethotel/
        ├── Main.java
        ├── model/
        │   ├── Pet.java            # abstract class
        │   ├── Cat.java
        │   ├── Dog.java
        │   ├── Rabbit.java
        │   ├── RoomType.java       # enum
        │   ├── Booking.java
        │   └── Payment.java
        ├── view/
        │   ├── PetSelectionFrame.java
        │   ├── RoomSelectionFrame.java
        │   └── PaymentDialog.java
        ├── thread/
        │   └── CountdownThread.java
        └── database/
            ├── DatabaseConnection.java
            └── BookingDAO.java
```

## Penerapan Materi PBO

| Materi | Penerapan |
|---|---|
| Abstract class | `Pet` sebagai kelas dasar |
| Inheritance | `Cat`, `Dog`, `Rabbit` mewarisi `Pet` |
| Polymorphism | `getDailyRate()` menghasilkan tarif berbeda tiap hewan |
| Encapsulation | Atribut `private`/`protected`, diakses lewat method |
| Thread | `CountdownThread` menjalankan hitung mundur |

## Tarif dan Rumus Biaya

**Total = (tarif hewan + harga kamar) × jumlah hari**

Nominal berikut adalah contoh awal dan perlu disepakati tim.

| Hewan | Tarif per hari |
|---|---|
| Cat | Rp50.000 |
| Dog | Rp75.000 |
| Rabbit | Rp40.000 |

| Kamar | Harga per hari |
|---|---|
| Standard | Rp50.000 |
| Premium | Rp100.000 |
| VIP | Rp150.000 |

Contoh: Cat, Premium, 3 hari = (50.000 + 100.000) × 3 = **Rp450.000**.

## Database

Nama database: **`pethotel_db`**, berisi tabel `pets`, `rooms`, `reservations`, dan `payments`.

> **Perlu dicek:** susunan kolom di bawah adalah rancangan. Cocokkan dengan tabel yang sudah dibuat (jalankan `DESCRIBE nama_tabel;` di HeidiSQL), lalu perbarui bagian ini jika berbeda.

| Tabel | Kolom | Fungsi |
|---|---|---|
| `pets` | `id` (PK), `type`, `daily_rate` | Data jenis hewan |
| `rooms` | `id` (PK), `type`, `price` | Data tipe kamar |
| `reservations` | `id` (PK), `pet_id` (FK), `room_id` (FK), `days`, `total_cost`, `created_at` | Data pemesanan |
| `payments` | `id` (PK), `reservation_id` (FK), `amount`, `paid_at` | Data pembayaran |

Relasi:

- Satu data `pets` dapat dipakai banyak `reservations`.
- Satu data `rooms` dapat dipakai banyak `reservations`.
- Satu `reservations` memiliki satu `payments`.

Tabel `pets` dan `rooms` diisi sekali di awal. Nilainya harus sama dengan tarif di kode Java.

## Cara Menjalankan

1. Buka Laragon, lalu klik **Start All**.
2. Klik **Database** untuk membuka HeidiSQL.
3. Pastikan `pethotel_db` dan keempat tabelnya ada. Di komputer anggota lain, import `database/pethotel_db.sql` dulu.
4. Buka proyek di NetBeans, IntelliJ IDEA, atau VS Code.
5. Tambahkan file `.jar` MySQL Connector/J di folder `lib/` ke library proyek.
6. Jalankan `Main.java`.

Konfigurasi koneksi bawaan Laragon (sesuaikan jika sudah diubah):

```java
private static final String URL = "jdbc:mysql://localhost:3306/pethotel_db";
private static final String USER = "root";
private static final String PASSWORD = "";
```

## Pembagian Tugas

### 1. Nadine: Model Hewan dan Frame 1

**File:** `Pet.java`, `Cat.java`, `Dog.java`, `Rabbit.java`, `PetSelectionFrame.java`, `Main.java`

- [ ] Membuat abstract class `Pet` dan tiga turunannya.
- [ ] Menyiapkan gambar Cat, Dog, dan Rabbit.
- [ ] Membuat pilihan hewan dengan `JRadioButton` dan `ButtonGroup`.
- [ ] Menampilkan peringatan jika belum ada hewan yang dipilih.
- [ ] Membuka Frame 2 lewat tombol Next dan mengirim objek `Pet`.

### 2. Sabrina: Frame 2 dan Perhitungan Biaya

**File:** `RoomType.java`, `Booking.java`, `RoomSelectionFrame.java`

- [ ] Membuat enum `RoomType` beserta harganya.
- [ ] Membuat class `Booking` dan method `calculateTotal()`.
- [ ] Membuat pilihan kamar dan `JSpinner` jumlah hari (minimal 1).
- [ ] Memperbarui total setiap kali kamar atau jumlah hari berubah.
- [ ] Membuka Frame 3 lewat tombol Payment dan mengirim objek `Booking`.

### 3. Sultan: Frame 3 dan Hitung Mundur

**File:** `Payment.java`, `PaymentDialog.java`, `CountdownThread.java`

- [ ] Membuat `JDialog` berisi ringkasan pesanan dan total biaya.
- [ ] Membuat hitung mundur 10 detik dengan `Thread`.
- [ ] Memperbarui label waktu lewat `SwingUtilities.invokeLater`.
- [ ] Menghentikan thread saat OK ditekan atau dialog ditutup.
- [ ] Membatalkan pembayaran otomatis saat waktu habis.
- [ ] Memanggil `BookingDAO.save()` saat pembayaran dikonfirmasi.

### 4. Adit: Database dan Integrasi

**File:** `DatabaseConnection.java`, `BookingDAO.java`, `pethotel_db.sql`

- [ ] Memeriksa struktur tabel dan mengisi data awal `pets` dan `rooms`.
- [ ] Membuat koneksi JDBC ke `pethotel_db`.
- [ ] Menyimpan `reservations` dan `payments` dengan `PreparedStatement`.
- [ ] Memakai `commit` dan `rollback` agar kedua data tersimpan bersamaan.
- [ ] Menampilkan pesan jika koneksi atau penyimpanan gagal.
- [ ] Export database dan menggabungkan kode semua anggota.

### Tugas Bersama

- [ ] Menyepakati nama class, method, dan tarif sebelum mulai.
- [ ] Menguji aplikasi.
- [ ] Menyesuaikan UML dengan hasil akhir.
- [ ] Menyusun laporan dan presentasi.

## Kesepakatan Antarbagian

Method berikut menghubungkan pekerjaan antaranggota, jadi jangan diubah tanpa memberi tahu tim.

| Method | Dibuat oleh | Dipakai oleh |
|---|---|---|
| `getName()`, `getDailyRate()` | Nadine | Sabrina, Sultan, Adit |
| `RoomSelectionFrame(Pet pet)` | Sabrina | Nadine |
| `calculateTotal()` | Sabrina | Sultan, Adit |
| `PaymentDialog(JFrame parent, Booking booking)` | Sultan | Sabrina |
| `boolean save(Booking booking, Payment payment)` | Adit | Sultan |

## Urutan Pengerjaan

1. Semua menyepakati struktur proyek dan database.
2. Nadine membuat model hewan, Adit membuat koneksi database.
3. Sabrina membuat Frame 2.
4. Sultan membuat Frame 3.
5. Adit menggabungkan seluruh bagian.
6. Semua melakukan pengujian dan perbaikan.

## Skenario Pengujian

| No | Skenario | Hasil yang diharapkan |
|---|---|---|
| 1 | Klik Next tanpa memilih hewan | Muncul peringatan |
| 2 | Cat, Premium, 3 hari | Total Rp450.000 |
| 3 | Ubah tipe kamar atau jumlah hari | Total langsung berubah |
| 4 | Klik OK sebelum 10 detik | Data masuk ke `reservations` dan `payments` |
| 5 | Biarkan waktu habis | Pembayaran batal, tidak ada data baru |
| 6 | Matikan MySQL, lalu klik OK | Muncul pesan gagal, aplikasi tidak tertutup |

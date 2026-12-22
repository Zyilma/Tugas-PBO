# MyShelf: Katalog Bacaan (Java Swing + JDBC + Thread)

---

## Ringkasan Fitur & Arsitektur

- **CRUD**: menambah, menampilkan, memperbarui (status, rating, progres), dan menghapus data. Fitur hapus tersedia di `KatalogBacaanThread.java`.
- **DAO**: perintah SQL dipisahkan di `BacaanDAO.java` dan memakai `PreparedStatement`.
- **Non-blocking GUI**: `KatalogBacaanThread.java` menjalankan operasi database di `Thread` terpisah, menonaktifkan tombol selama proses, menampilkan status ("Loading...", "Saving...", "Ready"), lalu memperbarui tampilan lewat `SwingUtilities.invokeLater`.
- **Cari & filter**: pencarian judul dan filter Semua, Sedang Dibaca, Selesai, Wishlist.
- **Tema**: Soft Indigo & Periwinkle.

---

## Struktur Proyek

```
project/
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── dao/
│   │   ├── BacaanDAO.java
│   │   └── DBUtil.java
│   ├── GUI/
│   │   ├── KatalogBacaan.java
│   │   └── KatalogBacaanThread.java
│   └── Model/
│       ├── Bacaan.java
│       └── ConnectTest.java
├── katalog_bacaan.sql
└── README.md
```

---

## Fungsi Setiap File

| File | Fungsi |
|---|---|
| `Model/Bacaan.java` | Wadah data satu bacaan: id, judul, kategori, status, rating, progres. |
| `Model/ConnectTest.java` | Menguji koneksi Java ke database. |
| `dao/DBUtil.java` | Mengatur koneksi dan persiapan database. |
| `dao/BacaanDAO.java` | Operasi data: `ambilSemua()`, `tambah()`, `ubah()`, `hapus()`. |
| `GUI/KatalogBacaan.java` | Tampilan utama versi tanpa background thread. |
| `GUI/KatalogBacaanThread.java` | Tampilan utama dengan background thread dan tombol Hapus. |
| `katalog_bacaan.sql` | Script SQL database. |
| `lib/mysql-connector-j-*.jar` | Driver JDBC MySQL. |

---

## Alur Threading

```
Klik tombol (EDT)
  → Validasi input dan ambil nilai form
  → Nonaktifkan tombol, tampilkan status
  → Jalankan DAO di background thread (DB-Load, DB-Save, DB-Update, DB-Delete)
  → Kembali ke EDT lewat SwingUtilities.invokeLater
  → Perbarui daftar, aktifkan tombol kembali
```

Checkbox **Simulate DB delay (1.2s)** aktif secara default agar proses threading mudah diamati.

---

## Cara Menjalankan

1. Start **MySQL** di XAMPP.
2. Siapkan database, misalnya dengan mengimpor `katalog_bacaan.sql` di phpMyAdmin.
3. Sesuaikan nama database, user, dan password di `DBUtil.java`.
4. Dari folder `project`, jalankan (Windows):

```
javac -d out -sourcepath . src/GUI/KatalogBacaanThread.java
java -cp "out;lib/mysql-connector-j-26.10.0.jar" src.GUI.KatalogBacaanThread
```

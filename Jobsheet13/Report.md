# Laporan Jobsheet 13 – Implementasi JDBC dan Integrasi MySQL pada Aplikasi Perpustakaan

## 1. Tujuan Praktikum

Pada jobsheet ini saya melanjutkan pengembangan aplikasi perpustakaan dari jobsheet sebelumnya. Penyimpanan data yang sebelumnya menggunakan `ArrayList` dikembangkan agar dapat terhubung dengan database MySQL melalui JDBC (*Java Database Connectivity*).

Praktikum mencakup pembuatan koneksi database, penggunaan perintah SQL melalui Java, pengambilan data, serta implementasi operasi CRUD pada data kategori dan buku.

## 2. Struktur Program

Struktur source code yang digunakan:

```text
perpustakaan-gui/
└── src/
    ├── backend/
    │   ├── DBHelper.java
    │   ├── Kategori.java
    │   └── Buku.java
    ├── frontend/
    │   ├── FrmKategori.java
    │   ├── FrmBuku.java
    │   └── TestBackend.java
    └── perpustakaan/
        └── gui/
            └── PerpustakaanGui.java
```

Perubahan utama dibandingkan jobsheet sebelumnya terdapat pada package `backend`. Class `DBHelper` ditambahkan untuk mengelola koneksi database, sedangkan class `Kategori` dan `Buku` menggunakan perintah SQL untuk mengakses data.

## 3. Persiapan Database dan JDBC

### 3.1 Database MySQL

Program menggunakan database bernama `dbperpus`. Database tersebut perlu memiliki tabel `kategori` dan `buku` dengan kolom yang sesuai dengan query pada source code.

Kolom yang digunakan pada tabel kategori:

- `idkategori`
- `nama`
- `keterangan`

Kolom yang digunakan pada tabel buku:

- `idbuku`
- `judul`
- `penerbit`
- `penulis`
- `idkategori`

Kolom `idkategori` pada tabel buku digunakan untuk menghubungkan data buku dengan kategori yang dipilih.

### 3.2 Class `DBHelper`

Class `DBHelper` dibuat untuk menyediakan koneksi ke MySQL melalui JDBC.

Konfigurasi koneksi menggunakan:

- URL JDBC: `jdbc:mysql://localhost:3306/dbperpus`
- Username: `root`
- Password: disesuaikan dengan konfigurasi MySQL lokal.

Method `getConnection()` menggunakan `DriverManager.getConnection()` untuk membuat koneksi dan mengembalikan objek `Connection`.

Dengan adanya class ini, class backend dapat menggunakan koneksi database melalui satu method tanpa menuliskan konfigurasi koneksi berulang kali.

## 4. Implementasi Backend dengan JDBC

### 4.1 Class `Kategori`

Class `Kategori` dikembangkan agar operasi data dapat dilakukan melalui database MySQL.

Method yang menggunakan JDBC antara lain:

| Method | Perintah SQL | Fungsi |
|---|---|---|
| `getById(int id)` | `SELECT` dengan `WHERE` | Mengambil kategori berdasarkan ID |
| `getAll()` | `SELECT * FROM kategori` | Mengambil seluruh kategori |
| `save()` | `INSERT` / `UPDATE` | Menambah atau memperbarui kategori |
| `delete()` | `DELETE` dengan `WHERE` | Menghapus kategori berdasarkan ID |

Pada method `save()`, program memeriksa nilai `idkategori`. Jika ID masih bernilai `0`, program menjalankan `INSERT`. Jika ID sudah tersedia, program menjalankan `UPDATE`.

`PreparedStatement` digunakan untuk memasukkan nilai parameter ke dalam query SQL. Setelah proses `INSERT`, `getGeneratedKeys()` digunakan untuk memperoleh ID yang dibuat secara otomatis oleh database.

**Catatan hasil audit source code:** method `search(String keyword)` pada versi project ini masih menggunakan daftar `DATA` berbasis `ArrayList`, bukan query JDBC. Karena itu, fitur pencarian kategori belum sepenuhnya berpindah ke database dan perlu diperbaiki jika diwajibkan oleh jobsheet.

### 4.2 Class `Buku`

Class `Buku` menggunakan JDBC untuk mengakses tabel buku dan kategori.

Pada class ini terdapat konstanta query `SELECT` yang menggunakan `JOIN`:

```sql
SELECT b.idbuku, b.judul, b.penerbit, b.penulis,
       k.idkategori, k.nama, k.keterangan
FROM buku b
JOIN kategori k ON b.idkategori = k.idkategori
```

Query tersebut digunakan agar informasi buku dan kategori dapat diambil secara bersamaan.

Method `fromRow(ResultSet rs)` mengubah satu baris hasil query menjadi objek `Buku` yang memiliki objek `Kategori`.

Operasi yang diimplementasikan:

| Method | Perintah SQL | Fungsi |
|---|---|---|
| `getById(int id)` | `SELECT` + `WHERE` | Mengambil buku berdasarkan ID |
| `getAll()` | `SELECT` + `JOIN` | Mengambil seluruh buku beserta kategori |
| `search(String keyword)` | `SELECT` + `LIKE` | Mencari judul, penerbit, atau penulis |
| `save()` | `INSERT` / `UPDATE` | Menambah atau memperbarui buku |
| `delete()` | `DELETE` + `WHERE` | Menghapus buku berdasarkan ID |

Pada proses penambahan buku, nilai kategori disimpan menggunakan ID kategori yang dipilih. Dengan demikian, relasi antara tabel buku dan kategori tetap terjaga.

## 5. Integrasi JDBC dengan GUI

### 5.1 Form Kategori

Form `FrmKategori` menggunakan objek `Kategori` untuk melakukan operasi data. Ketika form dibuka, method `tampilkanData()` mengambil data kategori melalui backend dan memasukkannya ke `JTable`.

Tombol Simpan mengambil nilai dari text field, membentuk objek `Kategori`, kemudian memanggil method `save()`. Tombol Hapus mengambil ID dari baris tabel yang dipilih dan memanggil method `delete()`.

### 5.2 Form Buku

Form `FrmBuku` menggunakan objek `Buku` untuk mengelola data buku. Method `isiComboKategori()` mengambil daftar kategori dari backend dan memasukkannya ke dalam `JComboBox`.

Ketika tombol Simpan ditekan, program mengambil judul, penulis, penerbit, serta kategori yang dipilih. Data tersebut digunakan untuk membentuk objek `Buku`, kemudian method `save()` dipanggil untuk melakukan `INSERT` atau `UPDATE`.

Tabel buku menampilkan data yang diperoleh dari backend. Saat baris dipilih, program mengambil kembali detail buku berdasarkan ID. Tombol Hapus dan Cari juga memanggil method backend yang sesuai.

## 6. Pengujian Backend

Pengujian koneksi dan operasi backend dilakukan melalui class `TestBackend`.

Urutan pengujian yang ditulis pada class tersebut adalah:

1. Membuka koneksi database melalui `DBHelper.getConnection()`.
2. Menampilkan seluruh data buku.
3. Mengambil data buku berdasarkan ID.
4. Melakukan pencarian buku menggunakan kata kunci.
5. Menambahkan data buku baru.
6. Memperbarui judul buku yang baru ditambahkan.
7. Menghapus kembali data buku pengujian.

Pengujian tersebut digunakan untuk memeriksa koneksi JDBC dan operasi CRUD pada class `Buku`.

| No. | Pengujian | Indikator keberhasilan |
|---|---|---|
| 1 | Koneksi database | `Connection` berhasil diperoleh |
| 2 | Menampilkan semua buku | Data buku ditampilkan dari database |
| 3 | Mengambil buku berdasarkan ID | Detail buku yang sesuai ditampilkan |
| 4 | Mencari buku | Data sesuai kata kunci ditemukan |
| 5 | INSERT buku | ID baru diperoleh dari generated keys |
| 6 | UPDATE buku | Perubahan dapat dibaca kembali dari database |
| 7 | DELETE buku | Data pengujian terhapus |

**Catatan dokumentasi:** source code `TestBackend` memuat seluruh skenario di atas, tetapi keberhasilan eksekusi aktual harus dibuktikan melalui output program. Tambahkan screenshot hasil pengujian koneksi dan CRUD dari NetBeans pada bagian ini.

## 7. Analisis

Penggunaan JDBC memungkinkan aplikasi menyimpan data secara permanen di MySQL. Berbeda dengan `ArrayList` pada jobsheet sebelumnya, data yang telah disimpan ke database dapat diakses kembali setelah aplikasi ditutup dan dijalankan ulang.

`PreparedStatement` digunakan untuk menjalankan query dengan parameter, sedangkan `ResultSet` digunakan untuk membaca hasil query `SELECT`. Pada class `Buku`, query `JOIN` memungkinkan aplikasi memperoleh data buku beserta kategori dalam satu proses pengambilan data.

Penggunaan `try-with-resources` membantu menutup objek koneksi, statement, dan result set secara otomatis setelah proses selesai.

Dari hasil pemeriksaan source code, operasi JDBC pada class `Buku` telah mencakup pengambilan data, pencarian, penambahan, pembaruan, dan penghapusan. Pada class `Kategori`, operasi pengambilan data berdasarkan ID, pengambilan seluruh data, penambahan, pembaruan, dan penghapusan sudah menggunakan JDBC, tetapi method pencarian masih perlu disesuaikan agar menggunakan database.

## 8. Kesimpulan

Pada Jobsheet 13, saya mengembangkan aplikasi perpustakaan agar dapat menggunakan database MySQL melalui JDBC. Saya membuat class `DBHelper` sebagai pengelola koneksi, mengimplementasikan query SQL pada class `Kategori` dan `Buku`, serta menghubungkan backend dengan form Java Swing.

Materi yang dipelajari meliputi koneksi JDBC, `Connection`, `PreparedStatement`, `Statement`, `ResultSet`, operasi CRUD, penggunaan generated keys, dan relasi tabel menggunakan `JOIN`.

Pengembangan ini menjadi kelanjutan dari jobsheet sebelumnya, yaitu mengubah penyimpanan data sementara menjadi penyimpanan berbasis database.

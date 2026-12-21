# Laporan Jobsheet 12 – Implementasi Backend dan GUI Aplikasi Perpustakaan

## 1. Tujuan Praktikum

Pada jobsheet ini saya mengembangkan aplikasi perpustakaan sederhana menggunakan Java. Praktikum berfokus pada pemisahan data dan tampilan aplikasi, pembuatan class backend untuk mengelola data kategori dan buku, serta pembuatan antarmuka menggunakan Java Swing.

Data pada backend versi ini disimpan sementara di dalam program menggunakan `ArrayList`, sehingga belum menggunakan database MySQL.

## 2. Struktur Program

Project dibagi menjadi beberapa package:

```text
perpustakaan-gui/
└── src/
    ├── backend/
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

**Package `backend`** berisi class dan proses pengelolaan data. **Package `frontend`** berisi form Java Swing untuk menampilkan dan mengolah data melalui antarmuka pengguna.

## 3. Implementasi Backend

### 3.1 Class `Kategori`

Class `Kategori` merepresentasikan data kategori buku dengan atribut:

- `idkategori`
- `nama`
- `keterangan`

Data kategori disimpan pada `ArrayList<Kategori>` bernama `DATA`. Variabel `nextId` digunakan untuk menghasilkan ID secara otomatis.

Beberapa method yang dibuat:

| Method | Fungsi |
|---|---|
| `getById(int id)` | Mengambil kategori berdasarkan ID |
| `getAll()` | Mengambil seluruh data kategori |
| `search(String keyword)` | Mencari kategori berdasarkan nama atau keterangan |
| `save()` | Menambahkan atau memperbarui kategori |
| `delete()` | Menghapus kategori berdasarkan ID |

Pada inisialisasi awal, program menyediakan tiga data kategori, yaitu Novel, Referensi, dan Komik.

Method `copy()` digunakan untuk mengembalikan salinan objek sehingga objek yang diberikan kepada pemanggil tidak langsung mengubah objek yang tersimpan pada daftar data.

Method `equals()` dan `hashCode()` menggunakan ID kategori sebagai identitas objek. Method `toString()` mengembalikan nama kategori sehingga objek kategori dapat ditampilkan dengan lebih mudah pada komponen `JComboBox`.

### 3.2 Class `Buku`

Class `Buku` merepresentasikan data buku dengan atribut:

- `idbuku`
- `kategori`
- `judul`
- `penerbit`
- `penulis`

Atribut `kategori` menggunakan objek `Kategori`, sehingga sebuah buku memiliki hubungan dengan kategori tertentu.

Class ini juga menggunakan `ArrayList<Buku>` sebagai penyimpanan data sementara. Method yang digunakan antara lain:

| Method | Fungsi |
|---|---|
| `getById(int id)` | Mengambil buku berdasarkan ID |
| `getAll()` | Mengambil seluruh data buku |
| `search(String keyword)` | Mencari buku berdasarkan judul, penerbit, atau penulis |
| `save()` | Menambahkan atau memperbarui data buku |
| `delete()` | Menghapus buku berdasarkan ID |

Data awal buku dibuat dengan menghubungkan objek buku ke objek kategori. Dengan demikian, data buku dapat menampilkan informasi kategori yang dimilikinya.

## 4. Implementasi GUI dengan Java Swing

### 4.1 Form Kategori (`FrmKategori`)

Form kategori digunakan untuk mengelola data kategori buku. Komponen yang digunakan meliputi:

- `JTextField` untuk ID kategori, nama, keterangan, dan kata kunci pencarian.
- `JButton` untuk menyimpan, menambahkan data baru, menghapus, dan mencari.
- `JTable` untuk menampilkan daftar kategori.

Method `tampilkanData()` mengambil seluruh data dari backend dan menampilkannya pada tabel. Method `tampilkan()` membentuk `DefaultTableModel` berdasarkan daftar kategori.

Ketika baris tabel dipilih, data kategori dimasukkan kembali ke dalam text field. Tombol Simpan digunakan untuk menambahkan atau memperbarui data berdasarkan ID. Tombol Hapus menghapus data yang dipilih setelah pengguna memberikan konfirmasi.

### 4.2 Form Buku (`FrmBuku`)

Form buku digunakan untuk mengelola informasi buku. Komponen yang digunakan meliputi:

- Text field untuk ID, judul, penulis, penerbit, dan pencarian.
- `JComboBox` untuk memilih kategori buku.
- Tombol Simpan, Tambah Baru, Hapus, dan Cari.
- `JTable` untuk menampilkan data buku.

Method `isiComboKategori()` mengambil data kategori dari backend dan memasukkannya ke dalam `JComboBox`.

Saat pengguna menyimpan data, program mengambil kategori yang dipilih melalui `getSelectedItem()`, kemudian membentuk objek `Buku`. ID buku dipertahankan agar method `save()` dapat membedakan proses penambahan dan pembaruan data.

Ketika sebuah baris tabel dipilih, program mengambil detail buku berdasarkan ID dan mengisi kembali komponen form, termasuk memilih kategori yang sesuai.

## 5. Pengujian Program

Pengujian backend dilakukan melalui class `TestBackend`. Program mengambil seluruh kategori, kemudian mengambil salah satu buku berdasarkan ID dan menampilkan judul beserta nama kategorinya.

Pengujian GUI dilakukan melalui form kategori dan form buku.

| No. | Pengujian | Hasil yang diharapkan |
|---|---|---|
| 1 | Menampilkan seluruh kategori | Data kategori tampil pada tabel |
| 2 | Menambahkan kategori | Data baru masuk ke daftar kategori |
| 3 | Memperbarui kategori | Data kategori berubah sesuai input |
| 4 | Menghapus kategori | Data yang dipilih terhapus |
| 5 | Mencari kategori | Tabel menampilkan hasil pencarian |
| 6 | Menampilkan seluruh buku | Data buku tampil pada tabel |
| 7 | Memilih kategori buku | Kategori dapat dipilih melalui `JComboBox` |
| 8 | Menambahkan atau memperbarui buku | Data buku tersimpan pada backend |
| 9 | Menghapus buku | Data buku yang dipilih terhapus |
| 10 | Mencari buku | Tabel menampilkan buku sesuai kata kunci |

**Catatan dokumentasi:** tabel di atas merupakan skenario pengujian berdasarkan fitur yang tersedia pada source code. Hasil aktual setiap pengujian perlu didokumentasikan menggunakan screenshot ketika program dijalankan.

## 6. Analisis

Pada jobsheet ini, pengelolaan data dipisahkan dari antarmuka. Class `Kategori` dan `Buku` bertanggung jawab terhadap data dan operasi pengelolaannya, sedangkan `FrmKategori` dan `FrmBuku` bertanggung jawab terhadap interaksi pengguna.

Penggunaan `ArrayList` memudahkan penyimpanan dan pengolahan data selama program berjalan. Namun, data tersebut masih bersifat sementara. Ketika program ditutup, data yang ditambahkan atau diubah tidak disimpan secara permanen.

Hubungan antara class `Buku` dan `Kategori` juga memperlihatkan penggunaan objek sebagai atribut dari objek lain. Pada antarmuka, hubungan tersebut dimanfaatkan untuk menampilkan pilihan kategori melalui `JComboBox`.

## 7. Kesimpulan

Pada Jobsheet 12, saya telah mengembangkan backend sederhana untuk mengelola data kategori dan buku menggunakan `ArrayList`, serta menghubungkannya dengan antarmuka Java Swing.

Saya mempelajari penggunaan class dan object, method untuk operasi data, `JTable`, `DefaultTableModel`, `JComboBox`, dan event handling pada Java Swing. Implementasi ini menjadi dasar untuk pengembangan berikutnya, yaitu mengganti penyimpanan sementara dengan database menggunakan JDBC.

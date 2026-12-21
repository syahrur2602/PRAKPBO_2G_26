Laporan Praktikum Pemrograman Berbasis Objek

Jobsheet 7 - Overloading dan Overriding

Identitas Mahasiswa

Nama : Syahrur Ramadhan

NIM : 254107020008

Kelas : TI-2G

Repository : https://github.com/syahrur2602/PRAKPBO_2G_26/tree/main/Jobsheet7

3. Percobaan

3.1 Percobaan 1 - Overloading Method (Perkalian)

Output

![alt text](img/percobaan-1.png)

3.2 Pertanyaan Percobaan 1

1. Sebutkan method hasil overloading pada Perkalian dan pembeda tiap pasangannya (jumlah, tipe, atau urutan parameter).

Jawab: Method `kali(int, int)` dan `kali(int, int, int)` dibedakan oleh jumlah parameter. `kali(int, int)` dan `kali(double, double)` dibedakan oleh tipe parameter. Method `tampilkan(int, String)` dan `tampilkan(String, int)` dibedakan oleh urutan tipe parameter.

2. Pada p.kali(25.5, 4.0), versi kali() mana yang dipanggil? Mengapa bukan versi int?

Jawab: Versi yang dipanggil adalah `kali(double, double)`. Karena argumen yang diberikan bertipe double, sehingga versi int tidak cocok; konversi double ke int bukan widening dan tidak dilakukan otomatis.

3. Mengapa tampilkan(int, String) dan tampilkan(String, int) sah sebagai overloading, sedangkan dua method yang hanya beda tipe kembalian atau nama parameter tidak?

Jawab: Karena overloading ditentukan oleh signature method, yaitu nama method beserta daftar tipe parameternya. `tampilkan(int, String)` dan `tampilkan(String, int)` memiliki urutan tipe parameter berbeda sehingga sah. Tipe kembalian dan nama variabel parameter bukan bagian dari signature, sehingga tidak dapat membedakan dua method.

4. Pada eksperimen ketiga, mengapa kali(5, 2.5) menghasilkan 12.5 dan bukan error?

Jawab: Karena argumen `5` bertipe int dapat dilebarkan (widening) menjadi double, sehingga compiler memilih versi `kali(double, double)` dan menghitung 5.0 * 2.5 = 12.5.

3.3 Percobaan 2 - Pemilihan Overload oleh Compiler (Resolusi)

Output

![alt text](img/percobaan-2.png)

3.4 Pertanyaan Percobaan 2

1. Mengapa tampil(5) memilih tampil(long) dan bukan tampil(Integer), padahal 5 dapat di-boxing? Sebutkan fase yang menentukan.

Jawab: Karena compiler memilih overload melalui fase berurutan: fase 1 (identitas dan widening), fase 2 (boxing/unboxing), fase 3 (varargs). Pada fase 1, `int` dapat di-widening menjadi `long`, sehingga `tampil(long)` sudah cocok dan compiler berhenti sebelum masuk fase boxing ke `Integer`.

2. Jelaskan perpindahan overload pada tiap baris tabel Langkah 3.

Jawab: Saat semua overload aktif, `tampil(5)` memilih `tampil(long)` (widening). Setelah `tampil(long)` dikomentari, pilihan berpindah ke `tampil(Integer)` (boxing). Setelah `tampil(Integer)` juga dikomentari, pilihan berpindah ke `tampil(Object)` (boxing int ke Integer lalu widening ke Object). Setelah `tampil(Object)` dikomentari, tersisa `tampil(int...)` (varargs).

3. Mengapa tampilLong(5) gagal, sedangkan tampil(5) dapat berakhir pada tampil(Object) bila overload lain dikomentari?

Jawab: `tampilLong(5)` gagal karena parameter `Long` tidak dapat dicapai dari `int`: Java tidak mengizinkan widening lalu boxing (int -> long -> Long) dan tidak mengizinkan widening antar wrapper. Sebaliknya `tampil(Object)` dapat dicapai dari `int` karena Java mengizinkan boxing lalu widening (int -> Integer -> Object).

4. Tantangan. Tanpa menjalankan, prediksi output Resolusi.tampil((short) 3) dan Resolusi.tampil('A'), lalu buktikan.

Jawab: `Resolusi.tampil((short) 3)` memilih `tampil(long)` karena short dapat di-widening ke long, sehingga outputnya `tampil(long) : 3`. `Resolusi.tampil('A')` juga memilih `tampil(long)` karena char dapat di-widening ke long, sehingga nilai char 'A' menjadi 65 dan outputnya `tampil(long) : 65`.

3.5 Percobaan 3 - Overloading Konstruktor (Kucing)

Output

![alt text](img/percobaan-3.png)

3.6 Pertanyaan Percobaan 3

1. Mengapa Konstruktor 2 parameter selesai tercetak lebih dulu daripada Konstruktor 1 parameter selesai pada new Kucing("Tom")?

Jawab: Karena konstruktor `Kucing(String nama)` memanggil konstruktor lain terlebih dahulu dengan `this(nama, 1)`. Selama konstruktor 2 parameter dijalankan, ia mencetak pesan selesai lebih dulu, lalu setelah selesai barulah konstruktor 1 parameter melanjutkan dan mencetak pesannya.

2. Apa keuntungan this(nama, 1) dibandingkan menyalin isi konstruktor kedua ke konstruktor pertama?

Jawab: Dengan `this(nama, 1)`, logika inisialisasi hanya ditulis di satu tempat (konstruktor 2 parameter), sehingga tidak ada duplikasi kode dan lebih mudah dipelihara bila aturan inisialisasi berubah.

3. Tambahkan public Kucing() yang memanggil this("Tanpa Nama") dan mencetak Konstruktor 0 parameter selesai. Tuliskan output new Kucing() serta urutan ketiga konstruktor dijalankan.

Jawab: Urutan untuk `new Kucing()` adalah: konstruktor 0 parameter memanggil `this("Tanpa Nama")`, lalu konstruktor 1 parameter memanggil `this(nama, 1)`, lalu konstruktor 2 parameter dijalankan dan mencetak `Konstruktor 2 parameter selesai`, kemudian kembali ke konstruktor 1 parameter dan mencetak `Konstruktor 1 parameter selesai`, terakhir konstruktor 0 parameter mencetak `Konstruktor 0 parameter selesai`, lalu `info()` mencetak `Kucing Tanpa Nama, umur 1 tahun`. (Konstruktor 0 parameter sudah ditambahkan pada file `Kucing.java` di folder `percobaan3`.)

3.7 Percobaan 4 - Dasar Overriding (Ikan dan Piranha)

Output

![alt text](img/percobaan-4.png)

3.8 Pertanyaan Percobaan 4

1. Bandingkan a.swim() dan c.swim(). Apa peran super.swim(), dan apa yang tercetak bila baris itu dihapus?

Jawab: `a.swim()` milik objek Ikan mencetak `ikan bisa berenang`. `c.swim()` milik objek Piranha mencetak `ikan bisa berenang` lalu `Piranha bisa makan daging`. `super.swim()` berperan memanggil method `swim()` versi superclass Ikan terlebih dahulu sebelum Piranha menambahkan perilakunya sendiri. Jika baris `super.swim()` dihapus, `c.swim()` hanya mencetak `Piranha bisa makan daging`.

2. Apa manfaat covariant return pada beranak()? Apakah Piranha anak = a.beranak(); valid? Mengapa?

Jawab: Covariant return mengizinkan method overriding mengembalikan tipe yang lebih spesifik (subclass), sehingga `Piranha.beranak()` mengembalikan `Piranha` dan pemanggil langsung mendapatkan tipe Piranha tanpa casting. Namun `Piranha anak = a.beranak();` tidak valid karena tipe statis variabel `a` adalah Ikan, sehingga `a.beranak()` bertipe kembalian Ikan; perlu cast atau memanggil melalui variabel bertipe Piranha.

3. Untuk tiap baris tabel Langkah 4, sebutkan aturan overriding yang dilanggar.

Jawab: (1) Menghapus `public` pada `swim()` di Piranha melanggar aturan access modifier tidak boleh lebih sempit (`attempting to assign weaker access privileges; was public`). (2) Menambahkan `final` pada `swim()` di Ikan melanggar aturan method final tidak dapat di-override (`overridden method is final`). (3) Mengubah `swim()` menjadi `swim(int jarak)` dengan `@Override` tetap ada melanggar aturan nama dan daftar parameter harus sama persis (`method does not override or implement a method from a supertype`). (4) Menambahkan `throws Exception` pada `swim()` di Piranha melanggar aturan method yang di-override tidak boleh melempar checked exception baru (`overridden method does not throw Exception`).

4. Pada baris ketiga tabel, apa yang terjadi bila @Override dihapus? Apakah swim(int) overriding atau overloading?

Jawab: Jika `@Override` dihapus, kode lolos kompilasi karena `swim(int)` dianggap method baru. `swim(int)` merupakan overloading, bukan overriding, sehingga pemanggilan `c.swim()` tetap menjalankan versi Ikan.

5. Tantangan. Jika swim() di Ikan dibuat private dan Piranha memiliki @Override public void swim(), apa yang terjadi? Mengapa?

Jawab: Kompilasi gagal karena method private tidak diwariskan ke subclass dan tidak dapat di-override, sehingga `@Override` tidak menemukan method supertype yang cocok. Jika `@Override` dihapus, `swim()` di Piranha hanya menjadi method baru dan bukan overriding.

3.9 Percobaan 5 - Overloading dan Overriding Bersama (Karyawan, Staff, Manager)

Output

![alt text](img/percobaan-5.png)

3.10 Pertanyaan Percobaan 5

1. Tunjuk method yang termasuk overloading dan yang termasuk overriding pada ketiga class (sebutkan class dan signature-nya), dan jelaskan pembeda masing-masing.

Jawab: Overloading terjadi pada `Staff.getGaji(int jamLembur, double tarifLembur)` yang namanya sama dengan `Karyawan.getGaji()` tetapi daftar parameternya berbeda. Overriding terjadi pada `Staff.getGaji()` dan `Staff.lihatInfo()` yang meng-override `Karyawan.getGaji()` dan `Karyawan.lihatInfo()`, serta `Manager.getGaji()` dan `Manager.lihatInfo()` yang meng-override method yang sama dari `Karyawan`. Pembeda overloading adalah signature/parameter berbeda; pembeda overriding adalah signature sama persis pada subclass.

2. Mengapa getGaji(int, double) memakai super.getGaji(), sedangkan getGaji() pada Staff memanggil getGaji(jamLembur, tarifLembur)? Apa yang terjadi bila isi getGaji(int, double) diganti return getGaji() + jamLembur * tarifLembur;?

Jawab: `getGaji(int, double)` memakai `super.getGaji()` untuk mengambil gaji pokok versi Karyawan; jika memanggil `getGaji()` akan terjadi rekursi karena `getGaji()` pada Staff memanggil `getGaji(jamLembur, tarifLembur)`. Sebaliknya `getGaji()` pada Staff memanggil overload `getGaji(jamLembur, tarifLembur)` untuk menghitung gaji pokok ditambah uang lembur. Jika isi `getGaji(int, double)` diganti menjadi `return getGaji(jamLembur, tarifLembur) ...` atau `return getGaji() + jamLembur * tarifLembur;`, akan terjadi pemanggilan rekursif tanpa henti yang berakhir dengan `StackOverflowError`.

3. Apa akibatnya pada gaji Staff bila getGaji() di Staff ditulis return jamLembur * tarifLembur;? Apakah gaji Manager ikut berubah?

Jawab: Jika `Staff.getGaji()` hanya mengembalikan `jamLembur * tarifLembur`, gaji Staff kehilangan gaji pokok (Usman menjadi 100000 dan Anugrah menjadi 550000). Gaji Manager tidak ikut berubah karena `Manager.getGaji()` memanggil `super.getGaji()` milik Karyawan (gaji pokok), bukan milik Staff, sehingga Tedjo tetap 10000000.

4. Apa hubungan Manager dengan Staff (is-a atau has-a)? Tunjuk atributnya dan bandingkan dengan hubungan Manager dengan Karyawan.

Jawab: Hubungan Manager dengan Staff adalah has-a (aggregation), ditunjukkan oleh atribut `private Staff[] bawahan;` yang menyimpan kumpulan objek Staff. Sedangkan hubungan Manager dengan Karyawan adalah is-a (inheritance), karena `Manager extends Karyawan`.

4. Kesimpulan

Pada Jobsheet 7 dipelajari perbedaan overloading dan overriding. Overloading adalah beberapa method dengan nama sama tetapi signature parameter berbeda, dan pemilihannya dilakukan compiler saat kompilasi melalui fase widening, boxing, lalu varargs. Overriding adalah penulisan ulang method superclass oleh subclass dengan signature yang sama, diverifikasi dengan `@Override` dan dapat memanggil versi superclass menggunakan `super.method()`.

5. Tugas Praktikum

5.1 Tugas 1 - Overloading pada class Segitiga

Program `Segitiga` memiliki overload `sisaSudut(int)` dan `sisaSudut(int, int)` serta `keliling(int, int, int)` dan `keliling(int, int)`. Validasi melempar `IllegalArgumentException` jika sudut tidak valid, dan `keliling(sisiA, sisiB)` menghitung sisi miring dengan `Math.sqrt`.

Output

![alt text](img/tugasPraktikum-1.png)

Pertanyaan analisis:

a. keliling(3, 4, 5) dan keliling(3, 4) bertipe kembalian berbeda. Apakah itu yang membuatnya sah sebagai overloading? Apa pembeda sebenarnya?

Jawab: Bukan tipe kembalian yang membuatnya sah, melainkan daftar parameternya berbeda: `keliling(int, int, int)` memiliki tiga parameter, sedangkan `keliling(int, int)` memiliki dua parameter. Tipe kembalian boleh berbeda tetapi bukan pembeda overloading.

b. Apa yang terjadi bila t.keliling(3, 4.0) dipanggil? Tuliskan pesan error dan alasannya.

Jawab: Kompilasi gagal dengan pesan `no suitable method found for keliling(int,double)` (karena tidak ada overload yang cocok). Argumen `4.0` bertipe double dan tidak dapat dikonversi otomatis (narrowing) ke int, sehingga tidak ada method `keliling(int, int)` yang cocok.

5.2 Tugas 2 - Overriding pada Manusia, Dosen, dan Mahasiswa

Program `Manusia` memiliki method `bernafas()` dan `makan()`, sedangkan `Dosen` dan `Mahasiswa` mewarisi Manusia. `Dosen.makan()` memanggil `super.makan()` lalu mencetak makan di kantin fakultas; `Mahasiswa.makan()` tidak memanggil `super.makan()` dan mencetak makan di kantin kampus.

Output

![alt text](img/tugasPraktikum-2.png)

Pertanyaan analisis:

a. Mengapa bernafas() pada objek Mahasiswa mencetak teks milik Manusia, sedangkan makan() tidak?

Jawab: Karena `bernafas()` tidak di-override oleh Mahasiswa sehingga method warisan Manusia yang dijalankan. Sedangkan `makan()` di-override oleh Mahasiswa dengan perilakunya sendiri, sehingga yang dijalankan adalah versi Mahasiswa.

b. Bandingkan hasil makan() pada Dosen dan Mahasiswa, lalu jelaskan peran super.makan().

Jawab: Pada Dosen, `makan()` mencetak `Manusia makan nasi` lalu `Dosen makan di kantin fakultas` karena memanggil `super.makan()`. Pada Mahasiswa, `makan()` hanya mencetak `Mahasiswa makan di kantin kampus` karena tidak memanggil `super.makan()`. Peran `super.makan()` adalah menjalankan versi method superclass terlebih dahulu sebelum menambahkan perilaku subclass.

5.3 Tugas 3 - Jawaban Singkat

1. Tabel perbandingan overloading dan overriding:

| Aspek | Overloading | Overriding |
| --- | --- | --- |
| Lokasi terjadi | Dalam satu class, atau antara superclass dan subclass (method tambahan dengan nama sama) | Pada subclass terhadap method warisan superclass |
| Signature (parameter) | Harus berbeda (jumlah, tipe, atau urutan parameter) | Harus sama persis dengan method yang di-override |
| Tipe kembalian | Bebas, boleh berbeda selama parameter berbeda | Harus sama atau covariant (subclass dari tipe kembalian superclass) |
| Access modifier | Bebas | Tidak boleh lebih sempit dari method yang di-override |
| Peran @Override | Tidak wajib, karena tidak meng-override method | Direkomendasikan untuk memeriksa saat kompilasi bahwa method benar-benar meng-override |

2. Kapan memilih overloading dan kapan overriding? Beri satu contoh masing-masing dari jobsheet ini.

Jawab: Overloading dipilih ketika dibutuhkan beberapa variasi method dengan fungsi mirip tetapi parameter berbeda, contohnya `kali(int,int)` dan `kali(int,int,int)` pada class `Perkalian`. Overriding dipilih ketika subclass ingin memberikan perilaku spesifik untuk method yang sudah ada di superclass, contohnya `Piranha.swim()` yang meng-override `Ikan.swim()` dan memanggil `super.swim()`.

3. Jelaskan mengapa method static, private, dan final tidak dapat di-override.

Jawab: Method static tidak di-override melainkan disembunyikan (method hiding) karena dipilih berdasarkan tipe referensi, bukan objek. Method private tidak diwariskan ke subclass sehingga tidak dapat di-override. Method final sudah dikunci implementasinya sehingga subclass tidak boleh menulis ulang method tersebut.

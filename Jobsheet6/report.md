Laporan Praktikum Pemrograman Berbasis Objek

Jobsheet 6 - Inheritance (Pewarisan)

Identitas Mahasiswa

Nama : Syahrur Ramadhan

NIM : 254107020008

Kelas : TI-2G

Repository : https://github.com/syahrur2602/PRAKPBO_2G_26/tree/main/Jobsheet6

3. Percobaan

3.1 Percobaan 1 - Single Inheritance dengan extends (ClassA dan ClassB)

Output

![alt text](img/percobaan-1.png)

3.2 Pertanyaan Percobaan 1

1. Mengapa kompilasi pada Langkah 5 gagal? Tuliskan pesan error pertama beserta file dan baris tempat error muncul.

Jawab: Kompilasi gagal karena ClassB belum diturunkan dari ClassA, sehingga atribut `x` dan `y` tidak dikenali pada objek/class ClassB. Pesan error yang muncul adalah `cannot find symbol` untuk variable `x` (dan `y`) pada ClassB.java method `getJumlah()` serta pada MainPercobaan1 saat mengakses `hitung.x` dan `hitung.y`.

2. Baris kode mana yang diubah pada Langkah 6, dan apa artinya? Sebutkan class yang berperan sebagai superclass dan subclass.

Jawab: Baris deklarasi class diubah dari `public class ClassB` menjadi `public class ClassB extends ClassA`. Artinya ClassB mewarisi atribut dan method dari ClassA. ClassA berperan sebagai superclass, sedangkan ClassB sebagai subclass.

3. Setelah diperbaiki, sebutkan atribut dan method yang dapat dipakai oleh objek hitung. Kelompokkan mana yang dideklarasikan di ClassA dan mana yang dideklarasikan di ClassB.

Jawab: Yang dideklarasikan di ClassA: atribut `x`, `y`, dan method `getNilai()`. Yang dideklarasikan di ClassB: atribut `z`, method `getNilaiZ()`, dan `getJumlah()`. Objek `hitung` bertipe ClassB dapat memakai semuanya.

4. Pada MainPercobaan1, hitung.x = 20 ditulis pada objek ClassB, padahal atribut x tidak dideklarasikan di ClassB. Mengapa hal ini diperbolehkan?

Jawab: Diperbolehkan karena ClassB adalah subclass dari ClassA, sehingga mewarisi atribut `x` yang bersifat public. Atribut tersebut tetap milik objek ClassB sebagai bagian dari warisan ClassA.

5. Atribut x dan y pada ClassA dibuat public, sehingga dapat diubah langsung dari MainPercobaan1. Apa risiko dari desain seperti ini?

Jawab: Risikonya atribut dapat diubah langsung dari luar tanpa validasi atau kontrol, sehingga enkapsulasi rusak dan data objek bisa menjadi tidak valid. Karena itu pada Percobaan 2 atribut dibuat private dan diakses lewat setter/getter.

6. Coba tambahkan class ClassD lalu ubah deklarasi menjadi public class ClassB extends ClassA, ClassD. Apa yang terjadi? Apa yang dapat Anda simpulkan tentang jumlah superclass langsung pada Java?

Jawab: Kompilasi gagal karena Java tidak mengizinkan pewarisan dari lebih dari satu class langsung (sintaks `extends ClassA, ClassD` tidak valid). Kesimpulannya Java hanya mendukung single inheritance, yaitu satu class hanya boleh memiliki satu superclass langsung.

3.3 Percobaan 2 - Hak Akses pada Pewarisan (private dan protected)

Output

![alt text](img/percobaan-2.png)

3.4 Pertanyaan Percobaan 2

1. Di file dan baris mana error pada Langkah 5 muncul, dan apa pesannya? Mengapa error tidak muncul di MainPercobaan2?

Jawab: Error muncul di ClassB.java pada method `getJumlah()` (baris yang memakai `x + y + z`) dengan pesan `x has private access in ClassA` dan `y has private access in ClassA`. Error tidak muncul di MainPercobaan2 karena class tersebut hanya memanggil method public `setX()`, `setY()`, `setZ()`, `getNilai()`, `getNilaiZ()`, dan `getJumlah()`.

2. Jelaskan penyebab error tersebut dengan merujuk pada tabel kontrol pengaksesan (Langkah 1).

Jawab: Atribut `x` dan `y` memiliki modifier private, yang menurut tabel kontrol pengaksesan hanya dapat diakses dari class yang sama, yaitu ClassA. ClassB sebagai subclass di package yang sama tetap tidak boleh mengakses atribut private milik superclass secara langsung.

3. Pada kode awal, MainPercobaan2 memanggil hitung.setX(20) dan tidak error, padahal x bersifat private. Mengapa pemanggilan ini diperbolehkan, dan di mana nilai x tersimpan?

Jawab: Karena `setX()` adalah method public milik ClassA. Pemanggilan method public dari luar diperbolehkan; di dalam method `setX()` itulah nilai `x` (atribut private) diubah pada objek `hitung` di dalam ClassA.

4. Bandingkan Perbaikan A (protected) dan Perbaikan B (private + getter) dari sisi encapsulation. Mana yang Anda pilih untuk program sungguhan? Jelaskan alasannya.

Jawab: Perbaikan A membuat atribut protected sehingga dapat diakses langsung oleh subclass (dan class lain dalam package yang sama), sehingga enkapsulasinya lebih longgar. Perbaikan B mempertahankan private dan menyediakan getter, sehingga enkapsulasi lebih terjaga dan perubahan nilai tetap terkontrol. Untuk program sungguhan saya memilih Perbaikan B karena data tetap tersembunyi dan akses hanya lewat method resmi.

5. Andaikan ClassA dan ClassB berada di package yang berbeda. Berdasarkan tabel, apakah ClassB tetap dapat mengakses atribut protected milik ClassA? Bagaimana jika atributnya default (tanpa modifier)?

Jawab: Jika berbeda package, ClassB tetap dapat mengakses atribut protected milik ClassA karena subclass dapat mengakses member protected dari superclass. Jika atributnya default (tanpa modifier), ClassB di package berbeda tidak dapat mengaksesnya karena akses default hanya berlaku dalam package yang sama.

3.5 Percobaan 3 - Kata Kunci this dan super (Bangun dan Tabung)

Output

![alt text](img/percobaan-3.png)

3.6 Pertanyaan Percobaan 3

1. Jelaskan fungsi super pada super.phi = phi; dan super.r = r; di method setSuperPhi() dan setSuperR() milik Tabung.

Jawab: `super` merujuk pada anggota milik superclass Bangun, sehingga `super.phi = phi;` dan `super.r = r;` mengisi atribut `phi` dan `r` milik Bangun yang diwarisi oleh Tabung, bukan atribut milik Tabung sendiri.

2. Jelaskan fungsi super dan this pada ekspresi super.phi * super.r * super.r * this.t di method volume().

Jawab: `super.phi` dan `super.r` mengambil nilai atribut phi dan r milik Bangun (superclass), sedangkan `this.t` mengambil nilai atribut t milik objek Tabung sendiri.

3. Mengapa Tabung tidak mendeklarasikan atribut phi dan r, tetapi tetap dapat mengaksesnya? Apa yang terjadi bila pada Bangun keduanya diubah menjadi private?

Jawab: Karena Tabung adalah subclass dari Bangun, sehingga mewarisi atribut `phi` dan `r` yang bersifat protected. Jika di Bangun keduanya diubah menjadi private, Tabung tidak dapat mengaksesnya secara langsung dan kompilasi akan gagal dengan pesan `phi has private access in Bangun`; Tabung harus memakai getter/setter yang disediakan Bangun.

4. Pada Eksperimen 1, apakah output berubah ketika super.phi diganti this.phi? Jelaskan mengapa.

Jawab: Output tidak berubah, tetap `Volume Tabung adalah: 942.0`. Karena Tabung tidak memiliki atribut `phi` sendiri, sehingga `this.phi` tetap merujuk pada atribut `phi` warisan dari Bangun.

5. Pada Eksperimen 2, mengapa r, this.r, dan super.r menghasilkan nilai yang berbeda? Pada kondisi apa awalan super. menjadi wajib dipakai?

Jawab: Ketika Tabung memiliki atribut sendiri bernama `r` (misalnya `protected int r = 5;`), `r` dan `this.r` merujuk pada atribut milik Tabung (nilai 5), sedangkan `super.r` merujuk pada atribut milik Bangun (nilai 10). Perbedaan ini disebut shadowing. Awalan `super.` wajib dipakai ketika subclass mendeklarasikan atribut dengan nama yang sama dengan superclass dan kita ingin mengakses atribut superclass. (Pada kode di folder ini atribut `r` pada Tabung belum ditambahkan, sehingga `r`, `this.r`, dan `super.r` masih menunjukkan nilai yang sama, yaitu 10.)

3.7 Percobaan 4 - Konstruktor dan Multilevel Inheritance (ClassA, ClassB, ClassC)

Output

![alt text](img/percobaan-4.png)

3.8 Pertanyaan Percobaan 4

1. Sebutkan class yang berperan sebagai superclass dan subclass pada percobaan ini beserta alasannya. Mengapa ClassB disebut berperan ganda?

Jawab: ClassA adalah superclass dari ClassB karena `ClassB extends ClassA`. ClassB adalah superclass dari ClassC karena `ClassC extends ClassB`, sekaligus subclass dari ClassA. ClassB disebut berperan ganda karena menjadi subclass bagi ClassA dan menjadi superclass bagi ClassC.

2. Program hanya membuat satu objek (new ClassC()), tetapi tiga baris tercetak. Jelaskan mengapa konstruktor ClassA dan ClassB ikut dijalankan.

Jawab: Karena saat objek ClassC dibuat, konstruktor ClassC otomatis memanggil konstruktor superclass-nya (ClassB), dan konstruktor ClassB memanggil konstruktor ClassA. Jadi efeknya konstruktor ClassA dijalankan lebih dulu, lalu ClassB, lalu ClassC.

3. Pada Modifikasi 1, mengapa output tidak berbeda dari sebelumnya meskipun super(); ditambahkan secara eksplisit?

Jawab: Karena compiler sebenarnya sudah menyisipkan pemanggilan `super()` secara otomatis di baris pertama konstruktor subclass bila tidak ditulis. Jadi menuliskan `super();` secara eksplisit menghasilkan urutan eksekusi yang sama.

4. Pada Modifikasi 2 terjadi error. Aturan apa yang dilanggar, dan mengapa Java menetapkan aturan tersebut?

Jawab: Error yang muncul adalah `call to super must be first statement in constructor` pada ClassC.java. Aturan yang dilanggar adalah pemanggilan `super()` wajib menjadi pernyataan pertama di dalam konstruktor subclass. Java menetapkan itu agar bagian superclass sudah terinisialisasi sebelum subclass melakukan inisialisasi atau memakai anggota warisan.

5. Tuliskan urutan proses (bernomor) yang terjadi ketika new ClassC() dieksekusi, dimulai dari pemanggilan konstruktor ClassC hingga seluruh output tercetak.

Jawab:
1. `new ClassC()` memanggil konstruktor ClassC.
2. Konstruktor ClassC memanggil `super()` ke konstruktor ClassB.
3. Konstruktor ClassB memanggil `super()` ke konstruktor ClassA.
4. Konstruktor ClassA dijalankan dan mencetak `konstruktor A dijalankan`.
5. Kembali ke konstruktor ClassB, mencetak `konstruktor B dijalankan`.
6. Kembali ke konstruktor ClassC, mencetak `konstruktor C dijalankan`.

3.9 Percobaan 5 - Konstruktor Berparameter dan Overriding (Komputer, Desktop, Laptop)

Output

![alt text](img/percobaan-5.png)

3.10 Pertanyaan Percobaan 5

1. Jelaskan fungsi super(merk, memory, cpu) pada konstruktor Desktop. Atribut apa saja yang diisi oleh baris tersebut, dan atribut apa yang diisi oleh baris berikutnya?

Jawab: `super(merk, memory, cpu)` memanggil konstruktor superclass Komputer untuk mengisi atribut warisan `merk`, `kapasitasMemory`, dan `kecepatanCPU`. Baris berikutnya, `this.printer = printer;`, mengisi atribut `printer` yang merupakan atribut tambahan milik Desktop.

2. Pada Eksperimen 1, mengapa error muncul di sini, padahal pada Percobaan 4 super() juga tidak ditulis tetapi program tetap berjalan?

Jawab: Karena class Komputer hanya memiliki konstruktor berparameter `Komputer(String, int, int)` dan tidak punya konstruktor default. Tanpa `super(merk, memory, cpu)`, compiler menyisipkan `super()` tanpa argumen yang tidak cocok dengan konstruktor Komputer, sehingga muncul error `constructor Komputer in class Komputer cannot be applied to given types`. Pada Percobaan 4, ClassA memiliki konstruktor default sehingga `super()` otomatis cocok.

3. Method showInfo() ditulis di Komputer sekaligus di Desktop. Apa istilah untuk kondisi ini? Apa yang tercetak bila baris super.showInfo(); pada Desktop dihapus?

Jawab: Kondisi ini disebut overriding. Jika baris `super.showInfo();` dihapus, yang tercetak hanyalah baris `Printer : Canon`; informasi merk, kapasitas memory, dan kecepatan CPU dari Komputer tidak ikut tercetak karena method versi superclass tidak dipanggil.

4. Pada Eksperimen 2, jelaskan perbedaan hasil kompilasi dengan dan tanpa @Override. Apa manfaat menuliskan @Override?

Jawab: Dengan `@Override`, nama method yang salah ketik (`showinfo()`) ditolak compiler dengan pesan `method does not override or implement a method from a supertype`. Tanpa `@Override`, kompilasi lolos karena `showinfo()` dianggap method baru (bukan override), sehingga `showInfo()` milik Komputer yang dipanggil dan baris Printer tidak tercetak. Manfaat `@Override` adalah memeriksa saat kompilasi bahwa method benar-benar menimpa method superclass, sehingga salah ketik cepat terdeteksi.

5. Tantangan. Buat class Workstation sebagai turunan Desktop dengan atribut gpu (String). Class ini harus menimpa showInfo() sehingga menampilkan seluruh informasi Desktop ditambah baris GPU. Ketika new Workstation(...) dibuat, konstruktor class apa saja yang terpanggil, dan dalam urutan apa?

Jawab: Class Workstation dibuat `extends Desktop`, konstruktornya memanggil `super(merk, memory, cpu, printer)` lalu mengisi `gpu`. Method `showInfo()` di-override dengan memanggil `super.showInfo()` lalu mencetak baris GPU. Ketika `new Workstation(...)` dibuat, urutan konstruktor yang terpanggil adalah Komputer, lalu Desktop, lalu Workstation.

4. Kesimpulan

Pada Jobsheet 6 dipelajari konsep inheritance, yaitu pewarisan antara superclass dan subclass dengan kata kunci `extends`. Subclass mewarisi atribut dan method superclass kecuali member private dan konstruktor. Hak akses private, protected, dan public memengaruhi akses anggota dari subclass; kata kunci `this` dan `super` membedakan anggota milik class sendiri dan superclass; serta overriding memungkinkan subclass menulis ulang perilaku method superclass dengan bantuan `@Override` dan `super.method()`.

5. Tugas Praktikum

5.1 Tugas 1 - Pegawai, Dosen, dan DaftarGaji

Program menggunakan inheritance `Dosen extends Pegawai` dan agregasi `DaftarGaji` yang menyimpan array `Pegawai[]`. `Dosen` meng-override `getGaji()` dengan memanggil `super.getGaji()` ditambah `jumlahSKS * TARIF_SKS`, sehingga Budi (Pegawai) bergaji 1500000 dan Siti (Dosen, 12 SKS) bergaji 2700000.

Output

![alt text](img/tugasPraktikum-1.png)

Pertanyaan analisis:

a. Array Pegawai[] dapat menampung objek Dosen. Mengapa hal itu diperbolehkan?

Jawab: Karena Dosen adalah subclass dari Pegawai (hubungan is-a), sehingga objek Dosen adalah bentuk dari Pegawai dan boleh disimpan dalam array bertipe Pegawai (upcasting/polimorfisme).

b. Ketika printSemuaGaji() memanggil getGaji() pada objek Dosen, versi method milik class mana yang dijalankan?

Jawab: Versi method `getGaji()` milik class Dosen yang dijalankan, karena objek tersebut bertipe Dosen dan Dosen meng-override method `getGaji()` milik Pegawai.

5.2 Tugas 2 - Televisi dan TelevisiModern

Program menggunakan inheritance `TelevisiModern extends Televisi`. Konstruktor TelevisiModern memanggil `super(merk, jumlahChannel)`, `channelAktif` bersifat private dan hanya dapat dibaca lewat `getChannelAktif()`, serta `mainkanDVD()` menampilkan judul DVD atau "kosong" jika belum ada DVD.

Output

![alt text](img/tugasPraktikum-2.png)

Uji tambahan: `pindahChannel(150)` ketika jumlah channel 100 tidak mengubah channel aktif karena validasi `channel >= 1 && channel <= jumlahChannel` bernilai false, sehingga channel tetap 20. `channelAktif` tidak dapat diubah langsung dari MainTugas2 karena bersifat private, sehingga harus melalui method `pindahChannel()` dan dibaca lewat `getChannelAktif()`.

5.3 Tugas 4 - Jawaban Singkat

1. Perbedaan hubungan is-a (inheritance) dan has-a (aggregation/composition):

Jawab: Hubungan is-a berarti suatu class adalah spesialisasi dari class lain, contohnya `Dosen extends Pegawai` (Dosen adalah Pegawai). Hubungan has-a berarti suatu class memiliki objek class lain sebagai bagian/atribut, contohnya `DaftarGaji` memiliki `Pegawai[]` (agregasi) dan `Manager` memiliki `Staff[] bawahan`.

2. Ringkasan aturan pewarisan untuk member private, member protected, dan konstruktor:

Jawab: Member private tidak diwariskan secara akses langsung, sehingga subclass harus memakai getter/setter. Member protected dapat diwarisi dan diakses langsung oleh subclass, tetapi tetap tidak diakses bebas oleh class di luar package yang bukan subclass. Konstruktor tidak diwariskan, tetapi konstruktor superclass selalu dijalankan lebih dulu; subclass wajib memanggilnya dengan `super(...)` bila superclass tidak punya konstruktor default.

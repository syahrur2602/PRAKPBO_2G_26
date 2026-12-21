Laporan Praktikum Pemrograman Berbasis Objek

Jobsheet 4 - Relasi Kelas (Aggregation, Composition, dan Dependency)

Identitas Mahasiswa

Nama : Syahrur Ramadhan

NIM : 254107020008

Kelas : TI-2G

Repository : https://github.com/syahrur2602/PRAKPBO_2G_26/tree/main/Jobsheet4

3. Percobaan

3.1 Percobaan 1 - Aggregation Satu-ke-Satu (Laptop dan Processor)

Output

![alt text](img/percobaan-1.png)

3.2 Pertanyaan Percobaan 1

1. Di dalam class Processor dan class Laptop, terdapat method setter dan getter untuk masing-masing atributnya. Apakah gunanya method setter dan getter tersebut?

Jawab: Setter digunakan untuk mengisi atau mengubah nilai atribut yang bersifat private, sedangkan getter digunakan untuk membaca nilai atribut tersebut dari luar class tanpa mengakses atributnya secara langsung. Pada Laptop, setProc()/getProc() juga dipakai untuk memasang dan mengambil referensi objek Processor.

2. Di dalam class Processor dan class Laptop, masing-masing terdapat konstruktor default dan konstruktor berparameter. Bagaimanakah beda penggunaan dari kedua jenis konstruktor tersebut?

Jawab: Konstruktor default dipakai untuk membuat objek terlebih dahulu, lalu atributnya diisi melalui setter. Konstruktor berparameter dipakai saat objek dibuat langsung dengan nilai awal yang sudah ditentukan pada argumen.

3. Perhatikan class Laptop, di antara 2 atribut yang dimiliki (merk dan proc), atribut manakah yang bertipe object? Baris kode manakah yang menunjukkan bahwa class Laptop memiliki relasi dengan class Processor?

Jawab: Atribut yang bertipe objek adalah `proc` (bertipe Processor). Baris `private Processor proc;` serta parameter `Processor proc` pada konstruktor Laptop menunjukkan relasi has-a antara Laptop dan Processor.

4. Perhatikan pada class Laptop, apakah guna dari sintaks proc.info()?

Jawab: `proc.info()` digunakan untuk mendelegasikan pencetakan informasi Processor kepada objek Processor yang dimiliki Laptop, sehingga Laptop tidak perlu mencetak detail Processor sendiri.

5. Pada Langkah 8, objek p dibuat lebih dulu baru diberikan ke constructor Laptop. Pada Langkah 10, objek Processor dibuat langsung di dalam argumen constructor Laptop (tanpa variabel p). Apakah keduanya menghasilkan output yang berbeda? Mengapa?

Jawab: Output keduanya sama, karena sama-sama membuat objek Processor dengan merk "Intel i5" dan cache 3 lalu memberikannya ke Laptop. Perbedaannya hanya cara penulisan; yang menentukan jenis relasi adalah class mana yang memanggil `new Processor(...)`, bukan apakah objek disimpan di variabel atau ditulis langsung di argumen.

6. Secara kode, apakah relasi Laptop-Processor pada percobaan ini termasuk Aggregation atau Composition? Tunjukkan baris kode yang menjadi bukti jawabanmu.

Jawab: Termasuk Aggregation. Buktinya objek Processor dibuat di luar class Laptop, yaitu di MainPercobaan1 (`Processor p1 = new Processor();` dan `new Laptop("Thinkpad", new Processor("Intel i5", 3));`), lalu objeknya di-inject ke Laptop melalui `setProc(p1)` atau konstruktor. Laptop hanya menerima referensi, bukan membuat Processor sendiri.

7. Andaikan constructor Laptop diubah sehingga Processor dibuat sendiri di dalam Laptop, bukan diterima sebagai parameter, apakah relasi Laptop-Processor pada versi ini masih Aggregation? Jelaskan alasannya.

Jawab: Tidak lagi Aggregation, melainkan Composition. Karena Laptop sendiri yang memanggil `new Processor("Generic", 1)` di dalam konstruktornya, sehingga objek Processor dibuat dan dimiliki sepenuhnya oleh Laptop dan tidak dapat di-inject dari luar.

3.3 Percobaan 2 - Aggregation dengan Relasi Ganda (Rental Mobil)

Output

![alt text](img/percobaan-2.png)

3.4 Pertanyaan Percobaan 2

1. Perhatikan class Pelanggan. Pada baris program manakah yang menunjukkan bahwa class Pelanggan memiliki relasi dengan class Mobil dan class Sopir?

Jawab: Pada atribut `private Mobil mobil;` dan `private Sopir sopir;`, serta method `setMobil(Mobil mobil)`, `getMobil()`, `setSopir(Sopir sopir)`, dan `getSopir()`.

2. Perhatikan method hitungBiayaSopir pada class Sopir, serta method hitungBiayaMobil pada class Mobil. Mengapa method tersebut harus memiliki argument hari, padahal hari sendiri adalah atribut milik Pelanggan, bukan milik Mobil atau Sopir?

Jawab: Karena Mobil dan Sopir menghitung biaya berdasarkan jumlah hari yang dipakai untuk menyewa, sedangkan jumlah hari tersebut disimpan di Pelanggan. Oleh karena itu Pelanggan mengirimkan nilai `hari` sebagai argumen ke method milik Mobil dan Sopir.

3. Perhatikan kode dari class Pelanggan. Untuk apakah perintah mobil.hitungBiayaMobil(hari) dan sopir.hitungBiayaSopir(hari)?

Jawab: Untuk meminta objek Mobil dan Sopir menghitung biaya masing-masing selama `hari` hari, kemudian hasil keduanya dijumlahkan untuk mendapatkan biaya total.

4. Perhatikan class MainPercobaan2. Untuk apakah sintaks p.setMobil(m) dan p.setSopir(s)?

Jawab: Untuk memasukkan referensi objek Mobil `m` dan objek Sopir `s` ke dalam objek Pelanggan `p` sebagai bagian yang dimiliki/di-aggregate oleh Pelanggan.

5. Untuk apakah proses p.hitungBiayaTotal()?

Jawab: Untuk menghitung total biaya sewa mobil ditambah biaya sopir selama jumlah hari yang ditentukan, yaitu `mobil.hitungBiayaMobil(hari) + sopir.hitungBiayaSopir(hari)`.

6. Pada Langkah 7, p.getMobil().getMerk() memanggil dua method sekaligus secara berantai. Jelaskan urutan eksekusinya: objek apa yang dikembalikan p.getMobil(), dan objek apa yang kemudian dipanggil .getMerk()-nya?

Jawab: Pertama `p.getMobil()` mengembalikan objek Mobil yang tersimpan di atribut `mobil` pada objek Pelanggan. Setelah itu method `getMerk()` dipanggil pada objek Mobil tersebut, sehingga menghasilkan string "Avanza".

7. Andaikan p.setMobil(m) tidak pernah dipanggil lalu p.hitungBiayaTotal() dijalankan, error apa yang akan muncul? Jelaskan mengapa error itu terjadi, dikaitkan dengan konsep referensi objek yang sudah kita pelajari sebelumnya.

Jawab: Akan muncul `NullPointerException`. Karena `p.setMobil(m)` tidak dipanggil, attribut `mobil` pada objek Pelanggan masih bernilai `null` (tidak menunjuk objek Mobil mana pun), sehingga pemanggilan `mobil.hitungBiayaMobil(hari)` dilakukan pada referensi yang null.

3.5 Percobaan 3 - Aggregation dengan Dua Role ke Kelas yang Sama (Kereta Api)

Output

![alt text](img/percobaan-3.png)

3.6 Pertanyaan Percobaan 3

1. Di dalam method info() pada class KeretaApi, baris this.masinis.info() dan this.asisten.info() digunakan untuk apa?

Jawab: Untuk meminta objek Pegawai masinis dan asisten mencetak informasi dirinya (NIP dan nama), lalu hasilnya digabungkan ke dalam teks info KeretaApi.

2. Apa hasil output dari MainPertanyaan sebelum diperbaiki (Langkah 8)? Mengapa hal tersebut dapat terjadi?

Jawab: Program error dengan `NullPointerException` pada baris `this.asisten.info()` di class KeretaApi, sehingga output tidak selesai dicetak. Hal itu terjadi karena KeretaApi dibuat dengan konstruktor 3 parameter yang tidak mengisi atribut `asisten`, sehingga `asisten` masih null.

3. Kaitkan dengan materi referensi objek: apa isi variabel asisten di dalam objek KeretaApi yang dibuat lewat constructor 3-parameter, sebelum guard clause ditambahkan?

Jawab: Isi variabel referensi `asisten` adalah `null`, karena tidak ada objek Pegawai yang diberikan ke atribut tersebut.

4. Setelah guard clause ditambahkan (Langkah 9), apakah objek masinis juga perlu dicek dengan cara yang sama? Perhatikan kedua constructor KeretaApi, apakah mungkin masinis bernilai null? Jelaskan.

Jawab: Tidak perlu dicek dengan cara yang sama, karena pada kedua konstruktor KeretaApi, `masinis` selalu diterima sebagai parameter dan langsung diisi. Konstruktor tidak menyediakan jalan bagi masinis untuk tidak diisi (kecuali pemanggil sengaja mengirim null), sedangkan asisten memang boleh kosong pada konstruktor 3 parameter.

5. Kelas Pegawai dipakai lewat dua atribut berbeda (masinis dan asisten) pada KeretaApi. Apakah ini membuat KeretaApi punya dua objek Pegawai yang berbeda, atau satu objek Pegawai yang dipakai dua kali? Jelaskan berdasarkan kode pada Langkah 6.

Jawab: Punya dua objek Pegawai yang berbeda. Pada Langkah 6 dibuat dua objek terpisah, yaitu `masinis = new Pegawai("1234", "Spongebob Squarepants")` dan `asisten = new Pegawai("4567", "Patrick Star")`, lalu masing-masing referensinya dimasukkan ke atribut `masinis` dan `asisten`.

3.7 Percobaan 4 - Array of Object dan Multiplicity (Gerbong, Kursi, dan Penumpang)

Output

![alt text](img/percobaan-4.png)

3.8 Pertanyaan Percobaan 4

1. Pada main program dalam class MainPercobaan4, berapakah jumlah kursi dalam Gerbong A?

Jawab: Ada 10 kursi, karena Gerbong dibuat dengan `new Gerbong("A", 10)` sehingga array Kursi berukuran 10.

2. Perhatikan potongan kode if (this.penumpang != null) { ... } pada method info() dalam class Kursi. Apa maksud kode tersebut?

Jawab: Kode tersebut adalah guard clause untuk mengecek apakah kursi sudah memiliki penumpang. Jika `penumpang` masih null (kursi kosong), informasi penumpang tidak dicetak sehingga tidak terjadi NullPointerException.

3. Mengapa pada method setPenumpang() dalam class Gerbong, nilai nomor dikurangi dengan angka 1?

Jawab: Karena nomor kursi dimulai dari 1 (1 sampai 10), sedangkan indeks array di Java dimulai dari 0. Jadi `nomor - 1` dipakai untuk mengubah nomor kursi menjadi indeks array yang tepat.

4. Instansiasi objek baru budi dengan tipe Penumpang, kemudian masukkan objek baru tersebut pada gerbong dengan gerbong.setPenumpang(budi, 1), menimpa Mr. Krab yang sudah duduk di sana. Apakah yang terjadi? Apakah Java memberi peringatan/error?

Jawab: Pada program awal, objek Budi akan menimpa referensi Mr. Krab di kursi nomor 1 tanpa error atau peringatan dari Java; kursi 1 sekarang berisi Budi. Pada program yang sudah dimodifikasi di folder ini, method `setPenumpang()` mengecek terlebih dahulu apakah kursi sudah terisi, sehingga perubahan ditolak dan program hanya menampilkan pesan peringatan bahwa kursi sudah diisi penumpang lain.

5. Modifikasi program sehingga tidak diperkenankan menduduki kursi yang sudah ada penumpang lain (tambahkan pengecekan pada Gerbong.setPenumpang() sebelum baris arrayKursi[nomor - 1].setPenumpang(...) dijalankan).

Jawab: Pada `Gerbong.setPenumpang()` ditambahkan pengecekan `if (this.arrayKursi[nomor - 1].getPenumpang() != null)`, lalu program menampilkan pesan peringatan dan tidak memanggil `setPenumpang()` pada kursi tersebut. Jika kursi masih kosong, penumpang baru diisikan. Modifikasi ini sudah diterapkan pada file `Gerbong.java` di folder `percobaan4`.

6. Bandingkan tiga bentuk relasi has-a yang sudah kita praktikkan: Laptop-Processor (Percobaan 1, 1-1), KeretaApi-Pegawai (Percobaan 3, dua relasi 1-1 bernama), dan Gerbong-Kursi (Percobaan 4, 1..*). Untuk kasus seperti apa kita akan memilih array, dan untuk kasus seperti apa kita akan memilih atribut bernama satu-satu?

Jawab: Array dipilih jika jumlah objek part banyak dan bisa berubah atau tidak punya nama/peran khusus satu per satu, seperti banyak kursi dalam satu gerbong. Atribut bernama satu-satu dipilih jika jumlah part tetap sedikit dan tiap part memiliki peran yang jelas, seperti masinis dan asisten pada KeretaApi.

7. Terapkan kriteria kode (siapa yang memanggil new) pada dua relasi has-a di Percobaan ini: Gerbong-Kursi dan Kursi-Penumpang. Manakah yang Aggregation dan manakah yang Composition? Tunjukkan baris kode yang menjadi bukti untuk masing-masing.

Jawab: Gerbong-Kursi adalah Composition karena Gerbong sendiri yang membuat setiap Kursi di dalam `initKursi()` dengan baris `this.arrayKursi[i] = new Kursi(String.valueOf(i + 1));`, tanpa menerima Kursi dari luar. Kursi-Penumpang adalah Aggregation karena objek Penumpang dibuat di luar Kursi, yaitu di `MainPercobaan4` (`Penumpang p = new Penumpang("12345", "Mr. Krab");`), lalu diberikan ke Kursi melalui `setPenumpang(p)`.

3.9 Percobaan 5 - Composition (Mobil dan Mesin)

Output

![alt text](img/percobaan-5.png)

3.10 Pertanyaan Percobaan 5

1. Pada class Mobil, baris manakah yang menunjukkan bahwa Mesin adalah bagian yang "dimiliki secara eksklusif" oleh Mobil (bukan sekadar "dipinjam")?

Jawab: Baris `this.mesin = new Mesin();` di dalam konstruktor Mobil. Objek Mesin dibuat sendiri oleh Mobil, tidak diterima lewat parameter, dan tidak ada setter/getter Mesin yang memungkinkan penggantian dari luar.

2. Apa yang terjadi secara desain jika ditambahkan method setMesin(Mesin mesin) pada class Mobil? Apakah relasi ini akan tetap menjadi Composition? Jelaskan.

Jawab: Jika ditambahkan `setMesin(Mesin mesin)`, objek Mesin dapat dibuat di luar Mobil dan diganti sesuka hati dari luar, sehingga kepemilikan eksklusif Mobil atas Mesin melemah. Relasi tersebut tidak lagi murni Composition dan cenderung berubah menjadi Aggregation (objek part dibuat dan di-inject dari luar).

3. Bandingkan dengan Percobaan 1 (Laptop-Processor): sebutkan satu perbedaan baris kode yang membuat salah satunya Aggregation dan yang lain Composition.

Jawab: Pada Percobaan 1, Laptop menerima Processor dari luar melalui parameter `public Laptop(String merk, Processor proc)` lalu menyimpannya, sehingga Aggregation. Pada Percobaan 5, Mobil membuat sendiri Mesin-nya dengan `this.mesin = new Mesin();` di dalam konstruktor tanpa parameter Mesin, sehingga Composition.

4. Jika objek mobil di MainPercobaan5 di-set null setelah tampilkanInfo() dipanggil, apa yang terjadi pada objek Mesin miliknya? Bandingkan dengan nasib objek Processor pada Percobaan 1 seandainya objek Laptop-nya dihapus, apakah Processor tersebut masih bisa "diselamatkan" oleh kode lain? Kenapa Mesin tidak bisa?

Jawab: Jika `mobil` di-set null, objek Mesin ikut tidak memiliki referensi lain sehingga menjadi tidak terjangkau dan bisa dihapus oleh garbage collector. Sebaliknya pada Percobaan 1, objek Processor masih bisa dipakai oleh kode lain karena referensinya dipegang variabel `p1` atau `p` di MainPercobaan1 di luar objek Laptop. Mesin tidak bisa karena hanya referensinya ada di dalam atribut `mesin` milik Mobil (tidak pernah diterima atau disimpan di variabel lain).

5. Coba (secara terpisah, boleh di file/package percobaan sendiri) tambahkan constructor kedua pada Mobil yang menerima parameter Mesin, mirip pola Percobaan 1. Kalau constructor ini yang dipakai, apakah Mobil-Mesin berubah menjadi Aggregation? Jelaskan alasannya.

Jawab: Iya, jika konstruktor yang dipakai adalah `public Mobil(String merek, Mesin mesin)`, objek Mesin dibuat di luar lalu di-inject ke Mobil sehingga relasinya menjadi Aggregation. Pada folder `percobaan5/modifikasi` sudah ditambahkan konstruktor tersebut dan diuji dengan `Mesin m = new Mesin("V8 Turbo"); Mobil mobil2 = new Mobil("Mustang", m);`.

3.11 Percobaan 6 - Dependency / Uses-A (Laptop Mencetak Dokumen ke Printer)

Output

![alt text](img/percobaan-6.png)

3.12 Pertanyaan Percobaan 6

1. Apakah class Laptop pada percobaan ini memiliki atribut bertipe Printer? Bandingkan dengan Percobaan 1, di mana Processor disimpan sebagai atribut Laptop.

Jawab: Pada konsep awal Dependency, Laptop tidak memiliki atribut bertipe Printer; Printer hanya muncul sebagai parameter method `cetakDokumen(Printer printer, String namaFile)`. Namun pada kode di folder `percobaan6` yang sudah dimodifikasi sesuai pertanyaan 4, Laptop memiliki atribut `private Printer printerDefault;`, sehingga Printer disimpan di dalam Laptop seperti Processor pada Percobaan 1.

2. Setelah method cetakDokumen() selesai dijalankan, apakah Laptop masih menyimpan referensi ke objek printer yang tadi dipakai? Jelaskan berdasarkan baris kode class Laptop.

Jawab: Pada versi awal Dependency, tidak; referensi printer hanya hidup selama method karena hanya parameter. Pada kode yang sudah dimodifikasi, Laptop masih menyimpan referensi printer karena `printerDefault` adalah atribut yang diisi lewat konstruktor dan dipakai kembali di `cetakDokumen(String namaFile)`.

3. Mengapa relasi Laptop-Printer pada percobaan ini disebut Dependency (uses-a), bukan Aggregation, meskipun sama-sama melibatkan dua objek yang saling berinteraksi?

Jawab: Disebut Dependency karena pada bentuk awalnya Laptop hanya memakai objek Printer sesaat lewat parameter method, tidak pernah menyimpannya sebagai atribut dan tidak memiliki Printer secara permanen. Aggregation mengharuskan objek part disimpan sebagai atribut (has-a), sedangkan Dependency hanya uses-a (memakai sesaat).

4. Coba ubah kode Laptop supaya Printer disimpan sebagai atribut (mis. private Printer printerDefault, diisi lewat constructor atau setter, lalu dipakai kembali di cetakDokumen() tanpa parameter Printer). Apakah relasi ini sekarang berubah dari Dependency menjadi Aggregation? Jelaskan.

Jawab: Iya, berubah menjadi Aggregation karena Printer sekarang disimpan sebagai atribut `printerDefault`, di-inject lewat konstruktor/setter, dan dapat dipakai berulang kali oleh Laptop. Implementasi ini sudah ada pada `Laptop.java` di folder `percobaan6`, lengkap dengan guard clause `if (printerDefault != null)`.

5. Lengkapi tabel: untuk masing-masing dari Aggregation, Composition, dan Dependency, sebutkan (a) apakah objek part disimpan sebagai atribut atau tidak, dan (b) siapa yang memanggil new untuk membuat objek part tersebut.

Jawab:

| Relasi | (a) Part disimpan sebagai atribut? | (b) Siapa yang memanggil new? |
| --- | --- | --- |
| Aggregation | Ya | Objek part dibuat di luar class whole (misalnya di class Main), lalu di-inject lewat konstruktor/setter |
| Composition | Ya | Class whole sendiri yang memanggil new untuk membuat objek part (misalnya di dalam konstruktor) |
| Dependency | Tidak (hanya parameter method) | Dibuat di luar, biasanya di class pemanggil/main, lalu diberikan ke method |

4. Kesimpulan

Pada Jobsheet 4 dipelajari relasi antar kelas yaitu Aggregation, Composition, dan Dependency. Aggregation terjadi ketika objek part dibuat di luar class whole lalu di-inject dan tetap bisa berdiri sendiri; Composition terjadi ketika class whole sendiri yang membuat objek part sehingga siklus hidupnya terikat penuh; Dependency terjadi ketika suatu class hanya memakai objek lain sesaat melalui parameter method.

5. Tugas Praktikum

5.1 Tugas Praktikum - Sistem Perpustakaan

Studi kasus yang dibuat adalah sistem perpustakaan dengan class `Buku`, `Perpustakaan`, `Peminjaman`, `BuktiPeminjaman`, `Notifikasi`, dan `Main`.

- Aggregation: `Perpustakaan` memiliki array `Buku[] daftarBuku`, sedangkan objek `Buku` dibuat di luar (di class `Main`) lalu ditambahkan lewat `tambahBuku(buku)`.
- Composition: `Peminjaman` membuat sendiri objek `BuktiPeminjaman` di dalam konstruktornya dengan baris `this.bukti = new BuktiPeminjaman(nomorBukti);`.
- Dependency: method `kirimNotifikasi(Notifikasi notif)` pada `Peminjaman` hanya menerima objek `Notifikasi` sebagai parameter sesaat untuk mengirim pesan, tanpa menyimpannya sebagai atribut.

Output

![alt text](img/tugasPraktikum.png)

5.2 Jawaban Pertanyaan Tugas Mandiri

1. Bagaimana memutuskan sebuah relasi antar class seharusnya Aggregation, Composition, atau Dependency?

Jawab: Pertama, tanyakan apakah objek part disimpan sebagai atribut oleh class lain atau hanya dipakai sesaat lewat parameter method. Jika hanya lewat parameter, relasinya Dependency. Jika disimpan sebagai atribut, tanyakan siapa yang memanggil `new` untuk membuat objek part: jika class whole sendiri yang membuat dan tidak ada cara menggantinya dari luar, relasinya Composition; jika objek part dibuat di luar lalu di-inject, relasinya Aggregation. Selain itu, pertimbangkan juga apakah objek part masih bisa hidup mandiri tanpa class whole.

Laporan Praktikum Pemrograman Berbasis Objek

Jobsheet 9 - Abstract Class dan Interface

Identitas Mahasiswa

Nama : Syahrur Ramadhan

NIM : 254107020008

Kelas : TI-2G

Repository : https://github.com/syahrur2602/PRAKPBO_2G_26/tree/main/Jobsheet9

3. Percobaan

3.1 Percobaan 1 - Abstract Class (Hewan, Kucing, Ikan, Orang)

Output

![alt text](img/percobaan-1.png)

3.2 Pertanyaan Percobaan 1

1. Jelaskan jalannya program di atas. Mengapa pemanggilan this.hewanPeliharaan.bergerak() di class Orang menghasilkan output yang berbeda untuk Ani dan Budi?

Jawab: Program membuat objek Kucing dan Ikan, lalu Ani memelihara Kucing dan Budi memelihara Ikan. Saat `ajakPeliharaanJalanJalan()` dipanggil, `this.hewanPeliharaan.bergerak()` memanggil method `bergerak()` pada objek hewan peliharaan masing-masing. Method tersebut abstrak di Hewan dan di-override berbeda oleh Kucing dan Ikan, sehingga Ani mencetak cara berjalan dengan kaki sedangkan Budi mencetak cara berenang dengan sirip.

2. Tambahkan baris Hewan hewan = new Hewan(); pada method main(). Tunjukkan hasil kompilasinya dan jelaskan secara singkat.

Jawab: Kompilasi gagal dengan pesan `Hewan is abstract; cannot be instantiated`. Abstract class tidak dapat dibuat objeknya secara langsung dengan `new`; objek harus dibuat dari class turunan yang konkret.

3. Bolehkah sebuah class yang meng-extend abstract class tidak mengimplementasikan abstract method induknya? Buktikan dengan menghapus method bergerak() dari class Ikan, lalu tunjukkan hasil kompilasinya dan jelaskan.

Jawab: Tidak boleh, kecuali class turunannya juga dideklarasikan abstrak. Jika method `bergerak()` dihapus dari Ikan tanpa mengubah deklarasi class, muncul error `Ikan is not abstract and does not override abstract method bergerak() in Hewan`. Class konkret wajib meng-override semua abstract method superclass-nya.

4. Tambahkan abstract method public abstract void bernapas(); di dalam class Ikan tanpa mengubah deklarasi class Ikan. Tunjukkan hasil kompilasinya dan jelaskan aturan yang dilanggar.

Jawab: Kompilasi gagal dengan pesan `Ikan is not abstract and does not override abstract method bernapas() in Ikan` (abstract method dalam class yang tidak abstract). Aturan yang dilanggar adalah class yang memiliki abstract method wajib dideklarasikan `abstract`, dan class turunan yang konkret wajib mengimplementasikan semua abstract method.

3.3 Percobaan 2 - Interface (ICumlaude, Mahasiswa, Sarjana, PascaSarjana, Rektor)

Output

![alt text](img/percobaan-2.png)

3.4 Pertanyaan Percobaan 2

1. Mengapa pada langkah 7 terjadi error? Tuliskan pesan error-nya dan jelaskan bagaimana Anda memperbaikinya.

Jawab: Error muncul karena `pakRektor.beriSertifikatCumlaude(mhsBiasa)` mengirim objek `Mahasiswa` biasa ke parameter bertipe `ICumlaude`, padahal class Mahasiswa tidak meng-implements ICumlaude. Pesannya `incompatible types: Mahasiswa cannot be converted to ICumlaude`. Perbaikannya dengan menghapus atau mengomentari pemanggilan `beriSertifikatCumlaude(mhsBiasa)` sehingga hanya objek Sarjana dan PascaSarjana yang implements ICumlaude yang dikirim (seperti pada `Program.java` di folder `Percobaan2`).

2. Dapatkah method kuliahDiKampus() dipanggil dari objek sarjanaCumlaude di class Program? Mengapa demikian?

Jawab: Dapat, karena `sarjanaCumlaude` bertipe `Sarjana` yang meng-extend `Mahasiswa`, sehingga mewarisi method public `kuliahDiKampus()` dari Mahasiswa.

3. Dapatkah method kuliahDiKampus() dipanggil dari parameter mahasiswaCumlaude di method beriSertifikatCumlaude() pada class Rektor? Mengapa demikian?

Jawab: Tidak dapat, karena parameter `mahasiswaCumlaude` bertipe interface `ICumlaude` yang hanya mengenal method `lulus()` dan `meraihIPKTinggi()`. Method `kuliahDiKampus()` tidak dideklarasikan di interface ICumlaude, sehingga perlu downcast ke Mahasiswa terlebih dahulu bila ingin dipanggil.

4. Hapus kata kunci public pada method lulus() di class Sarjana. Tunjukkan hasil kompilasinya dan jelaskan, lalu kembalikan seperti semula.

Jawab: Kompilasi gagal dengan pesan `attempting to assign weaker access privileges; was public`, karena method di interface secara otomatis bersifat public abstract sehingga implementasinya di class wajib public dan tidak boleh memiliki akses lebih sempit.

3.5 Percobaan 3 - Multiple Interface (IBerprestasi)

Output

![alt text](img/percobaan-3.png)

3.6 Pertanyaan Percobaan 3

1. Pada interface IBerprestasi, ganti modifier public pada method menjuaraiKompetisi() menjadi protected dan pada method membuatPublikasiIlmiah() menjadi private. Apa yang terjadi? Jelaskan alasannya, lalu kembalikan seperti semula.

Jawab: Keduanya menyebabkan error kompilasi karena modifier `protected` dan `private` tidak diperbolehkan pada method interface (`modifier protected not allowed here` dan `modifier private not allowed here`). Method interface selalu otomatis public abstract.

2. Tambahkan baris IBerprestasi prestasi = new IBerprestasi(); pada method main(). Mengapa baris tersebut error?

Jawab: Error kompilasi karena `IBerprestasi` adalah interface, dan interface tidak dapat diinstansiasi langsung dengan `new` (`IBerprestasi is abstract; cannot be instantiated`). Objek harus dibuat dari class yang meng-implements interface tersebut.

3. Apabila Sarjana Berprestasi harus menjuarai kompetisi NASIONAL dan menerbitkan artikel di jurnal NASIONAL, modifikasilah class-class yang terkait agar di class Program objek pakRektor dapat memberikan sertifikat mawapres kepada objek sarjanaCumlaude, dengan output seperti yang diharapkan.

Jawab: Modifikasinya adalah mengubah deklarasi `Sarjana` menjadi `public class Sarjana extends Mahasiswa implements ICumlaude, IBerprestasi`, lalu menambahkan implementasi `menjuaraiKompetisi()` yang mencetak `Saya telah menjuarai kompetisi NASIONAL` dan `membuatPublikasiIlmiah()` yang mencetak `Saya menerbitkan artikel di jurnal NASIONAL`. Setelah itu di `Program` ditambahkan pemanggilan `pakRektor.beriSertifikatMawapres(sarjanaCumlaude)` di samping `masterCumlaude`, sehingga sertifikat Mawapres dapat diberikan kepada Sarjana dan PascaSarjana. (Pada kode di folder `Percobaan3` saat ini baru `masterCumlaude` yang dipanggil.)

4. Kesimpulan

Pada Jobsheet 9 dipelajari abstract class dan interface. Abstract class tidak dapat diinstansiasi dan dapat berisi abstract method yang wajib di-override oleh class turunan konkret. Interface adalah kontrak method yang harus diimplementasikan dengan `implements`, method-nya otomatis public abstract, dan satu class boleh meng-implements lebih dari satu interface. Abstract class digunakan untuk hubungan "adalah", sedangkan interface untuk kemampuan "dapat".

5. Tugas Praktikum

5.1 Tugas - Karakteristik dan Jenis Makanan Binatang

Program menggunakan abstract class `Binatang` dengan atribut `nama` dan `jmlKaki`, serta method abstrak `displayData()`. Interface `IKarnivora` dan `IHerbivora` sama-sama memiliki method `displayMakan()`. Class `Keledai` implements `IHerbivora`, `Singa` implements `IKarnivora`, dan `Gorilla` implements keduanya sehingga cukup menulis satu method `displayMakan()` untuk kedua interface. Class `Program` menguji ketiga binatang dengan data Keledai ("Keledai", 4, "Hehehehe", "Abu-Abu"), Gorilla ("Gulali", 4, "Haaum Hauum", "Hitam Manis"), dan Singa ("CingaCing", 4, "Roaar Roaaar", "Coklat").

Output

![alt text](img/tugasPraktikum.png)

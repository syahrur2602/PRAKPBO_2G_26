Laporan Praktikum Pemrograman Berbasis Objek

Jobsheet 8 - Polimorfisme

Identitas Mahasiswa

Nama : Syahrur Ramadhan

NIM : 254107020008

Kelas : TI-2G

Repository : https://github.com/syahrur2602/PRAKPBO_2G_26/tree/main/Jobsheet8

3. Percobaan

3.1 Percobaan 1 - Bentuk Dasar Polimorfisme

Output

![alt text](img/percobaan-1.png)

3.2 Pertanyaan Percobaan 1

1. Class apa saja yang merupakan turunan dari class Employee?

Jawab: Class `PermanentEmployee` dan `InternshipEmployee`.

2. Class apa saja yang meng-implements interface Payable?

Jawab: Class `PermanentEmployee` dan `ElectricityBill`.

3. Pada MainPercobaan1, mengapa e dapat diisi dengan objek pEmp (PermanentEmployee) dan iEmp (InternshipEmployee)?

Jawab: Karena `e` bertipe Employee, sedangkan `PermanentEmployee` dan `InternshipEmployee` adalah subclass dari Employee (hubungan is-a). Referensi superclass boleh menunjuk objek subclass (upcasting).

4. Pada MainPercobaan1, mengapa p dapat diisi dengan objek pEmp (PermanentEmployee) dan eBill (ElectricityBill)?

Jawab: Karena `p` bertipe Payable, dan kedua class tersebut meng-implements interface Payable, sehingga objeknya merupakan bentuk dari Payable.

5. Apa penyebab error pada p = iEmp; dan e = eBill;? Bandingkan dengan error pada Vegetarian v2 = l;.

Jawab: `p = iEmp;` gagal dengan pesan `incompatible types: InternshipEmployee cannot be converted to Payable` karena InternshipEmployee tidak meng-implements Payable. `e = eBill;` gagal dengan `incompatible types: ElectricityBill cannot be converted to Employee` karena ElectricityBill bukan turunan Employee. Hal yang sama terjadi pada `Vegetarian v2 = l;` karena Lion tidak meng-implements Vegetarian, sehingga bukan bentuk dari tipe Vegetarian.

6. Pada GambaranDasar, variabel a bertipe Animal, tetapi getClass() menampilkan Deer. Apa beda tipe referensi dan tipe objek?

Jawab: Tipe referensi adalah tipe yang ditulis pada variabel (Animal), yang diperiksa compiler untuk menentukan anggota yang boleh dipanggil. Tipe objek adalah class sebenarnya dari objek di memori (Deer), yang ditampilkan `getClass()` dan dipakai JVM saat menjalankan method yang di-override.

7. Ambil kesimpulan tentang konsep dan bentuk dasar polimorfisme.

Jawab: Polimorfisme adalah kemampuan satu referensi bertipe superclass atau interface untuk menunjuk objek dari subclass atau class yang meng-implements interface tersebut. Tipe referensi menentukan apa yang boleh dipanggil saat kompilasi, sedangkan tipe objek menentukan implementasi method yang dijalankan saat runtime.

3.3 Percobaan 2 - Virtual Method Invocation

Output

![alt text](img/percobaan-2.png)

3.4 Pertanyaan Percobaan 2

1. Pada langkah 1, mengapa e.getEmployeeInfo() dan pEmp.getEmployeeInfo() menghasilkan hasil yang sama?

Jawab: Karena `e` menunjuk objek `pEmp` yang sama, yaitu bertipe `PermanentEmployee`. Keduanya akhirnya menjalankan method `getEmployeeInfo()` versi override milik PermanentEmployee.

2. Mengapa pemanggilan e.getEmployeeInfo() disebut pemanggilan method virtual, sedangkan pEmp.getEmployeeInfo() tidak?

Jawab: `e.getEmployeeInfo()` dipanggil melalui referensi bertipe superclass Employee, sehingga compiler tidak tahu persis implementasi yang akan dijalankan dan JVM memilihnya saat runtime berdasarkan objek yang ditunjuk (virtual method invocation). Pada `pEmp.getEmployeeInfo()`, tipe referensi sudah PermanentEmployee sehingga method yang dijalankan sudah jelas tanpa perlu pemilihan polimorfik.

3. Jelaskan maksud virtual method invocation. Mengapa disebut virtual?

Jawab: Virtual method invocation adalah pemanggilan method hasil overriding melalui referensi polimorfik, di mana method yang dijalankan ditentukan oleh tipe objek sebenarnya saat runtime, bukan tipe referensi saat kompilasi. Disebut virtual karena pemilihan versi method dilakukan secara dinamis (dynamic method dispatch) oleh JVM.

4. Pada langkah 3, mengapa pernyataan e.getEmployeeInfo() yang sama menghasilkan keluaran berbeda?

Jawab: Karena `e` sekarang menunjuk objek `iEmp` bertipe `InternshipEmployee`, sehingga JVM menjalankan method `getEmployeeInfo()` versi InternshipEmployee, sedangkan sebelumnya `e` menunjuk objek `PermanentEmployee`.

5. Pada langkah 4, mengapa e.getSalary() ditolak compiler padahal objek yang ditunjuk e adalah PermanentEmployee?

Jawab: Compiler hanya memeriksa anggota yang dikenal oleh tipe referensi `e`, yaitu Employee. Method `getSalary()` tidak dideklarasikan di Employee (hanya ada di PermanentEmployee), sehingga muncul error `cannot find symbol ... method getSalary() ... location: variable e of type Employee`. Untuk memanggilnya perlu downcast ke PermanentEmployee.

3.5 Percobaan 3 - Heterogeneous Collection

Output

![alt text](img/percobaan-3.png)

3.6 Pertanyaan Percobaan 3

1. Mengapa array e dapat berisi objek pEmp (PermanentEmployee) dan iEmp (InternshipEmployee) yang bertipe berbeda?

Jawab: Karena array bertipe `Employee[]`, dan kedua objek merupakan turunan dari Employee sehingga boleh menjadi elemen array bertipe superclass tersebut (polimorfisme).

2. Mengapa array p dapat berisi objek pEmp (PermanentEmployee) dan eBill (ElectricityBill) yang bertipe berbeda?

Jawab: Karena array bertipe `Payable[]`, dan kedua objek meng-implements interface Payable, sehingga keduanya adalah bentuk dari Payable.

3. Mengapa terjadi error pada Employee[] e2 = {pEmp, iEmp, eBill};?

Jawab: Karena `eBill` bertipe `ElectricityBill` yang tidak mewarisi Employee (hanya meng-implements Payable), sehingga muncul error `incompatible types: ElectricityBill cannot be converted to Employee` dan tidak boleh dimasukkan ke array Employee[].

4. Pada perulangan for (Employee emp : e), mengapa setiap elemen menghasilkan teks yang berbeda padahal pemanggilannya sama?

Jawab: Karena pemanggilan `emp.getEmployeeInfo()` adalah virtual method invocation; tipe objek sebenarnya menentukan versi method yang dijalankan (PermanentEmployee atau InternshipEmployee), sehingga teks yang dihasilkan berbeda walaupun pernyataannya sama.

3.7 Percobaan 4 - Polymorphic Argument, instanceof, dan Casting Objek

Output

![alt text](img/percobaan-4.png)

3.8 Pertanyaan Percobaan 4

1. Pada MainPercobaan4, mengapa ow.pay(eBill) dan ow.pay(pEmp) dapat dilakukan, padahal parameter pay() bertipe Payable? Perhatikan bahwa eBill adalah ElectricityBill dan pEmp adalah PermanentEmployee.

Jawab: Karena parameter `pay(Payable p)` menerima tipe interface Payable, dan baik `ElectricityBill` maupun `PermanentEmployee` meng-implements Payable. Jadi keduanya dapat dikirim sebagai argumen (polymorphic argument).

2. Apa tujuan membuat parameter bertipe Payable pada method pay() di class Owner?

Jawab: Agar `pay()` dapat menerima berbagai jenis objek yang dapat dibayar (PermanentEmployee maupun ElectricityBill) secara polimorfik tanpa harus membuat method terpisah untuk tiap tipe, serta mudah diperluas bila ada class Payable baru.

3. Mengapa ow.pay(iEmp) menyebabkan error?

Jawab: Karena `iEmp` bertipe `InternshipEmployee` yang tidak meng-implements Payable, sehingga muncul error `incompatible types: InternshipEmployee cannot be converted to Payable`.

4. Pada Owner, untuk apa sintaks p instanceof ElectricityBill diperlukan?

Jawab: Untuk memeriksa tipe objek sebenarnya sebelum melakukan downcasting, sehingga hanya objek yang benar-benar ElectricityBill yang di-cast dan method khususnya (`getBillInfo()`) dipanggil dengan aman.

5. Pada Owner, untuk apa casting (ElectricityBill) p diperlukan? Mengapa objek p bertipe Payable harus di-cast ke eb bertipe ElectricityBill?

Jawab: Referensi bertipe Payable hanya mengenal method `getPaymentAmount()`, sedangkan `getBillInfo()` tidak dideklarasikan di Payable. Casting ke `ElectricityBill` diperlukan agar method `getBillInfo()` yang dimiliki subclass dapat dipanggil.

6. Pada Eksperimen4, mengapa kode lolos kompilasi tetapi gagal saat dijalankan? Bagaimana instanceof mencegah kegagalan tersebut?

Jawab: Kode lolos kompilasi karena compiler hanya memeriksa bahwa casting dari Employee ke PermanentEmployee masuk akal (keduanya dalam satu hierarki), tetapi saat dijalankan objek sebenarnya adalah `InternshipEmployee`, sehingga JVM melempar `ClassCastException`. Pemeriksaan `instanceof PermanentEmployee` sebelum casting dapat mencegah kegagalan karena memastikan objek benar-benar bertipe tersebut sebelum di-cast.

4. Kesimpulan

Pada Jobsheet 8 dipelajari polimorfisme, yaitu referensi superclass atau interface yang dapat menunjuk objek subclass/implementor. Polimorfisme memungkinkan virtual method invocation, heterogeneous collection, dan polymorphic argument. Perbedaan tipe referensi dan tipe objek menentukan method yang boleh dipanggil saat kompilasi versus method yang dijalankan saat runtime. `instanceof` dan casting digunakan untuk memeriksa dan mengakses anggota subclass secara aman.

5. Tugas Praktikum

5.1 Tugas 1 - Permainan Zombie, Barrier, dan Plant

Program terdiri dari abstract class `Zombie` yang meng-implements `Destroyable`, subclass `WalkingZombie` dan `JumpingZombie`, class `Barrier` yang meng-implements `Destroyable`, dan `Plant` dengan method `doDestroy(Destroyable d)`. Setelah 4 kali penghancuran, WalkingZombie memiliki Health 42, JumpingZombie Health 66, dan Barrier Strength 64.

Output

![alt text](img/tugasPraktikum-1.png)

Pertanyaan analisis:

a. Mengapa Plant.doDestroy() dapat menerima WalkingZombie, JumpingZombie, dan Barrier padahal ketiganya tidak berada dalam satu hierarki class?

Jawab: Karena parameter `doDestroy(Destroyable d)` bertipe interface Destroyable, dan ketiganya sama-sama meng-implements Destroyable (WalkingZombie dan JumpingZombie melalui Zombie, Barrier langsung), sehingga semuanya adalah bentuk dari Destroyable.

b. Pada d.destroyed() di dalam Plant, apa tipe referensi dan tipe objek, dan versi destroyed() mana yang dijalankan untuk tiap pemanggilan di MainTugas1?

Jawab: Tipe referensinya adalah `Destroyable`, sedangkan tipe objeknya adalah objek sebenarnya yang dikirim. Saat `p.doDestroy(wz)` dijalankan method `WalkingZombie.destroyed()` yang dipanggil (health berkurang 20%); untuk `jz` dijalankan `JumpingZombie.destroyed()` (health berkurang 10%); untuk `b` dijalankan `Barrier.destroyed()` (strength menjadi 90%).

c. Apa yang terjadi bila Anda menulis new Zombie(100, 1)? Tuliskan pesan errornya.

Jawab: Terjadi error kompilasi karena Zombie adalah abstract class, dengan pesan `Zombie is abstract; cannot be instantiated`.

5.2 Tugas 2 - Heterogeneous Collection, instanceof, dan Casting

Program menyimpan objek WalkingZombie, JumpingZombie, dan Barrier dalam array `Destroyable[]`, menghancurkan semuanya 4 kali, lalu menelusuri array: objek Zombie di-cast ke Zombie untuk memanggil `heal()` dan `getZombieInfo()`, sedangkan Barrier di-cast ke Barrier untuk mencetak `getBarrierInfo()`. Hasilnya Walking Zombie Health 46, Jumping Zombie Health 92, dan Barrier Strength 64.

Output

![alt text](img/tugasPraktikum-2.png)

Pertanyaan analisis:

a. Mengapa array harus bertipe Destroyable, bukan Zombie?

Jawab: Karena array juga harus menampung objek Barrier, sedangkan Barrier bukan turunan Zombie. Satu-satunya tipe bersama yang dapat menampung ketiganya adalah interface Destroyable.

b. Mengapa casting ke Zombie diperlukan sebelum memanggil heal()?

Jawab: Karena referensi bertipe Destroyable hanya mengenal method `destroyed()`, sedangkan `heal()` dideklarasikan di Zombie. Casting ke Zombie diperlukan agar compiler mengenali method `heal()`.

c. Apa yang terjadi bila pemeriksaan instanceof dihilangkan dan elemen Barrier di-cast ke Zombie?

Jawab: Kode akan lolos kompilasi, tetapi saat dijalankan muncul `ClassCastException` karena objek sebenarnya Barrier tidak dapat di-cast menjadi Zombie.

5.3 Tugas 3 - Prediksi Hasil Kompilasi

| Pernyataan | Prediksi | Alasan |
| --- | --- | --- |
| Zombie z = new WalkingZombie(100, 1); | OK | WalkingZombie adalah subclass Zombie, terjadi upcasting |
| Destroyable d = z; | OK | Zombie meng-implements Destroyable |
| Zombie z2 = d; | Error kompilasi | Tidak ada konversi otomatis dari Destroyable ke Zombie; perlu cast eksplisit |
| Zombie z3 = (Zombie) d; | OK | Downcasting eksplisit dan objek sebenarnya WalkingZombie yang merupakan Zombie |
| Zombie z4 = new Zombie(100, 1); | Error kompilasi | Zombie adalah abstract class dan tidak dapat diinstansiasi |
| Destroyable d2 = new Plant(); | Error kompilasi | Plant tidak meng-implements Destroyable |
| Zombie z5 = new JumpingZombie(100, 2); | OK | JumpingZombie adalah subclass Zombie |
| WalkingZombie w = (WalkingZombie) z5; | Error saat dijalankan | Objek sebenarnya JumpingZombie tidak dapat di-cast menjadi WalkingZombie (ClassCastException) |

Output

![alt text](img/tugasPraktikum-3.png)

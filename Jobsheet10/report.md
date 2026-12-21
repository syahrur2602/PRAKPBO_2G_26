Laporan Praktikum Pemrograman Berbasis Objek

Jobsheet 10 - SOLID Principle dan Collections

Identitas Mahasiswa

Nama : Syahrur Ramadhan

NIM : 254107020008

Kelas : TI-2G

Repository : https://github.com/syahrur2602/PRAKPBO_2G_26/tree/main/Jobsheet10

3. Percobaan

3.1 Percobaan 1 - Customer, Exception, dan Account

Percobaan 1 membuat tiga class dasar: `Customer` (atribut name dan phone), `InsufficientBalanceException` (checked exception turunan Exception), dan abstract class `Account` (atribut accountNumber, owner, balance, overloading `deposit(double)` dan `deposit(double, String)`, method `withdraw()` yang memanggil `canWithdraw()`, serta abstract method `monthlyFee()`). Pada tahap ini belum ada program utama sehingga checkpoint-nya adalah proyek berhasil dikompilasi tanpa error.

3.2 Percobaan 2 - Subclass dan Interface (SavingsAccount, CheckingAccount, InterestBearing)

Percobaan 2 menambahkan interface `InterestBearing` dengan method `applyInterest()`, serta dua subclass `Account`:
- `SavingsAccount` extends Account implements InterestBearing, memiliki saldo minimum Rp50.000, monthlyFee 0, dan menerapkan bunga lewat `deposit()`.
- `CheckingAccount` extends Account, mengizinkan overdraft, dan memiliki biaya bulanan Rp15.000.

Pada tahap ini juga belum ada output program; checkpoint-nya adalah kompilasi berhasil tanpa error.

3.3 Percobaan 3 - Bank Berbasis Array dan Program Utama

Percobaan 3 membuat class `Bank` berbasis array `Account[]` dengan kapasitas tetap dan class `Main` yang membuat tiga rekening, mencoba dua penarikan, lalu menjalankan proses akhir bulan. Hasilnya penarikan 70000 ditolak karena saldo akan kurang dari batas minimum SavingsAccount, penarikan 30000 berhasil, rekening tabungan mendapat bunga, dan biaya bulanan ditampilkan sesuai jenis rekening.

Output

![alt text](img/percobaan-3.png)

3.4 Percobaan 4 - Bank Beralih dari Array ke Map

Percobaan 4 mengganti penyimpanan rekening di `Bank` dari array `Account[]` menjadi `Map<String, Account>` dengan `LinkedHashMap`. Nomor rekening menjadi kunci, sehingga `findAccount()` cukup memakai `accounts.get()`, dan penelusuran memakai `accounts.values()`. Konstruktor Bank tidak lagi memerlukan kapasitas. Output program tetap sama dengan Percobaan 3.

Output

![alt text](img/percobaan-4.png)

3.5 Percobaan 5 - Transaction dan Single Responsibility Principle

Percobaan 5 menambahkan `TransactionType` (enum DEPOSIT, WITHDRAW) dan class `Transaction`, lalu `Account` menyimpan `List<Transaction> history` yang mencatat setiap deposit dan withdraw yang berhasil. Class `Bank` ditambahkan method `printHistory()` dan `Main` memanggil `printHistory("A003")`. Output sama dengan sebelumnya ditambah dua baris riwayat transaksi A003 (WITHDRAW 30000.0 dan DEPOSIT 1400.0).

Output

![alt text](img/percobaan-5.png)

3.6 Percobaan 6 - AccountRepository dan Dependency Inversion Principle

Percobaan 6 memisahkan tanggung jawab penyimpanan dari `Bank` dengan membuat interface `AccountRepository` (`save`, `findByNumber`, `findAll`) dan implementasi `InMemoryAccountRepository` berbasis `LinkedHashMap`. `Bank` sekarang menerima `AccountRepository` melalui konstruktor dan tidak tahu detail penyimpanannya. Output tetap sama dengan Percobaan 5.

Output

![alt text](img/percobaan-6.png)

3.7 Percobaan 7 - Menelusuri OCP, LSP, dan ISP

Percobaan 7 membuktikan tiga prinsip SOLID pada kode yang sudah dibangun:
- Open/Closed Principle: `Account.java` dan `Bank.java` tidak pernah menyebut nama `SavingsAccount` maupun `CheckingAccount`; aturan penarikan baru cukup ditambahkan lewat override `canWithdraw()`.
- Liskov Substitution Principle: `Bank.processMonthEnd()` memanggil `acc.monthlyFee()` melalui tipe `Account`, dan tiap subclass mengembalikan nilai yang benar (Savings 0.0, Checking 15000.0) tanpa membuat program salah.
- Interface Segregation Principle: `InterestBearing` hanya berisi `applyInterest()` dan hanya diimplementasikan `SavingsAccount`; `CheckingAccount` tidak dipaksa mengimplementasikan method yang tidak relevan.

Output

![alt text](img/percobaan-7.png)

4. Kesimpulan

Pada Jobsheet 10 dibangun aplikasi Bank Mini yang menerapkan abstract class, inheritance, interface, exception, overloading, dan polimorfisme. Java Collections (`LinkedHashMap`, `ArrayList`) digunakan untuk menggantikan array berukuran tetap, lalu prinsip SOLID diterapkan: SRP dengan memisahkan `Transaction`, DIP dengan `AccountRepository`, OCP dan LSP melalui subclass `Account`, serta ISP melalui interface kecil `InterestBearing`.

5. Tugas Praktikum

5.1 Tugas Mandiri - BusinessAccount

Ditambahkan class `BusinessAccount extends Account` dengan saldo minimum Rp1.000.000, tidak berbunga, `monthlyFee()` mengembalikan 0, dan `printInfo()` menambahkan baris `Account type: Business`. Class ini didaftarkan ke `Bank` lalu `processMonthEnd()` dan `printAllAccounts()` dijalankan tanpa mengubah `Account.java` maupun `Bank.java`.

Output

![alt text](img/tugasPraktikum.png)

Dari output terlihat baris `A004 monthly fee: 0.0` muncul di antara baris proses akhir bulan lainnya, `A004 - Budi - balance: 2000000.0` diikuti `Account type: Business` muncul di `printAllAccounts()`, dan tidak ada baris `A004 interest applied` karena BusinessAccount tidak meng-implement `InterestBearing`.

5.2 Jawaban Pertanyaan Tugas Mandiri

a. Sebutkan prinsip SOLID mana yang dibuktikan oleh fakta bahwa Account.java dan Bank.java tidak berubah sama sekali setelah BusinessAccount ditambahkan, dan jelaskan mengapa.

Jawab: Fakta tersebut membuktikan Open/Closed Principle dan Liskov Substitution Principle. OCP karena sistem terbuka untuk diperluas dengan class baru (`BusinessAccount`) tanpa mengubah kode lama (`Account` dan `Bank`), dan LSP karena `BusinessAccount` dapat menggantikan `Account` di dalam koleksi Bank serta diproses dengan cara yang sama tanpa membuat program salah.

b. processMonthEnd() memakai instanceof InterestBearing, bukan instanceof SavingsAccount. Jelaskan mengapa BusinessAccount otomatis diperlakukan benar (tidak dikenai bunga) tanpa Bank.java perlu tahu apa pun tentang keberadaannya.

Jawab: Karena `processMonthEnd()` hanya memeriksa kemampuan abstrak `InterestBearing`, bukan nama class konkret. `BusinessAccount` tidak meng-implement `InterestBearing`, sehingga kondisi `acc instanceof InterestBearing` bernilai false dan bunga tidak diberikan; Bank tidak perlu mengetahui keberadaan atau aturan khusus BusinessAccount.

c. Suatu saat nanti, InMemoryAccountRepository akan diganti kelas lain yang menyimpan data ke database. Jelaskan mengapa Bank.java tidak perlu diubah satu baris pun untuk pergantian itu, dan prinsip SOLID mana yang membuat ini mungkin.

Jawab: `Bank` hanya bergantung pada interface `AccountRepository`, bukan pada class `InMemoryAccountRepository`. Untuk mengganti penyimpanan ke database, cukup membuat class baru yang meng-implements `AccountRepository` lalu mengirimkannya ke konstruktor `Bank` di `Main`; `Bank.java` tidak perlu diubah. Hal ini dimungkinkan oleh Dependency Inversion Principle.

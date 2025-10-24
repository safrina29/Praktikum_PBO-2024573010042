# Laporan Modul 2: Dasar Pemrograman Java
**Mata Kuliah:** Praktikum Pemrograman Berorientasi Objek   
**Nama:** [Safrina]  
**NIM:** [2024573010042]  
**Kelas:** [TI 2A]

---

## 1. Abstrak
Praktikum ini membahas dasar-dasar pemrograman Java yang meliputi variabel dan tipe data, input-output, struktur kontrol percabangan, serta struktur kontrol perulangan. Pada bagian variabel dan tipe data, mahasiswa belajar bagaimana menyimpan dan mengelola data dengan tipe yang sesuai. Praktikum input-output memperkenalkan penggunaan kelas Scanner untuk membaca masukan dari pengguna serta menampilkan hasil ke layar. Struktur percabangan, seperti if-else dan switch, dipelajari untuk membuat keputusan berdasarkan kondisi tertentu sehingga program dapat berjalan lebih dinamis. Selanjutnya, struktur perulangan for, while, dan do-while digunakan untuk mengeksekusi kode secara berulang tanpa perlu menuliskan instruksi yang sama berkali-kali. Nested loop juga diperkenalkan untuk membuat pola yang lebih kompleks seperti tabel perkalian dan pola angka.
Tujuan Praktikum
1.Memahami konsep variabel dan tipe data sebagai dasar penyimpanan informasi dalam program.
2.Mempelajari cara penggunaan input-output untuk berinteraksi dengan pengguna melalui keyboard dan layar.
3.Mengetahui penerapan struktur kontrol percabangan (if-else, switch) untuk pengambilan keputusan berdasarkan kondisi.
4.Menguasai struktur kontrol perulangan (for, while, do-while) untuk menyelesaikan proses yang bersifat berulang.
5.Mengenal penggunaan nested loop untuk membangun pola dan tabel yang lebih kompleks.
6.Melatih logika berpikir terstruktur dalam menyusun alur program.
7.Menyiapkan dasar pemahaman bagi mahasiswa untuk mempelajari konsep pemrograman Java yang lebih lanjut.

---
## 2. Praktikum
### Praktikum 1 - Variabel Dan Tipe Data
#### Dasar Teori
, variabel adalah tempat penyimpanan data yang memiliki nama dan nilai tertentu. Variabel memudahkan programmer untuk menyimpan, mengubah, dan menggunakan kembali data tanpa harus menulis ulang nilainya secara langsung. Setiap variabel memiliki tipe data yang menentukan jenis nilai apa yang bisa disimpan di dalamnya.
Tipe data dalam Java dibagi menjadi dua kelompok besar:
1.Tipe data primitif
Digunakan untuk menyimpan data sederhana. Contohnya:
1)int untuk bilangan bulat.
2)double untuk bilangan pecahan/desimal.
3)char untuk satu karakter.
4)boolean untuk nilai logika (true/false).
2.Tipe data non-primitif (referensi)
Digunakan untuk data yang lebih kompleks. Contohnya:
1)String untuk menyimpan teks.
2)Array dan objek lain yang dibuat dari class.
#### Langkah Praktikum
1.Buat file baru dengan nama VariabelDemo.java
2.Masukkan kode berikut:
```declarative
package modul_2;

public class VariabelDemo {
    public static void main(String[] args) {
        // Deklarasi dan inisialisasi variabel
        int umur = 20;
        double tinggi = 175.5;
        char grade = 'A';
        boolean lulus = true;
        String nama = "John Doe";

        // Menampilkan nilai variabel
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Grade: " + grade);
        System.out.println("lulus: " + lulus);

        int a = 10;
        int b = 3;
        System.out.println("\n=== Operasi Aritmatika ===");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a + b));

        System.out.println("\n=== Casting Tipe Data ===");
        double nilaiDouble = 9.8;
        int nilaiInt = (int) nilaiDouble;

        System.out.println("Nilai double:" + nilaiDouble);
        System.out.println("Setelah casting ke int:" + nilaiInt);

        // Automatic promation
        byte byteVar = 50;
        short shortVar = 100;
        int hasil = byteVar + shortVar;
        System.out.println("byte + short =" + hasil + " (tipe: int)");
    }
}
```
#### Screenshoot Hasil
![praktikum1](./praktikum1.png)
#### Analisa dan Pembahasan
1.Program VariabelDemo ini berfungsi untuk memperlihatkan penggunaan variabel dan tipe data dasar di Java. Di awal, program membuat beberapa variabel seperti int, double, char, boolean, dan String untuk menyimpan data yang berbeda. Setelah itu nilainya ditampilkan ke layar.
2.kemudian menampilkan variabel menggunakan Sout.
3.operasi Aritmatika :Dengan a = 10 dan b = 3, program menampilkan hasil penjumlahan, pengurangan, perkalian, pembagian, dan modulus.
4.casting, yaitu ngubah tipe data dari double jadi int.
5.automatic promotion, di mana hasil penjumlahan byte dan short otomatis jadi int.
Jadi lewat program ini kita bisa paham dasar variabel, operasi aritmatika, casting, dan promotion di Java dengan cara yang simpel.

### Praktikum 2- Input, Output dan Scanner
#### Dasar Teori
Dalam pemrograman Java, output digunakan untuk menampilkan data atau informasi ke layar, sedangkan input digunakan untuk menerima data dari pengguna. Output biasanya menggunakan perintah:
1.System.out.print() → menampilkan data tanpa pindah baris.
2.System.out.println() → menampilkan data dan langsung pindah ke baris baru.
Scanner digunakan dengan cara membuat objek dari class Scanner.Beberapa method Scanner yang sering dipakai:
nextInt() digunakan untuk input bilangan bulat.
nextDouble() digunakan untuk input bilangan desimal.
nextLine() digunakan untuk input teks (string).
nextBoolean() digunakan untuk input nilai true/false.
#### Langkah Praktikum
langkah 1: Import dan Membuat Scanner
1.Buat file baru dengan nama InputOutputDemo.java
2.Masukkan kode berikut:
```declarative
package modul_2;

import java.util.Scanner;
public class InputOutputDemo {
    public static void main(String[] args) {
        // Membuat objek Scanner
        Scanner input = new Scanner(System.in);

        //Membaca input string
        System.out.print("Masukkan nama Anda: ");
        String nama = input.nextLine();

        //Membaca input integer
        System.out.print("Masukkan umur Anda: ");
        int umur = input.nextInt();

        //Membaca input double
        System.out.print("Masukkan tinggi Anda (cm: ");
        double tinggi = input.nextDouble();

        //Menampilkan output
        System.out.println("\n=== DATA ANDA ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Tinggi: " + tinggi + " cm");

        // Menutup Scanner
        input.close();

    }
}
```
####  Hasil
![praktikum2](./praktikum2.png)
#### Analisa dan Pembahasan
1.Program ini menggunakan Scanner supaya bisa menerima input dari keyboard.
2.User diminta memasukkan nama dengan nextLine().
3.User diminta memasukkan umur dengan nextInt().
4.User diminta memasukkan tinggi badan dengan nextDouble().
5.Setelah semua data dimasukkan, program akan menampilkan kembali hasil input tadi ke layar.
6.Scanner ditutup dengan input.close() supaya program lebih rapi dan aman.


### Praktikum 3 - Struktur Control:Percabangan
#### Dasar Teori
Struktur kontrol percabangan adalah cara program untuk mengambil keputusan berdasarkan kondisi tertentu. Dengan percabangan, alur program tidak berjalan lurus saja, tetapi bisa memilih jalur sesuai kondisi yang ada.
Bentuk-bentuk percabangan di Java antara lain:
1.if digunakan untuk mengecek satu kondisi. Jika kondisi benar, perintah dijalankan, jika salah maka dilewati.
2.if-else dipakai ketika ada dua kemungkinan. Jika kondisi benar jalankan perintah pertama, jika salah jalankan perintah kedua.
3.if-else if-else digunakan ketika ada banyak kondisi yang perlu dicek. Program akan mengevaluasi kondisi dari atas ke bawah dan berhenti pada kondisi yang benar.
4.switch-case dipakai untuk kondisi dengan banyak pilihan tetapi nilai yang dicek berupa data tertentu (seperti angka atau string). Struktur ini lebih rapi dibandingkan if-else yang panjang.
Dengan percabangan, program jadi lebih fleksibel karena bisa menyesuaikan hasil keluaran sesuai kondisi yang diberikan.
#### Langkah Praktikum
Langkah 1:program penentu Grade
1.Buat file dengan nama GradeDemo.java
2.Masukkan kode berikut:
```declarative
package modul_2;
import java.util.Scanner;
public class GradeDemo {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.println("Masukkan nilai (0-100: ");
            int nilai = input.nextInt();

            char Grade;
            String Keterangan;

            //menggunakan if-else if-else
            if (nilai >= 85) {
                Grade = 'A';
                Keterangan = "Excellent";
            } else if (nilai >= 75) {
                Grade = 'B';
                Keterangan = "Good";
            } else if (nilai >= 65) {
                Grade = 'C';
                Keterangan = "Fair";
            } else if (nilai >= 55) {
                Grade = 'D';
                Keterangan = "Poor";
            } else {
                Grade = 'E';
                Keterangan = "Fail";
            }
            System.out.println("Nilai: " + nilai);
            System.out.println("Grade: " + Grade);
            System.out.println("Keterangan: " + Keterangan);

            input.close();



        }
    }
```
#### Screenshoot Hasil
![praktikum3](./praktikum3.png)
#### Analisa dan Pembahasan
1.Program ini menggunakan Scanner untuk menerima input nilai dari user dengan rentang 0–100.
2.Variabel Grade bertipe char untuk menyimpan huruf nilai, dan Keterangan bertipe String untuk menyimpan deskripsi hasil.
3.Struktur if-else if-else dipakai untuk menentukan grade berdasarkan nilai yang dimasukkan.
 1)Nilai 85 ke atas dapat Grade A dengan keterangan "Excellent".
 2)Nilai 75–84 dapat Grade B dengan keterangan "Good".
 3)Nilai 65–74 dapat Grade C dengan keterangan "Fair".
 4)Nilai 55–64 dapat Grade D dengan keterangan "Poor".
 5)Nilai di bawah 55 dapat Grade E dengan keterangan "Fail".
Setelah pengecekan selesai, program akan menampilkan nilai, grade, dan keterangan sesuai input user.
Scanner ditutup dengan input.close() supaya penggunaan resource lebih aman.

Langkah 2:Program menu dengan switch
1.Buat file dengan nama MenuDemo.java
2.Masukkan kode berikut:
```declarative
package modul_2;
import java.util.Scanner;
public class MenuDemo {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.println("=== MENU PILIHAN ===");
            System.out.println("1. Hitung Luas Persegi");
            System.out.println("2. Hitung Luas Lingkaran");
            System.out.println("3. Hitung Luas Segitiga");
            System.out.println("4. Keluar");

            System.out.print("Pilih menu (1-4): ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi persegi: ");
                    double sisi = input.nextDouble();
                    double luasPersegi = sisi * sisi;
                    System.out.println("Luas persegi: " + luasPersegi);
                    break;

                case 2:
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    double jariJari = input.nextDouble();
                    double luasLingkaran = Math.PI * jariJari * jariJari;
                    System.out.println("Luas lingkaran: " + luasLingkaran);
                    break;

                case 3:
                    System.out.print("Masukkan alas segitiga: ");
                    double alas = input.nextDouble();
                    System.out.print("Masukkan tinggi segitiga: ");
                    double tinggi = input.nextDouble();
                    double luasSegitiga = 0.5 * alas * tinggi;
                    System.out.println("Luas segitiga: " + luasSegitiga);
                    break;

                case 4:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            input.close();
        }
}
```
#### Screenshot Hasil
![praktikum4](./praktikum4.png)
#### Analisa dan Pembahasan
1.Program menampilkan menu interaktif dengan 4 pilihan: menghitung luas persegi, lingkaran, segitiga, atau keluar.
2.Input pilihan dibaca menggunakan Scanner, lalu disimpan dalam variabel pilihan.
3.Struktur switch-case digunakan untuk menjalankan perintah sesuai menu yang dipilih:
1)Case 1 untuk menghitung luas persegi dengan rumus sisi × sisi.
2)Case 2 untuk menghitung luas lingkaran dengan rumus π × r².
3)Case 3 untuk menghitung luas segitiga dengan rumus ½ × alas × tinggi.
4)Case 4 → keluar dari program dengan pesan “Terima kasih!”.
5)Default → menampilkan pesan “Pilihan tidak valid!” jika input salah.
4.Program memanfaatkan Scanner untuk membaca data tambahan (sisi, jari-jari, alas, tinggi) sesuai kebutuhan perhitungan.
5.Scanner ditutup dengan input.close() agar penggunaan resource lebih aman.
6.Secara keseluruhan, program ini membuktikan bahwa switch-case bisa membuat menu pilihan lebih terstruktur dan mudah dipahami dibandingkan if-else yang panjang.

Langkah 3:Program Nested If
1.Buat file dengan nama NestedIfDemo.java
2.Masukkan kode berikut:
```declarative
package modul_2;


import java.util.Scanner;

    public class NestedIfDemo {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();

            if (umur >= 0) {
                if (umur < 2) {
                    System.out.println("Kategori: Bayi");
                } else if (umur <= 5) {
                    System.out.println("Kategori: Balita");
                } else if (umur <= 12) {
                    System.out.println("Kategori: Anak-anak");
                } else if (umur <= 19) {
                    System.out.println("Kategori: Remaja");
                } else if (umur <= 59) {
                    System.out.println("Kategori: Dewasa");
                } else {
                    System.out.println("Kategori: Lansia");
                }
            } else {
                System.out.println("Umur tidak valid!");
            }

            input.close();
        }
    }
```
#### Screenshot Hasil
![praktimum5](./praktimum5.png)
#### Analisa dan Pembahasan
1.Program ini menggunakan Scanner untuk membaca input berupa umur dari user.
2.Struktur percabangan yang dipakai adalah nested if (if bersarang), yaitu if di dalam if. Tujuannya agar program bisa mengecek kondisi lebih detail.
3.Pertama, program akan mengecek apakah umur bernilai positif atau nol. Jika umur bernilai negatif, maka akan ditampilkan pesan “Umur tidak valid!”.
4.Jika umur valid, maka program akan mengelompokkan umur tersebut ke dalam beberapa kategori:
Umur < 2 digunakan untuk kategori Bayi
Umur 2–5 digunakan untuk kategori Balita
Umur 6–12 digunakan untuk kategori Anak-anak
Umur 13–19 digunakan untuk kategori Remaja
Umur 20–59 digunakan untuk kategori Dewasa
Umur ≥ 60 digunakan untuk kategori Lansia
5.Dengan struktur nested if, program bisa membedakan kategori umur secara lebih spesifik dan berurutan.
6.Scanner ditutup dengan input.close() untuk menjaga keamanan resource.

### Praktikum 3 - Struktur Control:Perulangam
#### Dasar Teori
Struktur kontrol perulangan adalah cara dalam pemrograman untuk menjalankan perintah secara berulang selama kondisi tertentu terpenuhi. Dengan perulangan, program jadi lebih efisien dan tidak perlu menulis kode yang sama berulang-ulang.
Jenis-jenis perulangan di Java:
1.for digunakan untuk perulangan dengan jumlah yang sudah jelas sejak awal.
2.while digunakan untuk perulangan yang berjalan selama kondisi bernilai benar, jumlahnya belum tentu pasti.
3.do-while digunakan untuk perulangan yang mirip dengan while, tetapi perintahnya dijalankan minimal satu kali sebelum kondisi dicek.
#### Langkah Praktikum
Langkah 1:Perulangan For
1.Buat file dengan nama ForLoopDemo.java
2.Masukkan kode berikut:
```declarative
package modul_2;

public class ForLoopDemo {
    public static void main(String[] args) {
        // Contoh 1: Menampilkan angka 1-10
        System.out.println("=== Angka 1-10 ===");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Contoh 2: Menampilkan angka genap
        System.out.println("\n=== Angka Genap 2-20 ===");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Contoh 3: Countdown
        System.out.println("\n=== Countdown ===");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("Start!");

        // Contoh 4: Tabel perkalian
        System.out.println("\n=== Tabel Perkalian 5 ===");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
    }
}
```
#### Screenshot Hasil
![praktikum6](./praktikum6.png)
#### Analisa dan Pembahasan
1.Program ini berisi beberapa contoh penggunaan perulangan for dalam Java. Tujuannya adalah menunjukkan bagaimana perulangan bisa dipakai untuk berbagai kebutuhan yang berbeda.
1)Angka 1–1yu7 60
Program menampilkan deret angka dari 1 sampai 10.
Variabel i dimulai dari 1, bertambah terus hingga mencapai 10.
Hasilnya berupa urutan angka sederhana.
2)Angka Genap 2–20
Perulangan dimulai dari i = 2 dan bertambah 2 setiap kali.
Dengan cara ini, yang muncul hanya angka genap.
Hasil akhirnya adalah deret bilangan genap dari 2 sampai 20.
3)Countdown
Program menghitung mundur dari 10 ke 1.
Nilai i berkurang satu per iterasi.
Setelah selesai, ditampilkan teks “Start!” untuk menandai akhir countdown.
4)Tabel Perkalian 5
Perulangan berjalan dari 1 sampai 10.
Di setiap iterasi, program menghitung hasil perkalian 5 x i.
Hasilnya adalah tabel perkalian sederhana angka 5.

Langkah 2:Perulangan While dan Do-While
1.Buat file denegan nama WhileLoopDemo.java
2.masukkan kode berikut:
```declarative
package modul_2;
import java.util.Scanner;
    public class WhileLoopDemo {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            // Contoh While Loop
            System.out.println("== While Loop - Tebak Angka ==");
            int angkaRahasia = 7;
            int tebakan = 0;

            while (tebakan != angkaRahasia) {
                System.out.print("Tebak angka (1-10): ");
                tebakan = input.nextInt();

                if (tebakan < angkaRahasia) {
                    System.out.println("Terlalu kecil!");
                } else if (tebakan > angkaRahasia) {
                    System.out.println("Terlalu besar!");
                } else {
                    System.out.println("Benar! Angka rahasianya adalah " + angkaRahasia);
                }
            }

            // Contoh Do-While Loop
            System.out.println("\n== Do-While Loop - Menu ==");
            int pilihan;

            do {
                System.out.println("\n1. Tampilkan pesan");
                System.out.println("2. Hitung faktorial");
                System.out.println("3. Keluar");
                System.out.print("Pilih menu: ");
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.println("Hello, World!");
                        break;
                    case 2:
                        System.out.print("Masukkan angka: ");
                        int n = input.nextInt();
                        long faktorial = 1;
                        for (int i = 1; i <= n; i++) {
                            faktorial *= i;
                        }
                        System.out.println("Faktorial " + n + " = " + faktorial);
                        break;
                    case 3:
                        System.out.println("Terima kasih!");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } while (pilihan != 3);

            input.close();
        }
    }
```
#### Screenshot Hasil
![praktikum7](./praktikum7.png)
#### Analisa dan Pembahasan
Program ini berisi dua contoh penggunaan perulangan, yaitu while loop dan do-while loop. Keduanya digunakan untuk kasus berbeda agar lebih mudah dipahami.
1.While Loop – Tebak Angka
Program menyimpan angka rahasia, yaitu 7.
User diminta menebak angka antara 1–10.
Selama tebakan tidak sama dengan angka rahasia, perulangan akan terus berjalan.
Jika tebakan lebih kecil, program memberi pesan “Terlalu kecil!”, jika lebih besar akan muncul pesan “Terlalu besar!”.
Perulangan berhenti hanya jika tebakan benar, lalu program menampilkan pesan “Benar!”.
2.Do-While Loop – Menu
Program menampilkan menu dengan tiga pilihan: menampilkan pesan, menghitung faktorial, atau keluar.
Perulangan do-while dipakai supaya menu selalu muncul setidaknya sekali.
Jika user memilih 1, program menampilkan pesan “Hello, World!”.
Jika memilih 2, program meminta angka lalu menghitung faktorialnya menggunakan perulangan for.
Jika memilih 3, program menampilkan pesan “Terima kasih!” lalu keluar dari perulangan.
Pilihan selain 1–3 dianggap tidak valid dan akan memunculkan pesan error.

Langkah 3:Nested Loop(Perulangan bersama)
1.Buat file denegan nama NestedLoopDemo.java
2.masukkan kode berikut:
```declarative
package modul_2;

public class NestedLoopDemo {

        public static void main(String[] args) {
            // Contoh 1: Pola Bintang
            System.out.println("=== Pola Bintang Segitiga ===");
            for (int i = 1; i <= 5; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }

            // Contoh 2: Tabel Perkalian
            System.out.println("\n=== Tabel Perkalian 1-5 ===");
            for (int i = 1; i <= 5; i++) {
                for (int j = 1; j <= 5; j++) {
                    System.out.printf("%3d ", (i * j));
                }
                System.out.println();
            }

            // Contoh 3: Pola Angka
            System.out.println("\n=== Pola Angka ===");
            for (int i = 1; i <= 4; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }
    }
```
#### Screenshot Hasil
![praktikum8](./praktikum8.png)
#### Analisa dan Pembahasan
Program ini dipakai buat nunjukin cara kerja nested loop (perulangan bersarang), yaitu perulangan di dalam perulangan lain.
1.Pola Bintang Segitiga
Program bikin bintang dalam bentuk segitiga.
Baris pertama ada 1 bintang, baris kedua 2 bintang, terus naik sampai 5 baris.
Nested loop dipakai supaya tiap baris nambah bintangnya.
2.Tabel Perkalian 1–5
Program bikin tabel perkalian sederhana.
Baris pertama hasil kali angka 1, baris kedua hasil kali angka 2, sampai baris kelima.
Jadi terbentuk tabel 5x5 yang isinya hasil kali baris × kolom.
3.Pola Angka
Program bikin segitiga tapi isinya angka.
Baris pertama cuma angka 1, baris kedua 1 2, baris ketiga 1 2 3, dan seterusnya.
Angkanya nambah sesuai baris ke berapa.
---

## 3. Kesimpulan

Dari rangkaian praktikum di atas, bisa disimpulkan bahwa dasar-dasar pemrograman Java terdiri dari beberapa konsep penting yang saling berhubungan. Pertama, variabel dan tipe data digunakan untuk menyimpan informasi dengan format tertentu, misalnya angka, teks, atau nilai logika. Kedua, input-output menjadi cara program berinteraksi dengan pengguna, di mana data bisa dimasukkan lewat keyboard dan ditampilkan kembali ke layar.
Selanjutnya, struktur kontrol percabangan (if-else dan switch) berfungsi untuk mengambil keputusan berdasarkan kondisi tertentu, sehingga program dapat berjalan lebih fleksibel. Lalu, struktur kontrol perulangan (for, while, do-while) memudahkan proses yang harus dilakukan berulang kali tanpa menulis kode yang sama berulang. Pada nested loop, perulangan bersarang dipakai untuk membuat pola yang lebih kompleks seperti tabel atau segitiga angka.
Secara keseluruhan, praktikum ini membantu mahasiswa memahami pondasi logika pemrograman. Dengan menguasai variabel, input-output, percabangan, dan perulangan, mahasiswa jadi lebih siap membangun program yang terstruktur, interaktif, dan efisien.
---

## 5. Referensi
1.Java™ Tutorials — Oracle
https://docs.oracle.com/javase/tutorial/
2.W3Schools – Java Tutorial
https://www.w3schools.com/java/

---
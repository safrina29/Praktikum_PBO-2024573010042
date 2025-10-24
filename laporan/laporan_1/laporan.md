# Laporan Modul 1: Perkenalan Java dan Ekosistemnya
**Mata Kuliah:** Praktikum Pemrograman Berorientasi Objek   
**Nama:** [Safrina]  
**NIM:** [2024573010042]  
**Kelas:** [TI 2A]

---

## Abstrak
Laporan ini membahas dasar-dasar bahasa pemrograman Java serta ekosistem yang mendukungnya. Materi dimulai dari pengenalan Java sebagai bahasa pemrograman berorientasi objek yang bersifat multiplatform, hingga penjelasan tentang ekosistem Java seperti Java Development Kit (JDK), Java Runtime Environment (JRE), dan Integrated Development Environment (IDE) yang umum digunakan. Selain itu, laporan juga menyinggung peran pustaka, framework, serta komunitas Java yang sangat luas dalam mendukung pengembangan aplikasi modern, baik di desktop, web, maupun mobile.
Tujuan Laporan
Tujuan penyusunan laporan ini adalah untuk memberikan pemahaman awal mengenai Java dan ekosistem yang melingkupinya, sehingga pembaca dapat:
1.Mengenali karakteristik utama bahasa Java.
2.Memahami peran komponen utama seperti JDK, JRE, dan JVM.
3.Mengetahui perangkat pendukung yang biasa digunakan dalam pengembangan aplikasi berbasis Java.
4.Menyadari luasnya ekosistem Java yang dapat dimanfaatkan dalam berbagai bidang pengembangan perangkat lunak.

---

## 1. Pendahuluan
Java merupakan salah satu bahasa pemrograman modern yang hingga saat ini masih menjadi pilihan utama dalam dunia pengembangan perangkat lunak. Diperkenalkan pertama kali oleh Sun Microsystems pada tahun 1995, Java hadir dengan filosofi Write Once, Run Anywhere (WORA) yang memungkinkan aplikasi dijalankan di berbagai sistem operasi tanpa harus mengubah kode program. Keunggulan utama ini lahir dari keberadaan Java Virtual Machine (JVM) yang menjadi perantara antara program dan sistem operasi.

Sebagai bahasa yang berbasis object-oriented programming (OOP), Java mendukung prinsip modularitas, pewarisan, dan polimorfisme, sehingga memudahkan programmer dalam menulis kode yang terstruktur, mudah dipelihara, dan dapat digunakan kembali. Tidak hanya itu, ekosistem Java juga sangat luas: mulai dari pustaka standar yang kaya fitur, kerangka kerja (framework) yang beragam, hingga dukungan komunitas global yang aktif. Semua faktor ini menjadikan Java relevan digunakan baik dalam pengembangan aplikasi desktop, web, hingga mobile.
Perangkat yang Dibutuhkan untuk Pemrograman Java:

1.Java Development Kit (JDK)
JDK adalah paket utama untuk mengembangkan aplikasi Java. Di dalamnya terdapat compiler, runtime environment, dokumentasi, hingga utilitas untuk debugging. JDK memungkinkan programmer menulis, mengompilasi, dan menguji kode Java hingga siap digunakan.

2.Runtime Environment (JRE)
Berbeda dengan JDK, JRE difokuskan untuk menjalankan aplikasi. Komponen ini berisi JVM beserta library inti yang diperlukan agar program Java dapat dieksekusi. Umumnya JRE digunakan di sisi pengguna yang tidak melakukan pengembangan aplikasi.

3.Java Virtual Machine (JVM)
JVM merupakan mesin virtual yang mengeksekusi bytecode Java. Peran utamanya adalah menjadi lapisan abstraksi antara aplikasi dengan sistem operasi. Selain menjalankan program, JVM juga menangani pengelolaan memori melalui garbage collector serta mengoptimalkan kinerja dengan Just-In-Time (JIT) compiler.

4.Integrated Development Environment (IDE)
IDE seperti IntelliJ IDEA, Eclipse, atau NetBeans berfungsi sebagai alat bantu utama dalam menulis dan mengelola proyek Java. Tidak hanya sekadar editor teks, IDE menyediakan fitur otomatisasi seperti code completion, deteksi error, debugging, hingga integrasi dengan sistem versi kontrol. Kehadiran IDE sangat membantu meningkatkan produktivitas dan mempermudah pengelolaan aplikasi yang kompleks.

---

## 2. Proses instalasi Java
### Praktikum 1: Instalasi JDK 21 (Amazon Correto)
## Langkah 1: Akses Website Amazon Corretto

1.Buka browser web (Chrome, Firefox, atau Edge)

2.Navigasikan ke alamat: https://aws.amazon.com/corretto/

3.Klik tombol "Download Amazon Corretto" yang terletak di bagian tengah halaman

4.Anda akan diarahkan ke halaman download yang menampilkan berbagai versi yang tersedia

## Langkah 2: Pilih Versi JDK yang Tepat

1.Pada halaman download, pilih Amazon Corretto 17 atau Amazon Corretto 21 (keduanya adalah Long Term Support version)


2.Untuk pembelajaran pemula, Corretto 17 sangat direkomendasikan karena stabilitas dan compatibility yang baik

3.Pastikan Anda memilih versi yang sesuai dengan arsitektur sistem operasi:

    1)Windows x64: Untuk Windows 64-bit (paling umum)
    2)Windows x86: Untuk Windows 32-bit (jarang digunakan)
    3)macOS x64: Untuk Mac dengan processor Intel
    4)macOS aarch64: Untuk Mac dengan Apple Silicon (M1/M2)
    5)Linux x64: Untuk distribusi Linux 64-bit

## Langkah 3: Download Installer

1.Klik pada link download yang sesuai dengan sistem operasi Anda

2.Pilih format installer:

    1)Windows: File dengan ekstensi .msi (Microsoft Installer)
    2)macOS: File dengan ekstensi .pkg (Package Installer)
    3)Linux: File dengan ekstensi .deb (untuk Ubuntu/Debian) atau .rpm (untuk RedHat/CentOS)

3.Tunggu proses download selesai (ukuran file sekitar 200-300 MB)
4.Pastikan lokasi download mudah diakses (biasanya folder Downloads)

## Langkah 4: Instalasi di Windows

1.Buka File Explorer dan navigasikan ke folder Downloads

2.Double-click file installer Amazon Corretto (contoh: amazon-corretto-17-x64-windows-jdk.msi)

3.ika muncul dialog "User Account Control", klik "Yes" untuk memberikan permission

4.Pada welcome screen installer, klik "Next"

5.Baca dan setujui License Agreement dengan mencentang "I accept the terms in the License Agreement", kemudian klik "Next"

6.Pada halaman "Custom Setup", biarkan semua komponen tercentang (default installation), klik "Next"

7.Catat dengan teliti installation path yang ditampilkan (biasanya: C:\Program Files\Amazon Corretto\jdk17.x.x_xx\)

8.Klik "Install" untuk memulai proses instalasi

9.Tunggu proses instalasi selesai (biasanya 2-5 menit)

10.Klik "Finish" untuk menyelesaikan instalasi

## Langkah 5: Instalasi di macOS

1.Buka Finder dan navigasikan ke folder Downloads

2.Double-click file installer Amazon Corretto (contoh: amazon-corretto-17-macos-x64.pkg)

3.Pada introduction screen, klik "Continue"

4.Baca License Agreement dan klik "Continue", kemudian "Agree"

5.Pilih destination disk (biasanya Macintosh HD) dan klik "Continue"

6.Klik "Install" dan masukkan password administrator ketika diminta

7.Tunggu proses instalasi selesai

8.Klik "Close" untuk menyelesaikan instalasi 

9.JDK akan terinstall di: /Library/Java/JavaVirtualMachines/amazon-corretto-17.jdk/

## Langkah 6: Instalasi di Linux (Ubuntu/Debian)

1.Buka Terminal dengan menekan Ctrl+Alt+T

2.Navigasikan ke folder Downloads: cd ~/Downloads

3.Install paket .deb dengan command: sudo dpkg -i amazon-corretto-17-x64-linux-jdk.deb

4.Jika ada dependency issues, jalankan: sudo apt-get install -f

5.Verifikasi instalasi dengan: dpkg -l | grep corretto

## Langkah 7: Verifikasi Instalasi

1.Windows: Buka Command Prompt dengan menekan Win+R, ketik cmd, tekan Enter

2.macOS: Buka Terminal dari Applications > Utilities > Terminal

3.Linux: Buka Terminal dengan Ctrl+Alt+T

4.Ketik command berikut dan tekan Enter:
```declarative
    java -version
```
5.Output yang diharapkan akan menampilkan informasi seperti:
```declarative
openjdk version "17.0.x" 2023-xx-xx LTS
OpenJDK Runtime Environment Corretto-17.0.x.x (build 17.0.x+xx-LTS)
OpenJDK 64-Bit Server VM Corretto-17.0.x.x (build 17.0.x+xx-LTS, mixed mode, sharing)
```
6.Selanjutnya, verifikasi compiler dengan mengetik:
```declarative
    javac -version
```
7.Output yang diharapkan:
```declarative
    javac 17.0.x
```

## Langkah 8: Setup Environment Variables (Khusus Windows)

1.Klik kanan pada "This PC" di desktop atau File Explorer, pilih "Properties"

2.Klik "Advanced system settings" di panel kiri

3.Pada dialog System Properties, klik "Environment Variables…"

4.Di bagian "System variables", klik "New…"

5.Masukkan:
   
     Variable name: JAVA_HOME
    Variable value: C:\Program Files\Amazon Corretto\jdk17.0.x_xx 
    (sesuaikan dengan versi yang terinstall)

6.Klik "OK"

7.Cari variable "Path" di System variables, klik "Edit…"

8.Klik "New" dan tambahkan: %JAVA_HOME%\bin

9.Klik "OK" pada semua dialog yang terbuka

10.Restart Command Prompt untuk menerapkan perubahan

### Praktikum 2: Instalasi Intellj Idea CE
## Langkah 1: Mengakses Website JetBrains

1.Buka browser web dan navigasikan ke: https://www.jetbrains.com/idea/

2.Pada halaman utama, Anda akan melihat dua pilihan: Ultimate (berbayar) dan Community (gratis)

3.Klik tombol "Download" di bawah "Community Edition"

4.Anda akan diarahkan ke halaman download yang otomatis mendeteksi sistem operasi Anda

## Langkah 2: Download IntelliJ IDEA


1.Pastikan tab "Community" dipilih (bukan Ultimate)

2.Sistem akan otomatis mendeteksi OS Anda dan menampilkan download button yang sesuai

3.Klik "Download" untuk memulai download

4.Ukuran file sekitar 700MB-1GB, pastikan koneksi internet stabil 5.File installer akan tersimpan di folder Downloads dengan nama seperti:

    1)Windows: ideaIC-2023.x.x.exe
    2)macOS: ideaIC-2023.x.x.dmg
    3)Linux: ideaIC-2023.x.x.tar.gz

## Langkah 3: Instalasi di Windows

1.Navigasikan ke folder Downloads dan double-click file ideaIC-2023.x.x.exe

2.Jika Windows menampilkan security warning, klik "Yes" atau "Run anyway"

3.Pada welcome screen, klik "Next"

4.Pilih installation directory (default: C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2023.x.x)

5.Klik "Next" untuk melanjutkan

6.Pada Installation Options, centang opsi berikut:

    1)✅ "64-bit launcher" (untuk sistem 64-bit)
    2)✅ "Add launchers dir to the PATH"
    3)✅ "Add 'Open Folder as Project'"
    4)✅ ".java" - Associate .java files
    5)✅ "Download and install JetBrains Runtime"

7.Klik "Next"

8.Pada Start Menu Folder, biarkan default dan klik "Install"

9.Tunggu proses instalasi selesai (5-10 menit)

10.Centang "Run IntelliJ IDEA Community Edition" dan klik "Finish"

## Langkah 4: Instalasi di macOS

1.Buka file ideaIC-2023.x.x.dmg yang telah didownload

2.Drag icon IntelliJ IDEA CE ke folder Applications

3.Tunggu proses copy selesai

4.Buka Applications folder dan double-click IntelliJ IDEA CE

5.Jika muncul security warning, klik "Open"

6.Jika diminta, masukkan password administrator

## Langkah 5: Instalasi di Linux

1.Buka Terminal dan navigasikan ke Downloads: cd ~/Downloads

2.Extract file tar.gz: tar -xzf ideaIC-2023.x.x.tar.gz

3.Pindahkan ke direktori opt: sudo mv idea-IC-* /opt/idea-ic

4.Buat symbolic link: sudo ln -s /opt/idea-ic/bin/idea.sh /usr/local/bin/idea

5.Jalankan IntelliJ IDEA: idea

## Langkah 6: First Time Setup IntelliJ IDEA

1.Saat pertama kali membuka IntelliJ IDEA, Anda akan melihat "Welcome to IntelliJ IDEA"

2.Pada dialog "Import IntelliJ IDEA Settings", pilih "Do not import settings"

3.Klik "OK"

4.Pilih UI Theme:

    1)"Light" untuk tema terang (cocok untuk lingkungan terang)
    2)"Darcula" untuk tema gelap (cocok untuk mata yang sensitif)

5.Klik "Next"

6.Pada "Default plugins", biarkan semua plugin default tercentang

7.Klik "Next"

8.Pada "Featured plugins", Anda bisa skip dulu dengan klik "Start using IntelliJ IDEA"

## Langkah 7: Verifikasi Konfigurasi JDK di IntelliJ IDEA

1.Pada Welcome screen IntelliJ IDEA, klik "New Project"

2.Di panel kiri, pilih "Java"

3.Pastikan "Project SDK" menampilkan Amazon Corretto yang telah diinstall

4.Jika belum muncul, klik "Add SDK" → "JDK"

5.Navigate ke folder instalasi Amazon Corretto:

    1)Windows: C:\Program Files\Amazon Corretto\jdk17.0.x_xx
    2)macOS: /Library/Java/JavaVirtualMachines/amazon-corretto-17.jdk/Contents/Home
    3)Linux: /usr/lib/jvm/java-17-amazon-corretto

6.Klik "OK" untuk menambahkan JDK

7.Klik "Cancel" untuk keluar dari dialog New Project

## Langkah 8: Konfigurasi Tambahan (Opsional namun Disarankan)

1.Pada Welcome screen, klik ⚙️ (gear icon) dan pilih "Settings"

2.Navigasikan ke "Editor" → "General" → "Auto Import"

3.Centang "Add unambiguous imports on the fly"

4.Centang "Optimize imports on the fly"

5.Navigasikan ke "Editor" → "Code Style" → "Java"

6.Pastikan "Tab size" dan "Indent" diset ke 4

7.Klik "Apply" dan "OK"

---

## 3. Laporan proses pembuatan program hello world dengan java
### Praktikum 1: Persiapan Repository Projek
1.Install git jika belum ada (https://git-scm.com/)

2.Buatkan akun github (jika belum ada). https://github.com/

3.Buat Repository di GitHub

    1)Nama repo: praktikum-pbo-<nim_anda>
    2)Checklist Add README.md

4.Siapkan Direktori Lokal

    1)Pilih folder untuk menyimpan project
    2)Buka Git Bash → masuk dengan:
            cd <nama-direktori>
5.Clone Repository

    1)Copy URL repo dari GitHub
    Jalankan:
            git clone <url-repo>

6.Buka di IntelliJ IDEA

    1)Open → pilih folder repo yang sudah di-clone

7.Buatkan file dan folder baru dengan struktur berikut di dalam repo yang sudah anda clone dengan ketentuan berikut:
```
praktikum-pbo/
├── .gitignore
├── README.md                  ← Biarkan kosong untuk sementara
├── laporan/
├── laporan1/          
├── laporan.md         ← Contoh laporan (format Markdown)
│       └── gambar/
│           └── gambar.png     ← Contoh gambar yang di masukkan ke dalam laporan
├── projects/                   ← placeholder untuk ujicoba praktikum
Buat Struktur Folder dan File
```

### Praktikum 2: Hello World Java

1.Buat sebuah project baru di intelij dengan memilih file -> new -> project

2.Pastikan teknology, lokasi penyimpanan sesuai. Contoh:

![amazon].[./amazon.png]

3.Hilangkan checklist pada tulisan Create Git repository

4.Buat sebuah java class baru dan beri nama Main dengan klik kanan pada folder src pilih new -> Java Class

Tuliskan kode berikut:
```
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```
5.Jalankan programnya dan cek hasil nya.
![run].[./run.png]

6.hasilnya:
![hasil].[./hasil.png]

---

## 4. Referensi
1.Modul Dosen (Muhammad Reza Zulman)
https://hackmd.io/@mohdrzu/ByrYifVFeg

2.W3Schools — Java Tutorial —
https://www.w3schools.com/java/

---

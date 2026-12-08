# AppGoFood — Aplikasi Pemesanan Makanan (Java Swing)

Aplikasi desktop simulasi pemesanan makanan berbasis **Java Swing GUI** yang dibuat menggunakan **Apache NetBeans IDE (GUI Builder / Drag & Drop)** dengan tema **Nimbus** untuk mata kuliah **Workshop Pemrograman Lanjut**.

> **Catatan:** Seluruh fitur pembayaran (QRIS & GoPay Mini), saldo, dan *top up* pada aplikasi ini adalah **simulasi untuk tugas/demo** dan tidak terhubung ke server atau akun pembayaran sungguhan.

## Alur & Fitur Aplikasi
1. **Login User (`FrameLogin`)**: Validasi akun pengguna menggunakan data Array (`user/user123`, `mahasiswa/12345`).
2. **Pilih Restoran & Riwayat (`FrameUtama` & `FrameRiwayat`)**:
   - Menampilkan daftar 7 outlet beserta deskripsi singkat secara dinamis dan tombol **Logout**.
   - Menu **Pesanan Saya > Riwayat Pesanan** (`FrameRiwayat`) untuk melihat catatan waktu, restoran, alamat, metode bayar, total, rincian menu, dan status pesanan.
3. **Form Pemesanan & Keranjang (`FramePesan`)**:
   - Menampilkan menu makanan, minuman, opsi gratis (bumbu & sambal), varian adonan, serta *topping* berbayar sesuai outlet yang dipilih.
   - Validasi jumlah pesanan (`1–100`) menggunakan *Exception Handling* (`try-catch`) serta input **Alamat Pengiriman**.
   - Keranjang tampil langsung di halaman pemesanan (`JTextArea` font `Monospaced`) dengan fitur **Lihat Keranjang**, **Hapus Item**, dan **Kosongkan Keranjang**.
4. **Rincian, Pembayaran, & Konfirmasi (`FrameStruk` & `PanelQRDemo`)**:
   - Menampilkan rincian item, alamat tujuan, ongkos kirim (`Rp5.000`), dan total bayar.
   - **Metode Pembayaran**:
     - **QRIS**: Menampilkan QR demo (`PanelQRDemo` & `qris-demo.png`) yang dapat dipindai untuk membaca teks demo *(bukan QRIS merchant aktif)*.
     - **GoPay Mini**: Saldo awal simulasi `Rp100.000`, dilengkapi menu **Lihat Saldo** dan **Top Up** (`Rp50.000`, `Rp100.000`, `Rp150.000`, `Rp200.000`, `Rp250.000`, `Rp300.000`). Saldo otomatis bertambah saat *top up* dan berkurang saat pembayaran berhasil.
     - **Transfer Bank (VA)** & **COD (Bayar di Tempat)**.
   - **Timer Konfirmasi (`00:30`)**: Hitung mundur digital 30 detik (*Lanjut Pesan* atau *Batalkan Pesanan*). Jika waktu habis atau dibatalkan, pesanan tidak diproses.
5. **Pelacakan Driver (`FrameDriver`)**:
   - Menampilkan data driver acak (nama, rating, kendaraan & plat nomor, jarak, dan estimasi).
   - Simulasi timer hitung mundur **1 menit (`01:00` → `00:00`)** dengan pembaruan status pengantaran otomatis hingga notifikasi **Pesanan Tiba**.

## Daftar Outlet / Restoran
1. **Geprek Maszeh** — Paket ayam geprek dengan pilihan bumbu & sambal gratis serta minuman ukuran jumbo.
2. **Mie Nusantara** — Aneka mie ayam (original, bakso, jamur) dan minuman teh/jeruk.
3. **Ayam Malay** — Ayam bumbu khas Malay (ayam saja / plus nasi) dengan pilihan sambal gratis.
4. **Cibus** — Aneka geprek kekinian dan oseng (daging sapi, paru, ayam, tongkol, cumi).
5. **Ayam Geprek Gokil** — Menu geprek dengan 5 pilihan sambal gratis, *topping* berbayar, dan minuman.
6. **Martabak Nganenin** — 12 pilihan menu martabak manis dengan 5 varian adonan dan 6 *topping* berbayar.
7. **Nasi Goreng Jawa** — Aneka nasi/mie goreng/mawut khas Jawa dengan tambahan telur/tetelan dan es degan.

## Flowchart Program
```mermaid
flowchart TD
    Start(["Mulai (AppGoFood.main)"]) --> Login["FrameLogin: Input Username & Password"]
    Login --> CekLogin{"Cek Akun"}
    CekLogin -->|"Salah / Kosong"| Login
    CekLogin -->|"Valid"| Utama["FrameUtama: Pilih Restoran / Riwayat Pesanan"]
    Utama -->|"Logout"| Login
    Utama -->|"Riwayat"| Riwayat["FrameRiwayat: Lihat Daftar Transaksi"]
    Utama -->|"Buka Menu"| Pesan["FramePesan: Pilih Menu, Kelola Keranjang, & Alamat"]
    Pesan -->|"Kembali"| Utama
    Pesan -->|"Checkout"| Struk["FrameStruk: Rincian, QRIS / GoPay Mini / Bank / COD"]
    Struk -->|"Kembali"| Pesan
    Struk -->|"Konfirmasi Pembayaran"| Timer30["Hitung Mundur Digital 00:30"]
    Timer30 -->|"Batal / Waktu Habis"| Struk
    Timer30 -->|"Lanjut Pesan"| Driver["FrameDriver: Info Driver & Timer 1 Menit"]
    Driver -->|"Timer 00:00 (Tiba)"| Utama
```

## Penyimpanan Data Lokal
Saldo GoPay Mini dan riwayat pesanan dikelola oleh `AppData.java` dan disimpan secara lokal pada komputer pengguna (tanpa server):
- **Windows**: `C:\Users\<nama-user>\.gofood-mini`
- **Linux / macOS**: `~/.gofood-mini`

## Struktur Proyek
```text
AppGoFood/
├── build.xml
├── manifest.mf
├── README.md
└── src/
    ├── appgofood/
    │   ├── AppData.java             # Pengelola data lokal saldo GoPay Mini & riwayat
    │   └── AppGoFood.java           # Entry point aplikasi (Look & Feel Nimbus)
    ├── model/
    │   ├── DataRestoran.java        # Penyedia data 7 restoran berbasis Array
    │   ├── IHitungHarga.java        # Interface perhitungan subtotal & ringkasan
    │   ├── ItemPesanan.java         # Implementasi IHitungHarga untuk item keranjang
    │   ├── Makanan.java             # Subclass MenuItem
    │   ├── MenuItem.java            # Superclass item menu (Encapsulation & Overloading)
    │   ├── Minuman.java             # Subclass MenuItem
    │   ├── Restoran.java            # Model data outlet & array menunya
    │   └── Topping.java             # Subclass MenuItem (varian adonan & topping)
    └── view/
        ├── FrameLogin.java          # Frame 1: Login User
        ├── FrameUtama.java          # Frame 2: Pilih Restoran & Menu Riwayat
        ├── FrameRiwayat.java        # Frame Riwayat Pesanan
        ├── FramePesan.java          # Frame 3: Pemesanan, Keranjang, & Alamat
        ├── FrameStruk.java          # Frame 4: Rincian Bayar, GoPay/QRIS, & Timer 00:30
        ├── FrameDriver.java         # Frame 5: Pelacakan Driver & Timer 1 Menit
        ├── PanelQRDemo.java         # Panel penampil QRIS demo
        └── resources/
            └── qris-demo.png        # Aset gambar QRIS demo
```

## Cara Membuka & Menjalankan di NetBeans
1. *Clone* repository ini atau klik **Code → Download ZIP** lalu ekstrak:
   ```bash
   git clone git@github.com:vynxprb/AppGoFood.git
   ```
2. Buka **Apache NetBeans IDE** → **File → Open Project...** → pilih folder `AppGoFood`.
3. Pastikan **JDK 17** atau lebih baru terpilih di **Project Properties → Libraries**.
4. Klik **Clean and Build**, lalu **Run (`F6`)** dan login dengan **`user`** / **`user123`**.

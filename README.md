# AppGoFood — Sistem Pemesanan Makanan (Java Swing)

Aplikasi desktop pemesanan makanan berbasis **Java Swing GUI** yang dibuat menggunakan **Apache NetBeans IDE (GUI Builder / Drag & Drop)** untuk memenuhi tugas mata kuliah **Workshop Pemrograman Lanjut**.

## Fitur Utama
- **Pilih Restoran (`FrameUtama`)**: Menampilkan daftar 7 outlet beserta deskripsi singkat secara dinamis.
- **Form Pemesanan Dinamis (`FramePesan`)**:
  - Menu makanan, minuman, opsi gratis (bumbu & sambal), varian adonan, serta *topping* berbayar menyesuaikan outlet yang dipilih.
  - Validasi input jumlah pesanan menggunakan *Exception Handling* (`try-catch`).
  - Tampilan keranjang rapi menggunakan `JTextArea` berfont `Monospaced` dengan fitur **Tambah ke Pesanan**, **Clear Pesanan**, dan **Kembali**.
- **Struk Pemesanan (`FrameStruk`)**: Menampilkan rincian item, biaya tambahan *topping*/adonan, subtotal, ongkos kirim (`Rp5.000`), dan total bayar, lengkap dengan tombol **Kembali** (keranjang tetap tersimpan) dan **Selesai**.

## Daftar Outlet / Restoran
1. **Geprek Maszeh** — Paket ayam geprek dengan pilihan bumbu & sambal gratis serta minuman ukuran jumbo.
2. **Mie Nusantara** — Aneka mie ayam (original, bakso, jamur) dan minuman teh/jeruk.
3. **Ayam Malay** — Ayam bumbu khas Malay (ayam saja / plus nasi) dengan pilihan sambal gratis.
4. **Cibus** — Aneka geprek kekinian dan oseng (daging sapi, paru, ayam, tongkol, cumi).
5. **Ayam Geprek Gokil** — Menu geprek dengan 5 pilihan sambal gratis, *topping* berbayar, dan minuman.
6. **Martabak Nganenin** — 12 pilihan menu martabak manis dengan 5 varian adonan dan 6 *topping* berbayar.
7. **Nasi Goreng Jawa** — Aneka nasi/mie goreng/mawut khas Jawa dengan tambahan telur/tetelan dan es degan.

## Struktur Proyek
```text
AppGoFood/
└── src/
    ├── appgofood/
    │   └── AppGoFood.java       # Entry point aplikasi (Look & Feel Nimbus)
    ├── model/
    │   ├── IHitungHarga.java    # Interface perhitungan subtotal & ringkasan
    │   ├── MenuItem.java        # Superclass item menu (Encapsulation & Overloading)
    │   ├── Makanan.java         # Subclass MenuItem
    │   ├── Minuman.java         # Subclass MenuItem
    │   ├── Topping.java         # Subclass MenuItem (varian adonan & topping)
    │   ├── ItemPesanan.java     # Implementasi IHitungHarga untuk item keranjang
    │   ├── Restoran.java        # Model data outlet & array menunya
    │   └── DataRestoran.java    # Penyedia data 7 restoran berbasis Array
    └── view/
        ├── FrameUtama.java      # Frame 1: Pilih Restoran
        ├── FramePesan.java      # Frame 2: Pemesanan & Keranjang
        └── FrameStruk.java      # Frame 3: Struk Pembayaran
```

## Konsep Pemrograman yang Diterapkan
- **Struktur Data Array (`[]`)** tanpa Collection Framework (`ArrayList`/`HashMap`).
- **OOP**: *Encapsulation* (`private`, *getter*/*setter*), *Constructor Overloading* (`this()`), *Inheritance* (`extends`, `super()`), dan *Interface* (`implements`).
- **Exception Handling**: Validasi input angka dan pencegahan keranjang kosong dengan `try-catch` & `JOptionPane`.
- **Java Swing GUI**: `JFrame`, `JPanel`, `JComboBox`, `JCheckBox`, `JTextField`, `JTextArea`, `JScrollPane`, dan `JOptionPane` dengan tema **Nimbus**.

## Cara Menjalankan di NetBeans
1. *Clone* repository ini atau klik **Code → Download ZIP** lalu ekstrak:
   ```bash
   git clone git@github.com:vynxprb/AppGoFood.git
   ```
2. Buka **Apache NetBeans IDE**.
3. Pilih **File → Open Project...** lalu arahkan ke folder `AppGoFood`.
4. Klik kanan proyek **AppGoFood** → **Run** (atau tekan **`F6`**).

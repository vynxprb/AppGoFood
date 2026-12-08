package appgofood;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Penyimpanan sederhana untuk simulasi saldo GoPay dan riwayat pesanan. */
public final class AppData {
    private static final Path DATA_DIR = Paths.get(System.getProperty("user.home"), ".gofood-mini");
    private static final Path WALLET_FILE = DATA_DIR.resolve("gopay.txt");
    private static final Path HISTORY_FILE = DATA_DIR.resolve("riwayat.txt");
    private static final int SALDO_AWAL = 100000;

    private AppData() {}

    private static void ensureDir() throws IOException {
        Files.createDirectories(DATA_DIR);
    }

    public static synchronized int getSaldo() {
        try {
            ensureDir();
            if (!Files.exists(WALLET_FILE)) Files.writeString(WALLET_FILE, String.valueOf(SALDO_AWAL));
            return Integer.parseInt(Files.readString(WALLET_FILE).trim());
        } catch (Exception ex) { return SALDO_AWAL; }
    }

    public static synchronized boolean topUp(int nominal) {
        if (nominal <= 0) return false;
        try {
            ensureDir();
            Files.writeString(WALLET_FILE, String.valueOf(getSaldo() + nominal));
            return true;
        } catch (IOException ex) { return false; }
    }

    public static synchronized boolean bayarGoPay(int nominal) {
        int saldo = getSaldo();
        if (nominal > saldo || nominal < 0) return false;
        try {
            ensureDir();
            Files.writeString(WALLET_FILE, String.valueOf(saldo - nominal));
            return true;
        } catch (IOException ex) { return false; }
    }

    public static synchronized void simpanRiwayat(String restoran, String alamat, String metode,
            int total, String rincian, String status) {
        try {
            ensureDir();
            String waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
            String isi = "========================================\n"
                    + "Tanggal : " + waktu + "\nRestoran: " + restoran + "\nAlamat  : " + alamat
                    + "\nMetode  : " + metode + "\nTotal   : Rp" + String.format("%,d", total)
                    + "\nStatus  : " + status + "\nPesanan :\n" + rincian + "\n";
            Files.writeString(HISTORY_FILE, isi, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ex) { ex.printStackTrace(); }
    }

    public static synchronized String bacaRiwayat() {
        try {
            ensureDir();
            if (!Files.exists(HISTORY_FILE)) return "Belum ada riwayat pesanan.";
            String data = Files.readString(HISTORY_FILE, StandardCharsets.UTF_8);
            return data.isBlank() ? "Belum ada riwayat pesanan." : data;
        } catch (IOException ex) { return "Riwayat belum dapat dibaca."; }
    }
}

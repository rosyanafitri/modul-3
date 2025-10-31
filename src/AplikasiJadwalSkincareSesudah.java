import java.util.*;

/**
 * Interface untuk pengelolaan jadwal skincare.
 */
interface PengelolaJadwal {
    /**
     * Menampilkan semua item skincare dalam jadwal.
     */
    void lihatJadwal();

    /**
     * Menambah atau mengubah item skincare di hari tertentu.
     *
     * @param req Objek PermintaanTambahItem yang berisi hari dan nama item.
     */
    void tambahAtauUbahItem(PermintaanTambahItem req);

    /**
     * Menghapus item skincare di hari tertentu.
     *
     * @param hari Indeks hari yang ingin dihapus (0-based).
     */
    void hapusItem(int hari);
}

/**
 * Model item skincare.
 */
class ItemSkincare {
    /** Nama item skincare */
    String nama;

    /**
     * Konstruktor untuk membuat item skincare baru.
     *
     * @param nama Nama item skincare
     */
    ItemSkincare(String nama) { this.nama = nama; }

    /**
     * Mengembalikan nama item skincare.
     *
     * @return Nama item skincare
     */
    @Override
    public String toString() { return nama; }
}

/**
 * Objek parameter untuk menampung data penambahan atau perubahan item skincare.
 */
class PermintaanTambahItem {
    /** Indeks hari (0-based) */
    final int hari;
    /** Nama item skincare */
    final String namaItem;

    /**
     * Konstruktor.
     *
     * @param hari Indeks hari
     * @param namaItem Nama item skincare
     */
    PermintaanTambahItem(int hari, String namaItem) { this.hari = hari; this.namaItem = namaItem; }
}

/**
 * Implementasi sederhana dari interface PengelolaJadwal.
 * Menggunakan array untuk menyimpan item skincare per hari.
 */
class PengelolaJadwalSederhana implements PengelolaJadwal {
    /** Array untuk menyimpan item skincare */
    private final ItemSkincare[] jadwal;

    /**
     * Konstruktor.
     *
     * @param jumlahHari Jumlah hari dalam jadwal
     */
    PengelolaJadwalSederhana(int jumlahHari) {
        jadwal = new ItemSkincare[jumlahHari];
        for (int i = 0; i < jadwal.length; i++) jadwal[i] = new ItemSkincare("-");
    }

    /**
     * Mengecek apakah indeks hari valid.
     *
     * @param hari Indeks hari
     * @return true jika valid, false jika tidak
     */
    private boolean hariValid(int hari) { return hari >= 0 && hari < jadwal.length; }

    @Override
    public void lihatJadwal() {
        System.out.println("\n-- Jadwal Skincare --");
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println((i+1) + ". " + jadwal[i]);
        }
    }

    @Override
    public void tambahAtauUbahItem(PermintaanTambahItem req) {
        tambahAtauUbahItem(req.hari, req.namaItem);
    }

    /**
     * Menambah atau mengubah item skincare.
     *
     * @param hari Indeks hari
     * @param namaItem Nama item skincare
     */
    public void tambahAtauUbahItem(int hari, String namaItem) {
        if (!hariValid(hari)) { System.out.println("Hari tidak valid."); return; }
        jadwal[hari] = new ItemSkincare(namaItem);
        System.out.println("Item tersimpan.");
    }

    @Override
    public void hapusItem(int hari) {
        if (!hariValid(hari)) { System.out.println("Hari tidak valid."); return; }
        jadwal[hari] = new ItemSkincare("-");
        System.out.println("Item dihapus.");
    }
}

/**
 * Program utama aplikasi jadwal skincare.
 * Menyediakan menu interaktif untuk melihat, menambah, mengubah, dan menghapus item.
 */
public class AplikasiJadwalSkincareSesudah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PengelolaJadwal pengelola = new PengelolaJadwalSederhana(7);

        while (true) {
            tampilkanMenu();
            int pilihan = bacaIntAman(input, "Pilih: ");

            if (pilihan == 1) {
                pengelola.lihatJadwal();
            } else if (pilihan == 2) {
                int hari = bacaIntAman(input, "Masukkan hari (1-7): ") - 1;
                String namaItem = bacaString(input, "Masukkan nama item skincare: ");
                pengelola.tambahAtauUbahItem(new PermintaanTambahItem(hari, namaItem));
            } else if (pilihan == 3) {
                int hari = bacaIntAman(input, "Masukkan hari yang dihapus (1-7): ") - 1;
                pengelola.hapusItem(hari);
            } else if (pilihan == 4) {
                System.out.println("Keluar...");
                break;
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }

    /**
     * Menampilkan menu utama aplikasi.
     */
    private static void tampilkanMenu() {
        System.out.println("\n=== Jadwal Skincare Harian ===");
        System.out.println("1. Lihat jadwal");
        System.out.println("2. Tambah/ubah item");
        System.out.println("3. Hapus item");
        System.out.println("4. Keluar");
    }

    /**
     * Membaca input integer dengan aman.
     *
     * @param input Scanner
     * @param prompt Pesan prompt
     * @return Integer yang dimasukkan atau -1 jika tidak valid
     */
    private static int bacaIntAman(Scanner input, String prompt) {
        System.out.print(prompt);
        try { return Integer.parseInt(input.nextLine()); }
        catch (Exception e) { System.out.println("Input tidak valid."); return -1; }
    }

    /**
     * Membaca input string.
     *
     * @param input Scanner
     * @param prompt Pesan prompt
     * @return String yang dimasukkan
     */
    private static String bacaString(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }
}

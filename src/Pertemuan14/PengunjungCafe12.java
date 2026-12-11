package Pertemuan14;

public class PengunjungCafe12 {

    public static void daftarPengunjung(String... namaPengunjung, int nomorMeja) {
        System.out.println("Nomor Meja: " + nomorMeja);
    }
    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra", 5);
    }
}
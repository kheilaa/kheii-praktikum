package Pertemuan14;

public class PengunjungCafe12 {

    public static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println(nama);
        }
    }
    public static void main(String[] args) {

        daftarPengunjung(5, "Ali", "Budi", "Citra");
    }
}
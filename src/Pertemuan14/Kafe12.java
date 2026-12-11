package Pertemuan14;

import java.util.Scanner;

public class Kafe12 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10%!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk minuman.");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }
    public static int hitungTotalHarga12(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            return 0;
        }
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true, 15);
        System.out.print("Masukkan jumlah jenis menu yang ingin dipesan: ");
        int jumlahPesanan = sc.nextInt();
        int totalBayar = 0;
        for (int i = 1; i <= jumlahPesanan; i++) {
            System.out.print("Masukkan nomor menu yang ingin dipesan: ");
            int pilihanMenu = sc.nextInt();
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            int subtotal = hitungTotalHarga12(pilihanMenu, banyakItem);
            totalBayar += subtotal;
        }

        System.out.println("Total keseluruhan pesanan: Rp " + totalBayar);
        sc.close();
    }
}

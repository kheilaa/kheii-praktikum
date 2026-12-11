package Pertemuan14;

import java.util.Scanner;

public class Kafe12 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member!");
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

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            diskon += total * 10 / 100;
        }
        return diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String namaPelanggan = "Andi";
        boolean isMember = true;
        int jamKunjung = 15;

        Menu(namaPelanggan, isMember, jamKunjung);

        System.out.print("Masukkan jumlah jenis menu yang ingin dipesan: ");
        int jumlahPesanan = sc.nextInt();
        int totalBayar = 0;
        for (int i = 1; i <= jumlahPesanan; i++) {
            System.out.print("Masukkan nomor menu: ");
            int pilihanMenu = sc.nextInt();
            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();
            int subtotal = hitungTotalHarga12(pilihanMenu, banyakItem);
            totalBayar += subtotal;
        }
        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();
        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalAkhir = totalBayar - diskon;

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga: Rp " + totalBayar);
        System.out.println("Total diskon: Rp " + diskon);
        System.out.println("Total yang harus dibayar: Rp " + totalAkhir);

        sc.close();
    }
}

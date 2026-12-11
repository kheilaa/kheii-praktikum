package Pertemuan15;

import java.util.Scanner;

public class Pegawai12 {

    // cari jam kerja terbanyak dlm sehari buat satu pegawai
    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int max = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > max) {
                max = jamKerjaPegawai[i];
            }
        }
        return max;
    }

    // nentuin status lembur dari total jam kerja
    public static String tentukanStatusLembur(int totalJamKerja) {
        String status;
        if (totalJamKerja > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahKaryawan, totalJamKerja, jamTerbanyak, max, hariTertinggi;
        String status;

        System.out.print("Jumlah karyawan: ");
        jumlahKaryawan = sc.nextInt();
        sc.nextLine(); // membuang sisa enter sebelum membaca nama

        String[] namaKaryawan = new String[jumlahKaryawan];
        int[][] jamKerja = new int[jumlahKaryawan][5];
        int[] totalJamHari = new int[5];

        for (int i = 0; i < jumlahKaryawan; i++) {
            System.out.print("Nama karyawan ke-" + (i + 1) + ": ");
            namaKaryawan[i] = sc.nextLine();
            totalJamKerja = 0;

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);

                totalJamKerja += jamKerja[i][j];
                totalJamHari[j] += jamKerja[i][j];
            }
            sc.nextLine();

            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            status = tentukanStatusLembur(totalJamKerja);

            System.out.println("Nama          : " + namaKaryawan[i]);
            System.out.println("Total jam     : " + totalJamKerja);
            System.out.println("Jam terbanyak : " + jamTerbanyak);
            System.out.println("Status        : " + status);
            System.out.println();
        }

        System.out.println("Total jam kerja per hari:");
        max = totalJamHari[0];
        hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalJamHari[j]);
            if (totalJamHari[j] > max) {
                max = totalJamHari[j];
                hariTertinggi = j;
            }
        }
        System.out.println("Hari tertinggi: hari ke-" + (hariTertinggi + 1)
                + " (total " + max + " jam)");
    }
}
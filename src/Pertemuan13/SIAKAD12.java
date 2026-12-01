package Pertemuan13;

import java.util.Scanner;

public class SIAKAD12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int mahasiswa = sc.nextInt();
        System.out.print("Masukkan jumlah mata kuliah: ");
        int matkul = sc.nextInt();

        int[][] nilai = new int[mahasiswa][matkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1));
            double total = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                total += nilai[i][j];
            }
            System.out.println("Rata-rata: " +
                total / nilai[i].length);
        }
        System.out.println("\nRata-rata setiap mata kuliah:");

        for (int j = 0; j < matkul; j++) {
            double total = 0;
            for (int i = 0; i < mahasiswa; i++) {
                total += nilai[i][j];
            }
            System.out.println("Mata kuliah " + (j + 1) + ": " +
                total / mahasiswa);
        }
    }
}

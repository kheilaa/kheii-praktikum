package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry12 {
    static Scanner sc = new Scanner(System.in);
    static void inputData(double[][] data, String[] nama,
            double[] harga) {
        for (int i = 0; i < nama.length; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            nama[i] = sc.next();
            System.out.print("Masukkan harga per kg: ");
            harga[i] = sc.nextDouble();
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextDouble();
            }
            System.out.println();
        }
    }
    static void tampilData(double[][] data, String[] nama) {
        System.out.println("\n===== REKAP DATA LAUNDRY =====");
        System.out.printf("%-18s", "Layanan");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", nama[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12.1f", data[i][j]);
            }
            System.out.println();
        }
    }
    static double totalPerLayanan(double[][] data, int idxLayanan) {
        double total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static int layananTerbanyak(double[][] data) {
        int indeks = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeks)) {
                indeks = i;
            }
        }
        return indeks;
    }
    static int hariTersibuk(double[][] data) {
        int indeks = 0;
        double totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            double totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeks = j;
            }
        }
        return indeks;
    }
    static void tampilPendapatan(double[][] data,
            String[] nama, double[] harga) {
        double totalPendapatan = 0;
        System.out.println("\n===== PENDAPATAN LAUNDRY =====");
        for (int i = 0; i < data.length; i++) {
            double totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            System.out.println(nama[i] + " : Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int n = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int hari = sc.nextInt();
        String[] nama = new String[n];
        double[] harga = new double[n];
        double[][] data = new double[n][hari];
        inputData(data, nama, harga);
        tampilData(data, nama);
        System.out.println("\n===== TOTAL BERAT PER LAYANAN =====");
        for (int i = 0; i < n; i++) {
            System.out.println(nama[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        int terbesar = layananTerbanyak(data);
        System.out.println("\nLayanan dengan total cucian tertinggi: " + nama[terbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, terbesar) + " kg");
        int tersibuk = hariTersibuk(data);
        System.out.println("\nHari tersibuk: Hari ke-" + (tersibuk + 1));
        tampilPendapatan(data, nama, harga);
        sc.close();
    }
}

package Pertemuan13;

import java.util.Scanner;

public class Survei12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];
        int total = 0;
        // a. Menyimpan hasil survei
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("  Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                survei[i][j] = sc.nextInt();
            }
        }
        // b. Rata-rata untuk setiap responden (sekaligus mengumpulkan total)
        System.out.println("\n===== Rata-rata setiap responden =====");
        for (int i = 0; i < survei.length; i++) {
            int jumlah = 0;                         // di-reset tiap responden
            for (int j = 0; j < survei[i].length; j++) {
                jumlah += survei[i][j];
            }
            double rata = (double) jumlah / survei[i].length;
            System.out.printf("Responden ke-%d : %.2f%n", (i + 1), rata);
            total += jumlah;
        }
        // c. Rata-rata untuk setiap pertanyaan
        System.out.println("\n===== Rata-rata setiap pertanyaan =====");
        for (int j = 0; j < survei[0].length; j++) {
            int jumlah = 0;                         // di-reset tiap pertanyaan
            for (int i = 0; i < survei.length; i++) {
                jumlah += survei[i][j];
            }
            double rata = (double) jumlah / survei.length;
            System.out.printf("Pertanyaan ke-%d : %.2f%n", (j + 1), rata);
        }
        // d. Rata-rata keseluruhan
        int banyakData = survei.length * survei[0].length;   // 10 x 6 = 60
        double rataSemua = (double) total / banyakData;
        System.out.println("\n===== Rata-rata keseluruhan =====");
        System.out.printf("Rata-rata seluruh survei : %.2f%n", rataSemua);
    }
}

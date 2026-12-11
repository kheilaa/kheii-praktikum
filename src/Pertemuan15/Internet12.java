package Pertemuan15;

import java.util.Scanner;

public class Internet12 {

// hitung rata2 dari uji yg berhasil aj (o dilewati)
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        double jumlahRata;

        for (int i = 0; i < hasilUji.length; i++) {
            if (hasilUji[i] != 0) {
                total +=hasilUji[i];
            }
        }
        if (jumlahBerhasil == 0) {
            jumlahRata = 0;
        } else {
            jumlahRata = total / jumlahBerhasil;
        }
        return jumlahRata;
    } 

    // menentukan status berdasarkan rata2
    public static String tentukanStatus(double rataRata) {
        String status;
        if (rataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        double rataRata;
        String status;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + "(Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        rataRata = hitungRataRata(hasilUji, jumlahGagal);
        status = tentukanStatus(rataRata);

        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata);
        System.out.println("Stasus           : " + status);
    }
}

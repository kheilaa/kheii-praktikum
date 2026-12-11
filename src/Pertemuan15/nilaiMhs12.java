package Pertemuan15;

import java.util.Scanner;

public class nilaiMhs12 {

    public static double hitungNA(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.0;

        na = 0.35 * kuis + 0.15 * uts + 0.20 * uas + 0.20 * rataTugas; 
        return na;
    }

    public static String tentukanStatus(double na) {
        String status = "";

        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas = 0, rataTugas = 0, na;
        int jumlahMhs = 0, jumlahLlulus = 0, jumlahTidakLulus = 0;
        char tambah;
        String nama, status;

        do {
        System.out.print("masukkan nama: ");
        nama = sc.nextLine();
        jumlahMhs++;

        do {
            System.out.print("Masukkan nilai kuis: ");
            kuis = sc.nextDouble();

            if (kuis < 0 || kuis > 100) {
            System.out.println("Nilai tidak valid"); 
        } 
        } while (kuis < 0 || kuis > 100);

        do {
            System.out.print("Masukkan nilai uts: ");
            uts = sc.nextDouble();
            
            if (uts < 0 || uts > 100) {
            System.out.println("Nilai tidak valid"); 
        } 
        } while (kuis < 0 || kuis > 100);

        do {
            System.out.print("Masukkan nilai uas: ");
            uas = sc.nextDouble();
            
            if (uas < 0 || uas > 100) {
            System.out.println("Nilai tidak valid"); 
        } 
        } while (kuis < 0 || kuis > 100);

        for (int i = 0; i < tugas.length; i++) {

            do {
                System.out.print("Masukkan nilai Tugas: ");
                tugas[0] = sc.nextDouble();
            
                if (tugas[i] < 0 || tugas[i] > 100) {
                System.out.println("nilai tidak valid");
                }
            } while (tugas[i] < 0 || tugas[i] > 100);
            totalTugas += tugas[i];
        }
        rataTugas = totalTugas / tugas.length;
        System.out.println(rataTugas);

        totalTugas = 0;

        na = hitungNA(kuis, uts, uas, rataTugas);
        System.out.println(na);
        status = tentukanStatus(na);
        System.out.println(status);

        if (status == "LULUS") {
            jumlahLlulus++;
        } else {
            jumlahTidakLulus++;
        }
    

        System.out.print("Tambah mahasiswa lain? (y/t): ");
        tambah = sc.next().charAt(0);

        sc.nextLine();

    } while (tambah == 'Y' || tambah == 'y');
        System.out.println("Jumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jmlah lulus: " + jumlahLlulus);
        System.err.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    } 
}

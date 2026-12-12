package Pertemuan14;

public class HitungBalokDenganFungsi12 {

    static int hitungLuas(int p, int l) {
        return p * l;
    }
    static int hitungVolume(int t, int p, int l) {
        return hitungLuas(p, l) * t;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
    public static void main(String[] args) {

        System.out.println("=== BALOK 1 ===");
        System.out.println("Luas Persegi Panjang: " + hitungLuas(4, 3));
        System.out.println("Volume Balok: " + hitungVolume(5, 4, 3));
        System.out.println("Luas Permukaan: " + hitungLuasPermukaanBalok(4, 3, 5));

        System.out.println();

        System.out.println("=== BALOK 2 ===");
        System.out.println("Luas Persegi Panjang: " + hitungLuas(6, 4));
        System.out.println("Volume Balok: " + hitungVolume(3, 6, 4));
        System.out.println("Luas Permukaan: " + hitungLuasPermukaanBalok(6, 4, 3));

        System.out.println();

        System.out.println("=== BALOK 3 ===");
        System.out.println("Luas Persegi Panjang: " + hitungLuas(5, 5));
        System.out.println("Volume Balok: " + hitungVolume(2, 5, 5));
        System.out.println("Luas Permukaan: " + hitungLuasPermukaanBalok(5, 5, 2));
    }
}

package OperatorPerbandingan;

public class operator_perbandingan {
    public static void main(String[] args) {
        boolean hasilPerbandingan;
        int a = 10;
        int b = 15;

        System.out.println("Nilai a = " + a + "\nNilai b = " + b + "\n");

        // membandingkan apakah a sam dengan b?
        hasilPerbandingan = a == b;
        System.out.println("a == b ? " + hasilPerbandingan);

        // membandingkan apakah a tida sama dengan b?
        hasilPerbandingan = a != b;
        System.out.println("a != b ? " + hasilPerbandingan);

        // membandingan apakah a lebih besar dari b?
        hasilPerbandingan = a > b;
        System.out.println("a > b ? " + hasilPerbandingan);

        // membandingkan apakah a a lebi kecil b?
        hasilPerbandingan = a < b;
        System.out.println("a < b ? " + hasilPerbandingan);
    }
    
}

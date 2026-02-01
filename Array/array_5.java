package Array;

import java.util.Scanner;

public class array_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Angka: ");
        int n = input.nextInt();

        int angka[] = new int[n];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan angka ke-" + (i + 1) + " = ");
            angka[1] = input.nextInt();
        }

        // Menghitung total angka
        int total = 0;
        for (int i = 0; i < angka.length; i++) {
            total = total + angka[i]; // atau bisa di tulis menjadi total += angka[i]
        }

        System.out.println("\nMaka total angkanya adalah: " + total);
    }
}

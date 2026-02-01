package Array;
import java.util.Scanner;
public class array_6 {
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Angka: ");
        int n = input.nextInt();

        int angka[] = new int[n];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan Angka Ke- " + (i + 1) + " = ");
            angka[i] = input.nextInt();
        }

        // menentukan angka terbesar 

        int max = angka[0]; // diatur sebagai nilai max nya adalah data array index ke-0
        for (int i = 0; i < angka.length; i++) {
            if (angka [i] > max) {
            max = angka[i];
            }
        }
        System.out.println("\nMaka Angka Terbesar adalah: " + max);
    }
}

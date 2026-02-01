package Perulangan;

import java.util.Scanner;

public class perulangan_11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Ganjil = " ";
        String Genap = " ";

        System.out.print("Masukkan panjang deret: ");
        int deret = input.nextInt();

        int i = 1;
        do {
            if (i % 2 == 1) {
                Ganjil = Ganjil + i + " ";
                } else {
                    Genap = Genap + i + " ";
                }
                i++; 
            } while (i <= deret);

            System.out.println("BILANGAN GANJIL: " + Ganjil);
            System.out.println("BILANGAN GENAP: " + Genap);
        }
}

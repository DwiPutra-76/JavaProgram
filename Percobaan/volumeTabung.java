package Percobaan;

import java.util.Scanner;

public class volumeTabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Tentukan phi: ");
        double phi = input.nextDouble();
        
        System.out.print("Inputkan jari2: ");
        int jari2 = input.nextInt();

        System.out.print("Tentukan tinggi: ");
        int tinggi = input.nextInt();


        double volumeTabung = 2 * (phi * jari2 * jari2 * tinggi);
        System.out.println("\nMaka volumeTabung = " + volumeTabung);
    }
}

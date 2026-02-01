package Perulangan;

import java.util.Scanner;

public class perulangan_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu = 0;
        do { 
            System.out.println("=========================");
            System.out.println("Menu:\n1. Penjumlahan\n2. Pengurangan\n3. Keluar");
            System.out.print("Masukan menu pilihan anda: ");
            menu = input.nextInt();
            switch (menu) {
                case 1:
                    System.out.print("Anda memilih menu PENJUMLAHAN");
                    break;
                case 2: 
                    System.out.print("Anda memilih menu PENGURANGAN");
                    break;
                case 3:
                    System.out.print("Program Berhenti!");
                    break;
            }
            System.out.println("\n");
        } while (true);
    }
    
}

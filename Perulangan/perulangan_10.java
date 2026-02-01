package Perulangan;

import java.util.Scanner;

public class perulangan_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String jawabanUser = " ya";

        while (!jawabanUser.equalsIgnoreCase("ya")) {
            System.out.print("Apakah anda yakin untuk keluar? jawab (ya/tidak): ");
            jawabanUser = input.nextLine();

        }
    }
    
}
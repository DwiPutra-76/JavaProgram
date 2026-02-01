package TugasIndustri;

import java.util.Scanner;

public class tugas_perulangan_14 { 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Tinggi piramida: ");
        int n = input.nextInt();

        System.out.println("Output:");

        for (int i = n; i >= 1; i--) {
            
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


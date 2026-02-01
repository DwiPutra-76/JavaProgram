package perulanganLanjutan;

import java.util.Scanner;

public class perulanganL_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan: ");
        int n = input.nextInt();

        System.out.println("output: ");
        for (int j = 1; j <= n; j++) {
            for (int i = 1; i <= j; i++) {
                System.out.print("* ");
                
            }
            System.out.println();
        }
    }
}

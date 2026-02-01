package perulanganLanjutan;

import java.util.Scanner;

public class perulanganL_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan: ");
        int n = input.nextInt();

        System.out.println("output: ");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
                
            }
            System.out.println();
        }
    }
}

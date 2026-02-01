package OperatorLogika;
import java.util.Scanner;
public class operator_logika15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nilai A");
        int a = input.nextInt();
        System.out.println("Nilai B");
        int b = input.nextInt();

        int hasil;

        hasil = a & b;
        System.out.println("Hasil dari a & b : " + hasil );

        hasil = a | b;
        System.out.println("Hasil dari a | b : " + hasil );

        hasil = a ^ b;
        System.out.println("Hasil dari a ^ b : " + hasil );

        hasil = ~a;
        System.out.println("Hasil dari ~a : " + hasil );

        hasil = a << 2;
        System.out.println("Hasil dari a << 2 : " + hasil );

        hasil = a >> 2;
        System.out.println("Hasil dari a >> 2 : " + hasil );
    }

    
}

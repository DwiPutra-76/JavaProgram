package OperatorLogika;

import java.util.Scanner;

public class operator_logika16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Jawab pertanyaan dengan memasukkan (ya) atau (tidak)");
        System.out.println("Apakah nilai akademi kamu lebih dari 70?");
        String a = input.next();
        System.out.println("Apakah ketidakhadirin kamu selama 1 semester kurang dari 10");
        String b = input.next();

        String hasil;

        // contoh barang ternary
        hasil = a.equals("ya") ? "selamat kamu naik kelas. . . :)" : "Semangan belajar lagi";
        System.out.println(hasil);

        hasil = a.equals("tidak") ? "maaf, kamu tida naik kelas": "Perhatikan nilaimu";
        System.out.println(hasil);
    
    }
    
}

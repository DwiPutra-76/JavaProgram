package TugasIndustri;

import java.util.Scanner;

public class industri5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Bersediakah kamu menerima peekerjaan yang sangat banya?");
        String a = input.next();

        System.out.print("Apakah kamu memiliki kemampuan dasar mengoding?");
        String b = input.next();
        String kerja;

        if (a != "ya" && b != "ya, seperti bahasa pemograman java") {
            System.out.println("Selamat anda diterima di PT antartika");
        } else {
            System.out.println("Maaf anda belum bisa bekerja di PT antartika");
        }

    }
    
}

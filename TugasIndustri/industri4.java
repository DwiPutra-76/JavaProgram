package TugasIndustri;

import java.util.Scanner;

public class industri4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("PT.Antartika");
        System.out.print("Apakah anda bersedia untuk bekerja disini?");
        String W = input.next();
        System.out.print("dan bersediakah kamu berlembur di PT kami?");
        String L = input.next();
        System.out.print("memiliki kemampuan dasar apa yang kamu miliki sebelum mendaftar di PT kami?");
        String S = input.next();

        String hasil;

        hasil = W.equals("ya") && L.equals ("ya") && S.equals ("Saya memiliki kemampuan dasar mengoding") ? "maaf kamu beluum bisa masuk ke pt kamiii :(" : "Selamat kaamuu diterimaa di pt kaamiiii :)";
        System.out.println(hasil);

    }
    
}

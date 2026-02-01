package operatorPemograman;
// sebuah wadah untuk codingan
import java.util.Scanner;
// yaitu merintah jika kamu ingin menggunakan bahasa pemograman scanner
public class operatorAritmatika_1 {
     // seperti mendefinisikan sebuah kelas yang dapat di akses di mana saja
    public static void main(String[] args) {
        //seperti langkah awal membuat atau masuk ke program
        Scanner input = new Scanner(System.in);
        // agar program bisa menerima input dari keyboard pengguna
        System.out.print("Inputkan alas: ");// mencetak hasil yang telah di perintah
        int alas = input.nextInt();// bahasa pemograman untuk memerintahkan membaca input dari keyboard

        System.out.print("Inputkan tinggi: ");// mencetak hasil yang telah di perintah
        int tinggi = input.nextInt();// bahasa pemograman untuk memerintahkan membaca input dari keyboard

        double LuasSegitiga = 0.5 * (alas * tinggi);// memerintah untuk mengkalikan yang di inginkan
        System.out.println("\nMaka Luas Segitiga = " + LuasSegitiga);// mencetak hasil yang telah di perintah
    }
    
}


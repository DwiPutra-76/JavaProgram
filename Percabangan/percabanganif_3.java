package Percabangan;
// folder di mana file java disimpan
import java.util.Scanner;
// untuk memanggil kelas scanner dari paket java.util
public class percabanganif_3 {
// berada di dalam file percabnganif_3
    public static void main(String[] args) {
    // method pertama yang akan di jalankan saat program di jalankan
        Scanner input = new Scanner(System.in);
        // untuk membuat objek scanner untuk mengambil input dari user

        System.out.print("Hasil score angka: ");
        // meminta sebuah user untuk memasukkan sebuah score angka dengan perintah di atas
        int score = input.nextInt();
        // perintah untuk total score
        String nilaihuruf;
        // perintah untuk menampilkan nilai hruf di system.out.println

        if (score >= 81 && score <= 100) {
            nilaihuruf = "A";
        // pilihan benar jika lebih dari 80 dan kurang dari 100 maka outputnya adalah nilai "A"
        } else if (score >= 71 && score <= 80) {
            nilaihuruf = "B";
        // pilihan lain nilai yang di input jika lebih dari 71 dan kurang dari 80 maka outputnya adalah nilai "B"
        } else if (score >= 51 && score <= 70) {
            nilaihuruf = "C";
        // pilihan lain nilai yang di input jika lebih dari 51 dan kurang dari 70 maka outputnya adalah nilai "C"
        } else if (score >= 21 && score <= 50) {
            nilaihuruf = "D";
        // pilihan lain nilai yang di input jika lebih dari 21 dan kurang dari 50 maka outputnya adalah nilai "D"
        } else {
            nilaihuruf = "E";
        // pilihan lain nilai yang di input kurang dari 20 maka output nya adalah nilai "E"
        }
        System.out.println("Nilainya Adalah " + nilaihuruf);
        // menampilkan nilai huruf dari angka yang di inputkan user
    }
    
}

package Percabangan;
// folder di mana file java disimpan
import java.util.Scanner;
// untuk memanggil kelas scanner dari [aket java.util
public class percabanganif_1 {
// berada di dalam file percabnganif_1
    public static void main(String[] args) {
        // method pertama yang akan di jalankan saat program di jalankan
        Scanner input = new Scanner(System.in);
        // untuk membuat objek scanner untuk mengambil input dari user
        int belanja;
        // bilaangan buat total belanja
   
        System.out.print("Total belanja adalah: ");
        // meminta sebuah user untuk memasukkan sebuah total belanja dengan perintah di atas
        belanja = input.nextInt();
        // percabngan if akan mengecek apakahan total belanja yang di masukkan lebih dari 500000 

        if (belanja >= 500000) {
        // memberukan perintah bahwa minimal belanja adalah Rp 500000
            System.out.println("Selamat! Anda mendapatkan hadiah kaos CBA");
            // jika lebih dari Rp 500000 maka akan mucul kalimat di atas

        }
    }
}

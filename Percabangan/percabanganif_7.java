package Percabangan;
// folder di mana file java disimpan
import java.util.Scanner;
// untuk memanggil kelas scanner dari paket java.util
public class percabanganif_7 {
// berada di dalam file percabnganif_7
    public static void main(String[] args) {
    // method pertama yang akan di jalankan saat program di jalankan
        Scanner input = new Scanner(System.in);
        // untuk membuat objek scanner untuk mengambil input dari user

        System.out.println("Masukkan Angka Pertama: ");
        // meminta user untuk memasukkan angka pertama:
        int angka1 = input.nextInt();
        // memanggil input angka pertama dari user

        System.out.println("Masukkan Angka Kedua: ");
        // meminta user untuk memasukkan angka kedua:
        int angka2 = input.nextInt();
        // memanggil input angka kedua dari user

        if (angka1 > angka2) {
        // percabangan if salah maka akan mengeksekusi perintah yang ada di else
            System.out.println("Angka pertama: " + angka1 + " Lebih besar dari angka kedua: " + angka2);
            // jika angka pertama lebih besar dari angka kedua maka mengeksekusi perintah yang ada di dalam sout
        } else {
            System.out.println("Angka2: " + angka2 +" Lebih besar dari angka pertama: " + angka1);
            // jika angka kedua  lebih besar dari angka kedua maka mengeksekusi perintah yang ada di dalam sout
    }
}
}

package Percabangan;
// folder di mana file java disimpan
import java.util.Scanner;
// untuk memanggil kelas scanner dari paket java.util
public class percabanganif_8 {
// berada di dalam file percabnganif_8
    public static void main(String[] args) {
    // method pertama yang akan di jalankan saat program di jalankan        
        Scanner input = new Scanner (System.in);
        // untuk membuat objek scanner untuk mengambil input dari user

        System.out.println("Masukkan Angka Pertama: ");
        // meminta user untuk memasukkan angka pertama:
        int angka1 = input.nextInt();
        // memanggil input angka pertama dari user

        System.out.println("Masukkan Angka Kedua: ");
        // meminta user untuk memasukkan angka kedua:
        int angka2 = input.nextInt();
        // memanggil input angka kedua dari user

        if (angka1 % 2 == 0 ) {
            // percabangan if untuk mengecek apakah angka pertama adlah bilangan genap
            System.out.println("Angka pertama: " + angka1 + " adalah bilangan GENAP");
        } else {
            // jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
            System.out.println("Angka Pertama: " + angka1 + "adalah bilangan GANJIL");
        }

         if (angka2 % 2 == 0 ) {
            // percabangan if untuk mengecek apakah angka kedua adalah bilangan genap
            System.out.println("Angka Kedua: " + angka2 + " adalah bilangan GENAP");
        } else {
            // jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
            System.out.println("Angka Kedua: " + angka2 + "adalah bilangan GANJIL");
        }
    }
    
}

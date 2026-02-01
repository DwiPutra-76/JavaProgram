package Percabangan;
// folder di mana file java disimpan
import java.util.Scanner;
// untuk memanggil kelas scanner dari paket java.util
public class percabanganif_9 {
// berada di dalam file percabnganif_9
    public static void main(String[] args) {
    // method pertama yang akan di jalankan saat program di jalankan  
        Scanner input = new Scanner(System.in);
        // untuk membuat objek scanner untuk mengambil input dari user
        int angka1 = 0, angka2;
        // membuat dua variabel angka1 dan angka2, angka2 bertipe int, masing masing instalasi dengan 0 

        System.out.println("Pilihan Menu");
        // meminta user untuk memasukkan menu
        System.out.println("1. penentuan angka terbesar");
        System.out.println("2. Penentuan angka ganjil dan genap");
        // meminta user memasukkan pilihan angka 1 dan 2
        System.out.println("Masukkan pilihan anda");
        // meminta memasukkan pilihan user
        int pilihmenu = input.nextInt();
        // menyimpan hasil input ke variabel pilihan user

        switch (pilihmenu) {
        // membuat percabngan switch case untuk mengecek menu yang di pilih user 
            case 1:
            // jika user memilih menu 1 maka akan mengeksekuasi perintah yang ada di case 1
                System.out.println("Masukkan Angka pertama: ");
                // meminta user untuk memasukkan angka pertama
                angka1 = input.nextInt();
                // menginput angka1 user

                System.out.println("Masukkan Angka Kedua: ");
                // meminta user untuk memasukkan angka kedua
                angka2 = input.nextInt();
                // menginput angka2 user

                if (angka1 > angka2) {
                // percabangan if salah maka akan mengeksekusi perintah yang adadi else
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
                    // jika angka pertama lebih besar dari angka kedua maka mengeksekusi perintah yang ada di dalam sout
                } else {
                    System.out.println("Angka Kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
                    // jika angka kedua  lebih besar dari angka kedua maka mengeksekusi perintah yang ada di dalam sout
                }
                break;
            case 2: 
            // jika user memilih menu 2 maka akan mengeksekuasi perintah yang ada di case 2
                System.out.println("Masukkan Angka Pertama: ");
                // meminta user untuk memasukkan angka pertama:
                angka1 = input.nextInt();
                // memanggil input angka pertama dari user

                System.out.println("Masukkan Angka Kedua: ");
                // meminta user untuk memasukkan angka kedua:
                angka2 = input.nextInt();
                // memanggil input angka kedua dari user

                if (angka1 % 2 == 0) {
                    // percabangan if untuk mengecek apakah angka pertama adlah bilangan genap
                    System.out.println("Angka pertama: " + angka1 + " adalah bilangan GENAP");
                } else {
                    // jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
                    System.out.println("Angka Pertama: " + angka1 + " adalah bilangan GANJIL");
                }

                 if (angka2 % 2 == 0 ) {
                    // percabangan if untuk mengecek apakah angka kedua adalah bilangan genap
                    System.out.println("Angka Kedua: " + angka2 + " adalah bilangan GENAP");
                } else {
                    // jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
                    System.out.println("Angka Kedua: " + angka2 + " adalah bilangan GANJIL");
                }
            default:
                System.out.println("Pilihan Anda Tidak ada di menu");
                // memberi tahu user bahwa pilihan anda tidak tersedia di menu
        }
    }
    
}

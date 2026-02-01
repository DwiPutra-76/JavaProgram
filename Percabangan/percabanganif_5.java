package Percabangan;
// folder di mana file java disimpan
import java.util.Scanner;
// untuk memanggil kelas scanner dari paket java.util
public class percabanganif_5 {
// berada di dalam file percabnganif_5
    public static void main(String[] args) {
    // method pertama yang akan di jalankan saat program di jalankan
        Scanner input = new Scanner(System.in);
        // untuk membuat objek scanner untuk mengambil input dari user

        System.out.print("Masukkan Angka Hari: ");
         // meminta user untuk memasukkan angka hari
        int angkahari = input.nextInt();
         // perintah untuk total angkahari

        switch (angkahari) {
            // percabangan switch (berfungsi sebagai alternatif yang jauh lebih ringkas dan terstruktur)
            // untuk mengecek nilai dari variabel angkahari
            case 1:
            // jika nilai angkahari adalah 1 maka akan mengeksekusi perintah yang ada di dalam sout
                System.out.println("Hari Ahad");
                break;
                // berfungsi sebagai untuk menghentikan eksekusi setelah menemukan kecocokan pada salah satu case
            case 2:
                System.out.println("Hari Senin");
                break;
            case 3:
                System.out.println("Hari Selasa");
                break;
            case 4:
                System.out.println("Hari Rabu");
                break;
            case 5:
                System.out.println("Hari Kamis");
                break;
            case 6:
                System.out.println("Hari Jum\'at");
                break;
            case 7:
                System.out.println("Hari Sabtu");
                break;
            default:
                // default berfungsi sebagai menangani kasus dimana nilai angkahari tidak sesuai dengan case yang tidak ada
                // jika nilai angkahari tidak sesuai dengan case yang ada maka akan mengeksekusi perintah yang ada di dalam sout
                System.out.println("Angka yang anda masukkan tidak tersedia");
                // menampilkan pesan bahwa angka yang anda masukkan tidak tersedia dalam menu
        }

    }
    
}

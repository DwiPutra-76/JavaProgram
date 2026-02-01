package Percabangan;
// folder di mana file java disimpan
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
// untuk memanggil kelas InputStreamReader dari java.io
public class percabanganif_4 {
// berada di dalam file percabnganif_4
    public static void main(String[] args) throws IOException{
    // method pertama yang akan di jalankan saat program di jalankan
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        // membuat objek bufferRearder untuk mengambil input dari user

        System.out.print("Merknya adalah: ");
        // meminta user untuk memasukkan merk celana
        String Merk = input.readLine();
        // memanggil input merk celana dari user

       int ukuran = 0;
       // variabel ukuran bertipe data integer dengan nilai awal 0
       int harga = 0;
       // variabel harga bertipe data integer dengan nilai awal 0

       if (Merk.equals("ABC")) {
        // percabngan if untuk mengecek apakah merk yang di inputkan user adalah "ABC"
        System.out.print("Ukurannya apa: ");
        // meminta user untuk memasukkan ukuran celana
        ukuran = Integer.parseInt(input.readLine());
        // mengambil input ukuran celana dari user dan mengubahnya menjadi tipe data integer

        if (ukuran >= 26 && ukuran <= 30) {
            // percabangan if untuk mengecek apakah ukuran celana berada di antara 26 dan 30 
            harga = 160000;
            // jika ukuran celana berada di antara 26 hingga 30 maka harga cealana adalah 160000
        } else if (ukuran >= 31 && ukuran <= 34) {
            // percabangan if untuk mengecek apakah ukuran celana berada di antara 31 dan 34 
            harga = 180000;
            // jika ukuran celana berda di antara 31 hingga 34 maka harga celana adalah 180000
        }

        System.out.println("Merk: " + Merk);
        // menampilkan merk celana yang diimputkan user
        System.out.println("Ukuran: " + ukuran);
        // menampilkan ukuran celana yang diinputkan user 
        System.out.println("Harga: Rp. " + harga);
        // menampilkan harga celana berdasarkan merk dan ukuran yang diinputkan oleh user

       } else if (Merk.equals("DEF")) {
        // percabngan ekse if untuk mengecek apakah merk yang di inputkan user adalah "DEF"
        System.out.print("Ukurannya apa: ");
        // meminta user memasukkan ukuran celana 
        ukuran = Integer.parseInt(input.readLine());
        // mengambil input ukuran celana dari user dan mengubah nya menjadi tipe data integer

        if (ukuran >= 26 && ukuran <= 30) {
            // percabangan if untuk mengecek apakah ukuran celana berada di antara 26 dan 30 
            harga = 210000;
            // jika ukuran celana berada di antara 26 hingga 30 maka harga cealana adalah 210000
        } else if (ukuran >= 31 && ukuran <= 34 ) {
            // percabangan if untuk mengecek apakah ukuran celana berada di antara 31 dan 34 
            harga = 220000;
            // jika ukuran celana berda di antara 31 hingga 34 maka harga celana adalah 220000
        }

        System.out.println("Merk: " + Merk);
        // menampilkan merk celana yang di inputkan user 
        System.out.println("Ukuran: " + ukuran);
        // menampilkan ukuran celana yang di inputkan user
        System.out.println("Harga: Rp. " + harga);
        // menampilkan harga celana berdasarkan merk dan ukuran yang di inputkan user

    } else {
        System.out.println("Maaf, tidak ada merk yang di inputkan");
        // menampilkan pesan bahwa merk yang diinputkan tidak ada
    }
}
}

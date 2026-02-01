package Percabangan;
// folder di mana file java disimpan
import javax.swing.JOptionPane;
// untuk memanggil kelas JOptionpane dari paket javax.swing
public class percabanganif_6 {
// berada di dalam file percabnganif_6
    public static void main(String[] args) {
    // method pertama yang akan di jalankan saat program di jalankan
        String platnomor = JOptionPane.showInputDialog("Masukkan kode plat nomor kendaraan");
        // untuk memasukkan input kode plat nomer kendaraas user
        switch (platnomor) {
            // percabngan switch untuk mengecek nilai dari variabel platnomor
            case "p":
            // jika nilai dari plat adalah "p" maka akan mengeksekusi perintah yang ada di sout
                System.out.println("Jember, Banyuwangi, Sitobondo");    
                break;
            case "N":
                System.out.println("Lumajang, Probolinggo, Malang, Batu, Pasuruan");    
                break;
            case "L":
                System.out.println("Surabaya");    
                break;
            case "W":
                System.out.println("Gresik, Sidoarjo");    
                break;
            default:
            // default berfungsi sebagai menangani kasus dimana nilai platnomer tidak sesuai dengan case yang tidak ada
                // jika nilai platanomer tidak sesuai dengan case yang ada maka akan mengeksekusi perintah yang ada di dalam sout
                System.out.println("Yang anda inputkan tidak tersedia dalam data kami");
                // menampilkan pesan bahwa angka yang anda masukkan tidak tersedia dalam menu 
        }
    }

}


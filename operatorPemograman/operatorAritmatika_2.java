package operatorPemograman;
// sebuah wadah untuk codingan
import java.io.*;
// yaitu bahasa pemograman input/output
public class operatorAritmatika_2 {
    // seperti mendefinisikan sebuah kelas yang dapat di akses di mana saja   BOKEP
    public static void main(String[] args) throws IOException {
        //seperti langkah awal membuat atau masuk ke program
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        // untuk membaca input dari keyboard dalam bentuk 1 baris
        System.out.print("Inputkan nilai a: ");// mencetak hasil yang telah di perintah
        int a = Integer.parseInt(input.readLine());// untuk membaca input, dan string kerubah ke int dan menyimpan variabel a

        System.out.print("Inputkan nilai b: ");// mencetak hasil yang telah di perintah
        int b = Integer.parseInt(input.readLine());// untuk membaca input, dan string kerubah ke int dan menyimpan variabel b

        System.out.print("Inputkan nilai c: ");// mencetak hasil yang telah di perintah
        int c = Integer.parseInt(input.readLine());// untuk membaca input, dan string kerubah ke int dan menyimpan variabel c
        
        int hasil = a + b * c;// untuk membaca input user, dan memunculkan hasil dari a + b * c
        System.out.println("\nMaka Hasil Perhitangan = " + hasil);// mencetak hasil yang telah di perintah

    }
    
}

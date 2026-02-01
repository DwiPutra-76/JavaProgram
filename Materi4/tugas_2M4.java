package Materi4;
import java.io.*;
public class tugas_2M4 {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("nama sekolah: ");
        String namasekolah = input.readLine();

        System.out.print("jarak rumah ke sekolah: ");
        double jaraktempuh = Double.parseDouble(input.readLine());

        System.out.print("kode plat nomer kendaraan: ");
        char kodeplat = input.readLine().charAt(0);

        System.out.print("anak ke berapa: ");
        int anakke = Integer.parseInt(input.readLine());

        //menampilkan output
        System.out.println("======= Output =======");
        System.out.println("Nama Sekolah: " + namasekolah);
        System.out.println("Jarak Rumah Ke Sekolah: " + jaraktempuh + " km");
        System.out.println("Kode Plat Nomer Kendaraan: " + kodeplat);
        System.out.println("Anak Ke Berapa: " + anakke);
    }
}

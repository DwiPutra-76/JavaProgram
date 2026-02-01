package Materi4;
import java.io.Console;
public class tugas_3M4 {
    public static void main(String[] args) {
        Console input = System.console();

        System.out.print("jenis kelamin: ");
        String jeniskelamin = input.readLine();

        System.out.print("nomor sepatu: ");
        int nosepatu = Integer.parseInt(input.readLine());

        System.out.print("apakah sudah menikah");
        boolean sudahmenikah = Boolean.parseBoolean("input.readLine");

        //menampilkan output
        System.out.println("======= Output =======");
        System.out.println("Jenis Kelamin: " + jeniskelamin);
        System.out.println("Nomor Sepatu: " + nosepatu);
        System.out.println("Sudah Menikah? " + sudahmenikah);

    }
    
}

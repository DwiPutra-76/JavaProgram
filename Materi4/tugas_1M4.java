package Materi4;
import  java.util.Scanner;
public class tugas_1M4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Nama Lengkap: ");
        String nama = input.nextLine();

        System.out.print("usia: ");
        int umur = input.nextInt();

        System.out.print("lahir: ");
        String kotaasal = input.next();

        System.out.print("tinggi badan: ");
        double tinggi = input.nextDouble();

        System.out.println("=======Output=======");
        System.out.println("nama lengkap: " + nama);
        System.out.println("usia: " + umur);
        System.out.println("lahir: " + kotaasal);
        System.out.println("tinggi badan: " + tinggi);
    }
}

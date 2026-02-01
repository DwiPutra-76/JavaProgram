package Materi4;
import javax.swing.JOptionPane;
public class tugas_4M4 {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("nama lengkap");
        String nis = JOptionPane.showInputDialog("NIS");
        int umur = Integer.parseInt(JOptionPane.showInputDialog("umur"));
        String Lahir = JOptionPane.showInputDialog("Kota Kelahiran");
        String tinggi = JOptionPane.showInputDialog("Tinggi Badan"); 
        Boolean menikah = Boolean.parseBoolean(JOptionPane.showInputDialog("Sudah Menikah"));
    
        // menampilkan output
        System.out.println("======= Output =======");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("NIS: " + nis);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Kota Kelahiran: " + Lahir);
        System.out.println("Tinggi Badan: " + tinggi);
        System.out.println("Sudah Menikah: " + menikah);
    }
}

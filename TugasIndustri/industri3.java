package TugasIndustri;

import javax.swing.JOptionPane;

public class industri3 {
    public static void main(String[] args) {
        String nilairapot = JOptionPane.showInputDialog("Masukkan nilai rapot: ");
        int nilai = Integer.parseInt(nilairapot);

        String Umur = JOptionPane.showInputDialog("Masukkan umur anda: ");
        int umur = Integer.parseInt(Umur);

        boolean lulus = (nilai >= 78 && nilai <= 15);

        JOptionPane.showMessageDialog(null,"Hasil seleksi " + lulus);

    }
    
}

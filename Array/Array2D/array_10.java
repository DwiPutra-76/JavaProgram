package Array.Array2D;

public class array_10 {
    public static void main(String[] args) {
        String namaSiswa[] = { "Kenzo Ismail", "Desmon Daffa", "Kayla Isabela", "Khansa Zakira" };
        int nilai[][] = {
            { 80, 90, 62 },
            { 60, 80, 87 },
            { 89, 59, 65 },
            { 77, 75, 50 }
        };

        // menampilkan data dalam bentuk tabel
        System.out.println("| No.\t| Nama\t\t| Nilai1| Nilai2| Nilai3|");
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("| " + (i + 1) + "\t| " + namaSiswa[i] + "\t");
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("| " + nilai[i][j] + "\t");
            }
            System.out.print("|");
            System.out.println();        
        }

        //menghitung rata rata setian siswa
        int totalNilai;
        System.out.println("\n======== Niali Rata Rata ========");
        for (int i = 0; i < nilai.length; i++) { // perulangan untuk baris
            totalNilai = 0;
            System.out.print(namaSiswa[i] + "| ");
            for ( int j = 0; j < nilai[i].length; j++) { // perulangan untuk collom 
                totalNilai += nilai[i][j]; // menghitung total nilai setiap baris
            }
            System.out.println(totalNilai / 3); // menghitung rata rata
        }
    }
    
}
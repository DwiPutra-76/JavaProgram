package Array.ArrayPercobaan;

public class array_percobaan4 {
    public static void main(String[] args) {
        String Siswa[][] = {
            { "Annisa Istiqomah", "1002", "anisa@gmail.com"},
            { "Afrizal Hirmawan", "1003", "afrizal@gmail.com"},
            { "Riyan Pratama", "1004", "riyan@gmail.com"},
            { "Andhika wahyu", "1005", "andhika@gmail.com"}
        };

        for (int i = 0; i < Siswa.length; i++) {
            for (int j = 0; j < Siswa[i].length; j++) {
                System.out.print(Siswa[i][j] + "\t\t");
            }
            System.out.println();
        } 
    }
}

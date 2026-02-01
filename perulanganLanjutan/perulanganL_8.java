package perulanganLanjutan;

public class perulanganL_8 {
    public static void main(String[] args) {
        // loop baris 1-5
        for (int i = 1; i <= 5; i++) {
            // loop kolom 1-5
            for (int j = 1; j <= 5; j++) {
                // menambah baris baru
                System.out.print(i * j + "\t");
                
            }
            // menambah garis baru
            System.out.println();
        }
    }
    
}

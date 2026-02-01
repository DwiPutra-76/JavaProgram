package Array.ArrayPercobaan;

public class array_percobaan3 {
    public static void main(String[] args) {
        String onePiece[][] = new String[3][2];

        // mendeklarasikan data pada garis index 0
        onePiece[0][0] = "Mongkey D Luffy";
        onePiece[0][1] = "Roronoa Zoro";
        

        // mendeklarasikan data pada garis index 1
        onePiece[1][0] = "Gol D Roger";
        onePiece[1][1] = "Vinsmoke sanji";

        // mendeklarasikan data pada garis index 2
        onePiece[2][0] = "Nami";
        onePiece[2][1] = "Akagami Shanks";

        for (int i = 0; i < onePiece.length; i++) {
            for (int j = 0; j < onePiece[i].length; j++) {
                System.out.println(onePiece[i][j] + " ");
            }
            System.out.println("");
        }
    }
}

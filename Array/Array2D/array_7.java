package Array.Array2D;

public class array_7 {
    public static void main(String[] args) {
        String handphone[][] = {
            { "Xiomi", "POCO M3", "1850000"},
            { "Oppo", "Reno 6", "4299000"},
            { "Vivo", "Y2", "163500"},
            { "Oppo", "A15", "16185000"},
            { "Samsung", "Galaxy A12", "1990000"}
        };

        System.out.println("Beriku Data Stok Handphone di HUMMACELL: ");
        for (int i = 0; i < handphone.length; i++) {
            System.out.println("\nData Handphone ke-" + (i + 1));
            System.out.println("Merk: " + handphone [i][0]);
            System.out.println("Tipe: " + handphone [i][1]);
            System.out.println("Harga: " + handphone [i][2]);
        }
    }
}

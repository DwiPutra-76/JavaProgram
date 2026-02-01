package Array.ArrayList;

import java.util.ArrayList;

public class array_14 {
    public static void main(String[] args) {
        ArrayList<String> namaTokoh = new ArrayList<>();

        namaTokoh.add("Steve Jobs");
        namaTokoh.add("Bill Gates");
        namaTokoh.add("Mark Zuckerberg");
        namaTokoh.add("Elon Mask");

        System.out.println("Daftar Nama Tokoh Teknologi:");
        for (int i = 0; i < namaTokoh.size(); i++) {
            System.out.println((i + 1) + ". " + namaTokoh.get(i));
        }

        namaTokoh.remove("Bill Gates");
        System.out.println("Daftar Nama Tokoh Teknologi Stelah Dihapus:");
        for (int i = 0; i < namaTokoh.size(); i++) {
            System.out.println((i + 1 ) + ". " + namaTokoh.get(i));
            
        }
    }
}

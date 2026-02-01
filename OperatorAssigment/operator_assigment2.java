package OperatorAssigment;

import javax.swing.JOptionPane;

public class operator_assigment2 {
    public static void main(String[] args) {
        int Sirup = 5;
        int Detergen = 6;
        int Mie = 10;

        Sirup += Integer.parseInt(JOptionPane.showInputDialog("Berapa jumlah sirup yang datang?"));
        Detergen += Integer.parseInt(JOptionPane.showInputDialog("Berapa jumlah Detergen yang datang"));
        Mie += Integer.parseInt(JOptionPane.showInputDialog("Berapa jumlah Mie yang datang"));

        System.out.println("Berikut ini daftar stok barang yang ada di toko");
        System.out.println("Sirup: " + Sirup + " Botol");
        System.out.println("Detergen: " + Detergen + " Bungkus");
        System.out.println("Mie Instan: " + Mie + " Bungkus");
    }
    
}

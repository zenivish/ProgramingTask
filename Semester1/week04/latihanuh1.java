package week04;

import java.util.Scanner;
public class latihanuh1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //variabel data
        String namaPelanggan;
        String namaBarang;
        int jumlahBarang;
        int hargaBarang;
        int totalHarga;
        Double diskon = 0.15;

        //input data
        System.out.print("Masukkan nama pelanggan: ");
        namaPelanggan = sc.next();
        System.out.println("masukkan nama barang;");
        namaBarang = sc.next();
        System.out.println("masukkan jumlah barang;");
        jumlahBarang = sc.nextInt();
        System.out.println("masukkan harga barang;");
        hargaBarang = sc.nextInt();

        //calculate
        totalHarga = hargaBarang * jumlahBarang - (int) (hargaBarang * jumlahBarang * diskon);

        //output
        System.out.println("Nama Pelanggan\t\t: " + namaPelanggan);
        System.out.println("Nama Barang\t\t: " + namaBarang);
        System.out.println("Jumlah Barang\t\t: " + jumlahBarang);
        System.out.println("Harga Barang\t\t: Rp " + hargaBarang);
        System.out.println("Total Harga\t\t: Rp " + totalHarga);

        sc.close();

    }
    
}

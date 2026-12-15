package week04;

//waktu tempuh dan biaya bensin
import java.util.Scanner;
public class LatihanUh2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //variabel data
        int jarakTempuhM;
        double jarakTempuhKm;
        int hargaPertamak = 16000;
        int konsumsiBBM;
        double totalBiayaBBM;
        double totalWaktuTempuh;
        int rataRataKecepatan;


        //input data
        System.out.print("Masukkan jarak tempuh (m): ");
        jarakTempuhM = sc.nextInt();
        System.out.print("Masukkan Rata-rata kecepatan (km/jam): ");
        rataRataKecepatan = sc.nextInt();

        //calculate
        jarakTempuhKm = jarakTempuhM / 1000;
        konsumsiBBM = (int) jarakTempuhKm / 10;
        totalBiayaBBM = konsumsiBBM * hargaPertamak;
        totalWaktuTempuh = jarakTempuhKm / rataRataKecepatan;

        //output
        System.out.println("\t=PENGHITUNG MAZZEH KIW KIW ICIKIWIR=");
        System.out.println("Jarak Tempuh (KM)\t\t :" + jarakTempuhKm);
        System.out.println("Rata Rata Kecepatan (Km/jam)\t :" + rataRataKecepatan);
        System.out.println("Total Waktu Tempuh\t\t :" + totalWaktuTempuh);
        System.out.println("Total Biaya BBM\t\t\t :" + totalBiayaBBM);
        System.out.println("\t==LAPORAN DITERIMA BOSKYUH==");

        sc.close();


    }
    
}
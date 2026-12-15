package week04;

//Mohammad Wisnu
//264107020193
import java.util.Scanner;
public class AtlitWisnu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //data type,
        int durasiMin, beratBadanKg, altitudeM, targetKalori;
        double kaloriL, kaloriB, kaloriS, totalKalori, kecepatanKmh;
        double averageKaloriL, averageKaloriB, averageKaloriS, kaloriLAchived, kaloriBAchived, kaloriSAchived;
        double lari = 0.05;
        double berenang = 0.04;
        double bersepeda = 0.03;
        // ini untuk mendeklarasikan tipe data int untuk bilangan bulat dan double untuk bilangan desimal

        //input data
        System.out.println("Masukkan berat badan anda (Kg):");
        beratBadanKg = sc.nextInt();
        System.out.println("Masukkan target kalori harian anda :");
        targetKalori = sc.nextInt();
        System.out.println("Masukkan durasi latihan anda (Min) :");
        durasiMin = sc.nextInt();
        System.out.println("Masukkan jarak tempuh (M) :");
        altitudeM = sc.nextInt();
        System.out.println("Masukkan rata-rata kecepatan anda (KMh) ");
        kecepatanKmh = sc.nextInt();
        //langkah ini untuk menerima input dari pengguna dengan menggunakan sc.next
        
        //calculate
        kaloriL = (durasiMin * lari * beratBadanKg) + (kecepatanKmh * 0.5) + (altitudeM * 0.01);
        averageKaloriL = kaloriL / durasiMin;
        kaloriLAchived = kaloriL / targetKalori * 100; 
        kaloriB = (durasiMin * berenang * beratBadanKg) + (kecepatanKmh * 0.5) + (altitudeM * 0.01);
        averageKaloriB = kaloriB / durasiMin;
        kaloriBAchived = kaloriB / targetKalori * 100; 
        kaloriS = (durasiMin * bersepeda * beratBadanKg) + (kecepatanKmh * 0.5) + (altitudeM * 0.01);
        averageKaloriS = kaloriS / durasiMin;
        kaloriSAchived = kaloriS / targetKalori * 100; 
        totalKalori = kaloriL + kaloriB + kaloriS;
        //langkah ini untuk melakukan perhitungan dari kalori per jenis olahraga, rata rata kalori yang terbakar, dan lain lain

        //output
        System.out.println("==== BIODATA ====");
        System.out.println("Berat badan anda(Kg)\t\t\t :" + beratBadanKg);
        System.out.println("Target kalori harian(Kcal)\t\t :" + targetKalori);
        System.out.println("=== LATIHAN BERLARI ===");
        System.out.println("Kalori yang terbakar latihan latihan lari\t :" + kaloriL);
        System.out.println("Rataa-rata kalori yang terbakar latihan lari\t :" + averageKaloriL);
        System.out.println("Target kalori harian \t\t\t\t :" + kaloriLAchived  );
        System.out.println("=== LATIHAN BERENANG ===");
        System.out.println("Kalori yang terbakar latihan latihan berenang\t :" + kaloriB);
        System.out.println("Rata-rata kalori yang terbakar latihan berenang  :" + averageKaloriB);
        System.out.println("Target kalori harian \t\t\t\t :" + kaloriBAchived  );
        System.out.println("=== LATIHAN BERSEPEDA ===");
        System.out.println("Kalori yang terbakar latihan latihan bersepeda\t :" + kaloriS);
        System.out.println("Rata-rata kalori yang terbakar latihan bersepeda :" + averageKaloriS);
        System.out.println("Target kalori harian \t\t\t\t :" + kaloriSAchived +"%" );
        System.out.println("Total Kalori dari yang terbakar :" + totalKalori  );
        //ini digunakan untuk menanpilkan output ke layar

        sc.close();
        //ini unntuk menutup penerimaan dynamic input
        
    }
}

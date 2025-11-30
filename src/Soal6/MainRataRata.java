package Soal6;

public class MainRataRata {

    public static void main(String[] args) {
        double[] data1 = {85, 90, 78};
        double[] data2 = {70, 80, 90, 100};
        
        // Langsung buat object di main
        RataRata r1 = new RataRata(data1);
        RataRata r2 = new RataRata(data2);
        
        System.out.println("=== PROGRAM RATA-RATA ===");
        
        r1.tampilData();
        System.out.println("Rata-rata = " + r1.hitungRata());
        
        System.out.println();
        
        r2.tampilData();
        System.out.println("Rata-rata = " + r2.hitungRata());
    }
    
}

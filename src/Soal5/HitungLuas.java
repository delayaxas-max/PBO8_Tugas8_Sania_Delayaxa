package Soal5;

public class HitungLuas {
    public static double cariLuas(Bidang b) {
        return b.hitungLuas();
    }
    
    public static double totalLuas(Bidang[] semua) {
        double total = 0;
        for (int i = 0; i < semua.length; i++) {
            total = total + semua[i].hitungLuas();
        }
        return total;
    }
}

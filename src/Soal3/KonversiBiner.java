package Soal3;

public class KonversiBiner {
    int angka;
    
    public KonversiBiner(int a) {
        angka = a;
    }
    
    public String jadiBiner() {
        String biner = "";
        int sisa;
        int temp = angka;
        
        while (temp > 0) {
            sisa = temp % 2;
            biner = sisa + biner;
            temp = temp / 2;
        }
        
        return biner;
    }
}  
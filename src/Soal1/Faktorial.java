package Soal1;

public class Faktorial {
    int angka;
    
    public Faktorial(int a) {
        angka = a;
    }
    
    public long hitung() {
        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil = hasil * i;
        }
        return hasil;
    }
}

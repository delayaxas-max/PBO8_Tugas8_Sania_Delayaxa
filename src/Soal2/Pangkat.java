package Soal2;

public class Pangkat {
    int bilangan;
    int pangkat;
    
    public Pangkat(int b, int p) {
        bilangan = b;
        pangkat = p;
    }
    
    public double hitung() {
        double hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * bilangan;
        }
        return hasil;
    }
}
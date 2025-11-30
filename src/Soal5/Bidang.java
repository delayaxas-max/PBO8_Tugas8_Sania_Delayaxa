package Soal5;

public class Bidang {
    String nama;
    double panjang;
    double lebar;
    
    public Bidang(String n, double p, double l) {
        nama = n;
        panjang = p;
        lebar = l;
    }
    
    public double hitungLuas() {
        return panjang * lebar;
    }
}
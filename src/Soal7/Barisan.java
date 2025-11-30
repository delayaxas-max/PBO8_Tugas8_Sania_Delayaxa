package Soal7;

public class Barisan {
    int[] angka;  
    
    public Barisan(int[] a) {
        angka = a;  
    }
    
    public void buatBarisan(int rasio) {
        for (int i = 1; i < angka.length; i++) {
            angka[i] = angka[i-1] * rasio;  
        }
    }
    
    public void tampil() {
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i] + " ");
        }
        System.out.println();
    }
}

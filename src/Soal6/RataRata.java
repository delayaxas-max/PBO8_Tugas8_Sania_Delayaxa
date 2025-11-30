package Soal6;

public class RataRata {
    double[] nilai;
    int banyak;
    
    public RataRata(double[] n) {
        nilai = n;
        banyak = n.length;
    }
    
    public double hitungRata() {
        double total = 0;
        for (int i = 0; i < banyak; i++) {
            total = total + nilai[i];
        }
        return total / banyak;
    }
    
    public void tampilData() {
        System.out.print("Data: ");
        for (int i = 0; i < banyak; i++) {
            System.out.print(nilai[i] + " ");
        }
        System.out.println();
    }
}

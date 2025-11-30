package Soal2;

public class MainPangkat {

    public static void main(String[] args) {
        Pangkat p1 = new Pangkat(2, 3);
        Pangkat p2 = new Pangkat(5, 2);
        
        System.out.println("2 pangkat 3 = " + p1.hitung());
        System.out.println("5 pangkat 2 = " + p2.hitung());
    }
}
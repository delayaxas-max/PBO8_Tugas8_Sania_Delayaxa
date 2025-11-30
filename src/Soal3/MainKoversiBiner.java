package Soal3;

public class MainKoversiBiner {

    public static void main(String[] args) {
        KonversiBiner b1 = new KonversiBiner(10);
        KonversiBiner b2 = new KonversiBiner(25);
        
        System.out.println("10 biner = " + b1.jadiBiner());
        System.out.println("25 biner = " + b2.jadiBiner());
    }
}
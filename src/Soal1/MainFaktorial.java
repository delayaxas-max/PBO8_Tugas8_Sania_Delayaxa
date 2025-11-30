package Soal1;

public class MainFaktorial {

    public static void main(String[] args) {
        System.out.println("=== PROGRAM FAKTORIAL ===");
        Faktorial f1 = new Faktorial(5);
        Faktorial f2 = new Faktorial(7);
        
        System.out.println("5! = " + f1.hitung());
        System.out.println("7! = " + f2.hitung());
    }
    
}

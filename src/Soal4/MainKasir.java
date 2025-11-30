package Soal4;

public class MainKasir {

    public static void main(String[] args) {
        Kasir k1 = new Kasir(25000);
        Kasir k2 = new Kasir(15000, 3);
        Kasir k3 = new Kasir(50000, 2, 10);
        
        k1.print();
        k2.print();
        k3.print();
    }
    
}

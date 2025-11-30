package Soal7;

public class MainBarisan {

    public static void main(String[] args) {
        int[] data = new int[5];
        data[0] = 6;
        
        System.out.print("SEBELUM: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
        
        Barisan b = new Barisan(data);
        
        b.buatBarisan(2);  
        
        System.out.print("SESUDAH: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");  
        }
        System.out.println();
    }
}

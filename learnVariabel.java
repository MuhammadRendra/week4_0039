import java.util.Scanner;

public class learnVariabel{
    public static void main(String[] args) {
        
        int umur;
        String nama;

        Scanner newScanner = new Scanner(System.in);


        System.out.println("Masukkan umur");
        umur= newScanner.nextInt();
        System.out.println("Masukkan nama");
        nama= newScanner.nextLine();
    }
}
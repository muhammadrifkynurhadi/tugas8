package no1pertemuan8;
import java.util.Scanner;
public class No1Pertemuan8 {
    
    public static long hitungFaktorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Bilangan tidak boleh negatif.");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan : ");

        if (input.hasNextInt()) {
            int bilangan = input.nextInt();

            try {
                long faktorial = hitungFaktorial(bilangan);
                System.out.println("\nNilai faktorial dari " + bilangan + "! adalah: " + faktorial);
            } catch (IllegalArgumentException e) {
                System.out.println("\nKesalahan: " + e.getMessage());
            }
        } else {
            System.out.println("\nInput tidak valid.");
        }
        
    }
}
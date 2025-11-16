package p3scanner;

import java.util.Scanner; // import library class Scanner

public class menggunakanScanner {
    public static void main(String[] args) {
        try (Scanner inputnya = new Scanner(System.in)) { // try-with-resources closes scanner
            System.out.print("Masukkan nama Anda: ");
            String nama = inputnya.nextLine(); // membaca input string
            System.out.println();
            System.out.println("nama Anda adalah: " + nama);
        }
    }
}

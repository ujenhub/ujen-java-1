package scanner;

import java.util.Scanner;
public class Vendingmachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("====MESIN MINUMAN====");
        System.out.println("Pilihan Minuman");
        System.out.println("A. Kopi");
        System.out.println("B. Teh");
        System.out.println("C. Jus Jeruk");
        System.out.println("D. Air Mineral");

        System.out.print("Masukkan Pilihan Anda (A-D): ");
        char pilihan = input.next().toUpperCase().charAt(0); 
        switch (pilihan) {
            case 'A':
                System.out.println("Anda memilih Kopi");
                break;
            case 'B':
                System.out.println("Anda memilih Teh");
                break;
            case 'C':
                System.out.println("Anda memilih Jus Jeruk");
                break;
            case 'D':
                System.out.println("Anda memilih Air Mineral");
                break;
            default:
                System.out.println("Pilihan tidak Valid. Silahkan pilih (A-D)");
        }

        input.close();
    }
}



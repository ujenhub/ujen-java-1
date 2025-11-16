package p3scanner;

import java.util.Scanner;

public class Scanner2 {
    public static void main(String[] args) {
        try (Scanner myinput = new Scanner(System.in)) {
            System.out.print("Masukkan nama Anda: ");
            String name = myinput.nextLine();

            System.out.print("Masukkan Usia Anda: ");
            int age = myinput.nextInt();

            System.out.print("Masukkan Gaji Anda: ");
            double salary = myinput.nextDouble();

            System.out.println("Nama : " + name);
            System.out.println("Usia : " + age);
            System.out.println("Gaji : " + salary);
        }
    }
}

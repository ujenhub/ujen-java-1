import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class KantinUniversitas {

    private static final String[] MENU_MAKANAN = {
        "Nasi Goreng",
        "Mie Goreng",
        "Ayam Bakar",
        "Sate Ayam",
        "Soto Ayam"
    };

    private static final int[] HARGA_MAKANAN = {
        15000,
        12000,
        20000,
        18000,
        14000
    };

    private static final String[] MENU_MINUMAN = {
        "Es Teh",
        "Es Jeruk",
        "Kopi",
        "Jus Alpukat",
        "Air Mineral"
    };

    private static final int[] HARGA_MINUMAN = {
        5000,
        6000,
        7000,
        10000,
        4000
    };

    public static void main(String[] args) {
        Locale locale = Locale.forLanguageTag("id-ID");
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== KANTIN UNIVERSITAS PAMULANG =====");
        System.out.println();

        tampilkanMenu(locale, "MENU MAKANAN", MENU_MAKANAN, HARGA_MAKANAN);
        List<Integer> pilihanMakanan = mintaPilihan(scanner, "makanan", MENU_MAKANAN.length);

        System.out.println();

        tampilkanMenu(locale, "MENU MINUMAN", MENU_MINUMAN, HARGA_MINUMAN);
        List<Integer> pilihanMinuman = mintaPilihan(scanner, "minuman", MENU_MINUMAN.length);

        cetakRingkasan(locale, pilihanMakanan, pilihanMinuman);

        scanner.close();
    }

    private static void tampilkanMenu(Locale locale, String judul, String[] menu, int[] harga) {
        System.out.println("===== " + judul + " =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf(locale, "%d. %s - Rp%,d%n", i + 1, menu[i], harga[i]);
        }
    }

    private static List<Integer> mintaPilihan(Scanner scanner, String jenisMenu, int panjangMenu) {
        int jumlahPilihan = bacaAngkaPositif(scanner,
                "Berapa banyak " + jenisMenu + " yang ingin dipesan? ", 0, 100);

        List<Integer> pilihan = new ArrayList<>();
        for (int i = 0; i < jumlahPilihan; i++) {
            int nomorPilihan = bacaAngkaPositif(scanner,
                    "Masukkan nomor " + jenisMenu + " yang dipilih (" + (i + 1) + "/" + jumlahPilihan + "): ",
                    1, panjangMenu);
            pilihan.add(nomorPilihan - 1);
        }
        return pilihan;
    }

    private static int bacaAngkaPositif(Scanner scanner, String pesan, int batasBawah, int batasAtas) {
        while (true) {
            System.out.print(pesan);
            try {
                int angka = scanner.nextInt();
                scanner.nextLine();

                if (angka < batasBawah || angka > batasAtas) {
                    System.out.printf(
                            "Input harus berada di antara %d dan %d. Silakan coba lagi.%n",
                            batasBawah, batasAtas);
                    continue;
                }
                return angka;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid. Harap masukkan angka.");
                scanner.nextLine();
            }
        }
    }

    private static void cetakRingkasan(Locale locale, List<Integer> pilihanMakanan, List<Integer> pilihanMinuman) {
        int total = 0;

        System.out.println();
        System.out.println("===== PESANAN ANDA =====");
        if (pilihanMakanan.isEmpty()) {
            System.out.println("Makanan yang dipilih:");
            System.out.println("- Tidak ada makanan yang dipilih");
        } else {
            System.out.println("Makanan yang dipilih:");
            for (int indeks : pilihanMakanan) {
                System.out.printf(locale, "- %s (Rp%,d)%n", MENU_MAKANAN[indeks], HARGA_MAKANAN[indeks]);
                total += HARGA_MAKANAN[indeks];
            }
        }

        if (pilihanMinuman.isEmpty()) {
            System.out.println("Minuman yang dipilih:");
            System.out.println("- Tidak ada minuman yang dipilih");
        } else {
            System.out.println("Minuman yang dipilih:");
            for (int indeks : pilihanMinuman) {
                System.out.printf(locale, "- %s (Rp%,d)%n", MENU_MINUMAN[indeks], HARGA_MINUMAN[indeks]);
                total += HARGA_MINUMAN[indeks];
            }
        }

        System.out.printf(locale, "Total Harga: Rp%,d%n", total);
    }
}


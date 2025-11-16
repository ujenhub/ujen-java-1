import java.util.Scanner;

public class Soal2InputPinjaman {
    private static final String[] BUKU = {
        "Basic Pemrograman Java",
        "Rekayasa Web",
        "Sistem Operasi",
        "Infrastruktur IT",
        "Basis Data"
    };

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=======================================");
            System.out.println(" INPUT PEMINJAMAN BUKU");
            System.out.println("=======================================");
            System.out.print("Nama Peminjam: ");
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                nama = "Anonim";
            }

            System.out.println();
            System.out.println("Daftar Buku Tersedia:");
            for (int i = 0; i < BUKU.length; i++) {
                System.out.printf("%d. %s%n", i + 1, BUKU[i]);
            }

            System.out.println();
            System.out.print("Berapa jenis buku yang ingin dipinjam? ");
            int jumlahJenis = bacaInt(scanner, 1, BUKU.length);

            String[] pilihanBuku = new String[jumlahJenis];
            int[] jumlahEksemplar = new int[jumlahJenis];
            int totalBuku = 0;

            for (int i = 0; i < jumlahJenis; i++) {
                System.out.printf("%nPilih nomor buku ke-%d: ", i + 1);
                int nomorBuku = bacaInt(scanner, 1, BUKU.length);
                pilihanBuku[i] = BUKU[nomorBuku - 1];

                System.out.print("Jumlah Eksemplar: ");
                int eksemplar = bacaInt(scanner, 1, 100);
                jumlahEksemplar[i] = eksemplar;
                totalBuku += eksemplar;
            }

            System.out.println();
            System.out.println("=======================================");
            System.out.printf("Ringkasan Peminjaman (%s)%n", nama);
            System.out.println("=======================================");
            for (int i = 0; i < jumlahJenis; i++) {
                System.out.printf("%d. %s (%d buku)%n", i + 1, pilihanBuku[i], jumlahEksemplar[i]);
            }
            System.out.printf("Total Buku : %d buku%n", totalBuku);
        }
    }

    private static int bacaInt(Scanner scanner, int min, int max) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int nilai = Integer.parseInt(input);
                if (nilai < min || nilai > max) {
                    System.out.printf("Masukkan angka antara %d sampai %d: ", min, max);
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid, masukkan angka: ");
            }
        }
    }
}

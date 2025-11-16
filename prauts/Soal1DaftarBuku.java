 
import java.util.Scanner;

public class Soal1DaftarBuku {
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
            System.out.println(" PERPUSTAKAAN UNIVERSITAS PAMULANG");
            System.out.println("=======================================");
            System.out.print("Nama Peminjam: ");
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                nama = "Anonim";
            }

            System.out.println();
            System.out.printf("Halo %s, berikut daftar buku yang tersedia:%n", nama);
            for (int i = 0; i < BUKU.length; i++) {
                System.out.printf("%d. %s%n", i + 1, BUKU[i]);
            }
            System.out.println();
            System.out.print("Masukkan nomor buku yang ingin dipinjam (0 untuk batal): ");
            int pilihan = scanner.hasNextInt() ? scanner.nextInt() : -1;
            if (pilihan == 0) {
                System.out.println("Tidak ada buku yang dipilih.");
            } else if (pilihan > 0 && pilihan <= BUKU.length) {
                System.out.printf("Anda memilih: %s%n", BUKU[pilihan - 1]);
            } else {
                System.out.println("Nomor buku tidak valid.");
            }
        }
    }
}

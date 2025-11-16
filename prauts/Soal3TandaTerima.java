import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Soal3TandaTerima {
    private static final String[] BUKU = {
        "Basic Pemrograman Java",
        "Rekayasa Web",
        "Sistem Operasi",
        "Infrastruktur IT",
        "Basis Data"
    };

    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=======================================");
            System.out.println(" TANDA TERIMA PEMINJAMAN BUKU");
            System.out.println(" PERPUSTAKAAN UNIVERSITAS PAMULANG");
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

            int[] jumlahPerBuku = new int[BUKU.length];
            for (int i = 0; i < jumlahJenis; i++) {
                System.out.printf("%nPilih nomor buku ke-%d: ", i + 1);
                int nomorBuku = bacaInt(scanner, 1, BUKU.length);
                System.out.print("Jumlah Eksemplar: ");
                int eksemplar = bacaInt(scanner, 1, 100);
                jumlahPerBuku[nomorBuku - 1] += eksemplar;
            }

            System.out.println();
            System.out.print("Masukkan tanggal pinjam (dd-MM-yyyy): ");
            LocalDate tanggalPinjam = bacaTanggal(scanner);

            System.out.print("Lama pinjam (hari): ");
            int lamaPinjam = bacaInt(scanner, 1, 365);
            LocalDate tanggalKembali = tanggalPinjam.plusDays(lamaPinjam);

            int totalBuku = 0;
            for (int jumlah : jumlahPerBuku) {
                totalBuku += jumlah;
            }

            System.out.println();
            System.out.println("=======================================");
            System.out.printf("Nama Peminjam : %s%n", nama);
            System.out.printf("Tanggal Pinjam: %s%n", FORMAT_TANGGAL.format(tanggalPinjam));
            System.out.printf("Tanggal Kembali: %s%n", FORMAT_TANGGAL.format(tanggalKembali));
            System.out.println("---------------------------------------");
            System.out.println("Daftar Buku yang Dipinjam:");

            int nomorUrut = 1;
            for (int i = 0; i < jumlahPerBuku.length; i++) {
                if (jumlahPerBuku[i] > 0) {
                    System.out.printf("%d. %s (%d buku)%n", nomorUrut++, BUKU[i], jumlahPerBuku[i]);
                }
            }
            System.out.println("---------------------------------------");
            System.out.printf("Total Buku : %d buku%n", totalBuku);
            System.out.println("=======================================");
            System.out.println("Harap buku dikembalikan tepat waktu.");
            System.out.println("Terima kasih telah menggunakan layanan kami.");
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

    private static LocalDate bacaTanggal(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, FORMAT_TANGGAL);
            } catch (DateTimeParseException e) {
                System.out.print("Format tanggal salah, gunakan dd-MM-yyyy: ");
            }
        }
    }
}

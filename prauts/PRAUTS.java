import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class PRAUTS {
    // Koleksi buku di perpustakaan
    private static final String[] BUKU = {
        "Basic Pemrograman Java",
        "Rekayasa Web",
        "Sistem Operasi",
        "Infrastruktur IT",
        "Basis Data"
    };

    // untuk menampilkan dan membaca tanggal
    private static final DateTimeFormatter FORMAT_TANGGAL =
        DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            tampilkanHeader();

            System.out.print("Nama Peminjam: "); // input identitas peminjam
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                nama = "Anonim";
            }

            System.out.println();
            System.out.println("Daftar Buku Tersedia:"); // tampilkan pilihan buku
            for (int i = 0; i < BUKU.length; i++) {
                System.out.printf("%d. %s%n", i + 1, BUKU[i]);
            }

            System.out.println();
            System.out.print("Berapa jenis buku yang ingin dipinjam? "); // batas jenis buku
            int jumlahJenis = bacaInt(scanner, 1, BUKU.length);

            int[] jumlahPerBuku = new int[BUKU.length]; // total eksemplar per judul
            for (int i = 0; i < jumlahJenis; i++) { // input pilihan buku dan jumlahnya
                System.out.printf("%nPilih nomor buku ke-%d: ", i + 1);
                int nomorBuku = bacaInt(scanner, 1, BUKU.length);

                System.out.print("Jumlah Eksemplar: ");
                int eksemplar = bacaInt(scanner, 1, 100);

                jumlahPerBuku[nomorBuku - 1] += eksemplar;
            }

            System.out.println();
            System.out.print("Masukkan tanggal pinjam (dd-MM-yyyy): "); // input tanggal pinjam
            LocalDate tanggalPinjam = bacaTanggal(scanner);

            System.out.print("Lama pinjam (hari): "); // tentukan durasi pinjam
            int lamaPinjam = bacaInt(scanner, 1, 365);
            LocalDate tanggalKembali = tanggalPinjam.plusDays(lamaPinjam); // hitung tanggal kembali

            cetakRingkasan(nama, tanggalPinjam, tanggalKembali, jumlahPerBuku);
        }
    }

    private static void tampilkanHeader() {
        System.out.println("=======================================");
        System.out.println(" TANDA TERIMA PEMINJAMAN BUKU");
        System.out.println(" PERPUSTAKAAN UNIVERSITAS PAMULANG");
        System.out.println("=======================================");
    }

    private static void cetakRingkasan(
        String nama,
        LocalDate tanggalPinjam,
        LocalDate tanggalKembali,
        int[] jumlahPerBuku
    ) {
        int totalBuku = 0; // jumlah seluruh eksemplar yang dipinjam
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

        int nomor = 1;
        for (int i = 0; i < jumlahPerBuku.length; i++) {
            if (jumlahPerBuku[i] > 0) {
                System.out.printf(
                    "%d. %s (%d buku)%n",
                    nomor++,
                    BUKU[i],
                    jumlahPerBuku[i]
                );
            }
        }

        System.out.println("---------------------------------------");
        System.out.printf("Total Buku : %d buku%n", totalBuku);
        System.out.println("=======================================");
        System.out.println("Harap buku dikembalikan tepat waktu.");
        System.out.println("Terima kasih telah menggunakan layanan kami.");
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

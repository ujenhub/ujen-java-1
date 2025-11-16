import java.util.Scanner;  // Mengimpor Scanner untuk input

public class NilaiHurufSwitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); // Membuat objek input

        System.out.print("Masukkan nilai (0-100): ");
        int nilai = in.nextInt(); // Membaca nilai dari pengguna

        // Validasi input agar tetap dalam rentang 0–100
        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai harus dalam rentang 0–100.");
            in.close();
            return;
        }

        char huruf; // Menyimpan hasil nilai huruf
        int puluhan = nilai / 10; // Membagi nilai jadi puluhan (0–10)

        // Menentukan nilai huruf dengan switch-case
        switch (puluhan) {
            case 10:
            case 9:  // 90–100
                huruf = 'A';
                break;
            case 8:  // 80–89 → dibagi dua
                huruf = (nilai >= 85) ? 'A' : 'B';
                break;
            case 7:  // 70–79
                huruf = 'B';
                break;
            case 6:  // 60–69
                huruf = 'C';
                break;
            case 5:
            case 4:  // 40–59
                huruf = 'D';
                break;
            default: // 0–39
                huruf = 'E';
        }

        // Menampilkan hasil akhir
        System.out.println("Nilai huruf: " + huruf);
        in.close(); // Menutup Scanner
    }
}


//operator ternary digunakan untuk membedakan nilai 80–84 dan 85–89.
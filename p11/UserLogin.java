import java.util.Scanner;

public class UserLogin {
    private static final String USERNAME_BENAR = "admin";
    private static final String PASSWORD_BENAR = "12345";

    private final String username;
    private final String password;
    private final boolean sukses;

    public UserLogin(Scanner scanner) {
        System.out.print("Masukkan Username: ");
        this.username = scanner.nextLine().trim();

        System.out.print("Masukkan Password: ");
        this.password = scanner.nextLine().trim();

        this.sukses = validasi(username, password);
        tampilkanHasil();
    }

    public UserLogin(String username, String password) {
        this.username = username;
        this.password = password;
        this.sukses = validasi(username, password);
        tampilkanHasil();
    }

    private boolean validasi(String username, String password) {
        return USERNAME_BENAR.equals(username) && PASSWORD_BENAR.equals(password);
    }

    private void tampilkanHasil() {
        if (sukses) {
            System.out.printf("Login berhasil! Selamat datang, %s.%n", username);
            System.out.println("Akses diberikan ke sistem.");
            return;
        }

        System.out.println("Login gagal! Username atau password salah.");
        System.out.println("Akses ditolak. Silakan coba lagi.");
    }

    public boolean isSukses() {
        return sukses;
    }

}

import java.util.Scanner;

public class MainUserLogin {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new UserLogin(scanner);
        }
    }
}

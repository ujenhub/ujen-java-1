public class ExNestedloop {
    public static void main(String[] args) {
        // loop pertama
        for (int i = 1; i <= 3; i++) {
            // loop kedua (didalam loop pertama)
            for (int j = 1; j <= 3; j++) {
                System.out.println("i: " + i + ", j: " + j);
            }
        }
    }
}

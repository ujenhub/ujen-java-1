public class DeretAritmatika {
    public static void main(String[] args) {
        int a = 1;    // suku pertama
        int b = 3;    // beda
        int n = 115;  // suku ke-115 yang dicari

        int suku = a;
        for (int i = 2; i <= n; i++) {
            suku += b;
        }

        System.out.println("Suku ke-" + n + " adalah: " + suku);
    }
}
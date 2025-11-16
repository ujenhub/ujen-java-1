public class LoopAritmatika {
    public static void main(String[] args) {
        int a = 1;   // suku pertama
        int b = 3;   // beda
        int n = 115; // suku ke-115

        int suku = a; // nilai awal

        for (int i = 1; i < n; i++) {
            suku += b; // setiap loop tambahkan beda
        }

        System.out.println("Suku ke-" + n + " adalah: " + suku);
    }
}





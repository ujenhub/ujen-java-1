public class JumlahBilangan {
    public static void main(String[] args) {
        int jumlah = 0;              // variabel untuk menampung hasil penjumlahan

        for (int i = 1; i <= 15; i++) {
            jumlah += i;             // setiap iterasi menambahkan nilai i ke jumlah
        }

        System.out.println("Jumlah bilangan 1 sampai 15 = " + jumlah);
        System.out.println("=== Code Execution Successful ===");
    }
}


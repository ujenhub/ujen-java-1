public class DeretAritmatika2 {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Pemakaian: java TUGAS.DeretAritmatika2 <suku_pertama> <beda> <jumlah_suku>");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int n = Integer.parseInt(args[2]);

        int suku = a;
        for (int i = 1; i <= n; i++) {
            System.out.println("Suku ke-" + i + " adalah: " + suku);
            suku += b;
        }
    }
}

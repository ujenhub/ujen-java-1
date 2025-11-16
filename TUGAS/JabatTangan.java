public class JabatTangan {
    public static void main(String[] args) {
        int peserta = 523;
        long jumlahSalam = 0;

        for (int i = 1; i <= peserta; i++) {
            for (int j = i + 1; j <= peserta; j++) {
                jumlahSalam++;
            }
        }

        System.out.println("Jumlah jabat tangan untuk " + peserta + " peserta: " + jumlahSalam);
    }
}
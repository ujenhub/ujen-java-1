public class NilaiHuruf {
    public static void main(String[] args) {
        int nilai = 82;

        // Cetak nilai terlebih dahulu
        System.out.println("Nilai anda adalah : " + nilai);

        // Tentukan grade berdasarkan nilai
        if (nilai >= 85) {
            System.out.println("Grade: A");
        } else if (nilai >= 70) {
            System.out.println("Grade: B");
        } else if (nilai >= 55) {
            System.out.println("Grade: C");
        } else if (nilai >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: E");
        }
    }
}
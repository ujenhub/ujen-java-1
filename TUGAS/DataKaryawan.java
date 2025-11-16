public class DataKaryawan {
    public static void main(String[] args) {
        // Data karyawan (3 variabel: id, nama, gaji)
        int[] idKaryawan = {1000, 1001, 1002};
        String[] nama = {"Reza", "Citra", "Dimas"};
        double[] gaji = {5000000.0, 6000000.0, 5500000.0};

        // Menampilkan data karyawan
        for (int i = 0; i < idKaryawan.length; i++) {
            System.out.println("ID Karyawan : " + idKaryawan[i]);
            System.out.println("Nama        : " + nama[i]);
            System.out.println("Gaji        : Rp " + gaji[i]);
            System.out.println("------------------------------");
        }

        // Total pegawai
        System.out.println("Total Pegawai Terdaftar: " + idKaryawan.length);
    }
}
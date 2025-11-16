class Mahasiswa {
    // variabel instan (milik objek)
    String nama;
    int umur;

    public Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

public class VariabelInstan {
    public static void main(String[] args) {
        // membuat objek mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Ujen", 20);
        Mahasiswa mhs2 = new Mahasiswa("Budi", 22);

        // menampilkan informasi mahasiswa
        mhs1.tampilkanInfo();
        mhs2.tampilkanInfo();
    }
}

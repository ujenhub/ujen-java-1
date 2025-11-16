// Konstruktor dengan parameter
class Mobil {
    String merk;
    int tahun;

    public Mobil(String m, int t) {
        merk = m;
        tahun = t;
    }
}

public class Mobil2 {
    public static void main(String[] args) {
        // Membuat objek Mobil menggunakan konstruktor dengan parameter
        Mobil mobil1 = new Mobil("Toyota", 2022);
        Mobil mobil2 = new Mobil("Honda", 2020);

        System.out.println("mobil1.merk: " + mobil1.merk + " - " + mobil1.tahun);
        System.out.println("mobil2.merk: " + mobil2.merk + " - " + mobil2.tahun);
    }
}

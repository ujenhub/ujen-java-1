public class Mobil {
    String merk;
    int tahun;

    // constructor default
    public Mobil() {
        merk = "Tidak Diketahui";
        tahun = 0;
        System.out.println("Constructor default dipanggil");
    }
}

class Main {
    public static void main(String[] args) {
        Mobil m1 = new Mobil(); // otomatis memanggil constructor default
        System.out.println(m1.merk + " " + m1.tahun);
    }
}

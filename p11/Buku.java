//contructor overloading
public class Buku {
    String judul;
    String pengarang;
    int tahun;

    //constructor 1
    public Buku() {
        judul = "Tidak Diketahui";
        pengarang = "Anonim";
        tahun = 0;
    }

    //constructor 2
    public Buku(String j) {
        judul = j;
        pengarang = "Anonim";
        tahun = 0;
    }
    
    //constructor 3
    public Buku(String j, String p, int t) {
        judul = j;
        pengarang = p;
        tahun = t;
    }
}

class Main {
    public static void main(String[] args) {
        Buku b1 = new Buku();
        Buku b2 = new Buku("Rekayasa Web");
        Buku b3 = new Buku("Pemrograman Java", "Ujen", 2021);

        System.out.println(b1.judul);
        System.out.println(b2.judul);
        System.out.println(b3.judul + " oleh " + b3.pengarang);
    }
}

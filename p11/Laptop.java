//keyword this () dalam constructor
//digunakan untuk memanggil constructor lain dalam kelas yang sama (constructor chaining)
public class Laptop {
    String merk;
    int ram;

    public Laptop() {
        this("Tidak Diketahui", 0); // memanggil constructor dengan parameter
    }   

    public Laptop(String merk, int ram) {
        this.merk = merk;
        this.ram = ram;
    }
}

class Main {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        Laptop l2 = new Laptop("Asus", 8);

        System.out.println("l1.merk: " + l1.merk + " - " + l1.ram + " GB");
        System.out.println("l2.merk: " + l2.merk + " - " + l2.ram + " GB");
    }
}

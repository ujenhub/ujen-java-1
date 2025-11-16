public class VolumeTabung {
    private static final double PHI = Math.PI; // konstanta nilai phi

    public static void main(String[] args) {
        double diameter = 10.0;
        double tinggi = 15.0;
        double jariJari = diameter / 2.0;

        double volume = hitungVolume(jariJari, tinggi);

        System.out.println("Menghitung Volume Tabung");
        System.out.println("Diameter: " + diameter + " cm");
        System.out.println("Jari-jari: " + jariJari + " cm");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Volume: " + volume + " cm³");
    }

    private static double hitungVolume(double jariJari, double tinggi) {
        return PHI * jariJari * jariJari * tinggi;
    }
}

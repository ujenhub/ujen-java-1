public class TabungNIM222 {
    public static void main(String[] args) {
        // NIM: 1 digit terakhir = 2, 2 digit terakhir = 22
        int r = 2;   // jari-jari (cm)
        int h = 22;  // tinggi (cm)
        double pi = Math.PI;

        double luasAlas = pi * r * r;
        double luasSelimut = 2 * pi * r * h;
        double luasPermukaan = 2 * pi * r * (r + h);

        System.out.println("NIM -> r = " + r + " cm, h = " + h + " cm");
        System.out.printf("Luas Alas       = %.2f cm^2%n", luasAlas);
        System.out.printf("Luas Selimut    = %.2f cm^2%n", luasSelimut);
        System.out.printf("Luas Permukaan  = %.2f cm^2%n", luasPermukaan);
    }
}





public class OperatorLogika {
    public static void main(String[] args) {
        int x = 7;
        int y = 12;

        boolean hasilAnd = (x >5) && (y < 15); // true AND true -> true
        boolean hasilOr = (x < 5) || (y < 15); // false OR true -> true
        boolean hasilNot = !(x > 5); // NOT true -> false

        System.out.println("Hasil AND: " + hasilAnd);
        System.out.println("Hasil OR: " + hasilOr);
        System.out.println("Hasil NOT: " + hasilNot);
    }
}
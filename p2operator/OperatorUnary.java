public class OperatorUnary {
    public static void main(String[] args){
        int a = 5;
        boolean b = true;

        System.out.println("Nilai Positif: " + (+a)); // Unary plus
        System.out.println("Nilai Negatif: " + (-a)); // Unary minus

        System.out.println("pre-increment: " + (++a)); // Pre-increment
        System.out.println("post-increment: " + (a++)); // Post-increment
        System.out.println("Setelah post-increment: " + a); // Nilai setelah

        System.out.println("pre-decrement: " + (--a)); // Pre-decrement
        System.out.println("post-decrement: " + (a--)); // Post-decrement
        System.out.println("Setelah post-decrement: " + a); // Nilai setelah

        System.out.println("Negasi boolean: " + (!b)); // Negasi boolean

        int c = 10;

        System.out.println("Bitwise Complement ~c: " + (~c)); // Bitwise complement
    }
}
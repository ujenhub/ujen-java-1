public class ExWhileloop {
    public static void main(String[] args) {
        int i = 1; //inisialisasi variabel

        //perulangan while untuk mencetak angka 1 sampai 10
        while (i <= 10) {
            System.out.println("Angka: " + i);
            i++; //increment nilai i setiap iterasi
        } while (i <= 10); //kondisi untuk terus mengulangi perulangan
    }
}
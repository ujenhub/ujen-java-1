public class varlokal {
    public void cetakpesan() {
        String pesan = "halo, mahasiswa belajar variabel lokal";
        System.out.println(pesan);
    }

    public static void main(String[] args) {
        varlokal obj = new varlokal();
        obj.cetakpesan();
    }
    
}

public abstract class Kendaraan {
    private final String nama;

    protected Kendaraan(String nama) {
        this.nama = nama;
    }

    protected String getNama() {
        return nama;
    }

    protected abstract String getDeskripsi();

    public void tampilkanInfo() {
        System.out.println(getNama() + " : " + getDeskripsi());
    }
}

class Mobil extends Kendaraan {
    public Mobil() {
        super("Mobil");
    }

    @Override
    protected String getDeskripsi() {
        return "Kendaraan pribadi roda empat; ideal untuk keluarga dan perjalanan antar kota.";
    }
}

class Pickup extends Kendaraan {
    public Pickup() {
        super("Pickup");
    }

    @Override
    protected String getDeskripsi() {
        return "Kendaraan roda dua/empat tambahan bak; cocok untuk penggunaan harian di kota atau logistik.";
    }
}

class Truk extends Kendaraan {
    public Truk() {
        super("Truk");
    }

    @Override
    protected String getDeskripsi() {
        return "Kendaraan besar yang mampu mengangkut barang berat atau logistik.";
    }
}

class Bus extends Kendaraan {
    public Bus() {
        super("Bus");
    }

    @Override
    protected String getDeskripsi() {
        return "Kendaraan umum besar yang mampu membawa banyak penumpang dalam satu perjalanan.";
    }
}

class Kereta extends Kendaraan {
    public Kereta() {
        super("Kereta");
    }

    @Override
    protected String getDeskripsi() {
        return "Kendaraan transportasi berbasis rel; efisien untuk perjalanan jarak jauh antar kota.";
    }
}

class Pesawat extends Kendaraan {
    public Pesawat() {
        super("Pesawat");
    }

    @Override
    protected String getDeskripsi() {
        return "Kendaraan udara berkecepatan tinggi; untuk perjalanan antar pulau dan antar negara.";
    }
}

class InfoKendaraan {
    public static void main(String[] args) {
        Kendaraan[] daftarKendaraan = {
            new Mobil(),
            new Pickup(),
            new Truk(),
            new Bus(),
            new Kereta(),
            new Pesawat()
        };

        System.out.println("=== Daftar Informasi Kendaraan ===");
        for (Kendaraan kendaraan : daftarKendaraan) {
            kendaraan.tampilkanInfo();
        }
    }
}

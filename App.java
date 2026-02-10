abstract class bidangDuaDimensi {
    String nama;

    public bidangDuaDimensi(String nama) {
        this.nama = nama;
    }

    public void info() {
        System.out.println("Nama Bidang: " + nama);
    }

    public abstract double luas();
}

class bujurSangkar extends bidangDuaDimensi {
    double sisi;

    public bujurSangkar(String nama, double sisi) {
        super(nama);
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

class Lingkaran extends bidangDuaDimensi {
    double jariJari;

    public Lingkaran(String nama, double jariJari) {
        super(nama);
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class App {
    public static void main(String[] args) {
        bujurSangkar bs = new bujurSangkar("Bujur Sangkar A", 9);
        bs.info();
        System.out.println("Luas: " + bs.luas());

        System.out.println("-------------------------");

        Lingkaran lk = new Lingkaran("Lingkaran B", 28);
        lk.info();
        System.out.printf("Luas: %.2f\n", lk.luas());
    }
}

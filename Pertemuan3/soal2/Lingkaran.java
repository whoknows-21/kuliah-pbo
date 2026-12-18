package Pertemuan3.soal2;

public class Lingkaran {
    double jariJari;

    Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    double hitungLuas() {
        double luas = 3.14 * jariJari * jariJari;
        return luas;
    }

    public static void main(String[] args) {
        Lingkaran L1 = new Lingkaran(10);
        Lingkaran L2 = new Lingkaran(5);

        System.out.println("Luas L1: " + L1.hitungLuas());
        System.out.println("Luas L2: " + L2.hitungLuas());
    }
}

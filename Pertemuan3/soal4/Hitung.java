package Pertemuan3.soal4;

class Hitung {
    int tambah(int a, int b) {
        return a + b;
    }

    double tambah(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Hitung h = new Hitung();
        System.out.println("Hasil int: " + h.tambah(5, 3));
        System.out.println("Hasil int: " + h.tambah(5.3, 3.2));
    }
}

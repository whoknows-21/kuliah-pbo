package Pertemuan3.soal3;

class Matematika {
    // Method static
    static int tambah(int a, int b) {
        return a + b;
    }

    // Method instans
    int kali(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        // a. Panggil tambah() tanpa membuat objek
        int hasilTambah = Matematika.tambah(5, 10);
        System.out.println("Hasil Tambah: " + hasilTambah);

        // b. Panggil kali() dengan membuat objek
        Matematika math = new Matematika();
        int hasilKali = math.kali(5, 10);
        System.out.println("Hasil Kali: " + hasilKali);
    }
}

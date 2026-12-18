package Pertemuan3.soal1;

public class Mahasiswa {
    String nama;
    static String universitas = "UMS";

    Mahasiswa(String nama) {
        this.nama = nama;
    }

    void tampilkanData() {
        System.out.println("Nama : " + nama + ", Universitas : " + universitas);
    }

    public static void main(String[] args) {
        // a. Buat 3 Objek
        Mahasiswa mhs1 = new Mahasiswa("Andi");
        Mahasiswa mhs2 = new Mahasiswa("Budi");
        Mahasiswa mhs3 = new Mahasiswa("Citra");

        // b. Ubah nilai universitas melalui salah satu objek
        mhs1.universitas = "Universitas Muhammadiyah Surakarta";

        mhs1.tampilkanData();
        mhs2.tampilkanData();
        mhs3.tampilkanData();
    }
}

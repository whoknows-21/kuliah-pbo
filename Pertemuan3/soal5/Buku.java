package Pertemuan3.soal5;

public class Buku {
    String judul;
    String penulis;
    static int jumlahBuku = 0;

    Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        jumlahBuku++;
    }

    static int getJumlahBuku() {
        return jumlahBuku;
    }

    public static void main(String[] args) {
        Buku b1 = new Buku("Laskar Pelang", "Andrea Hirata");
        Buku b2 = new Buku("Bumi Manusia", "Pramoedya Anata Toer");
        Buku b3 = new Buku("Cantik Itu Luka", "Eka Kurniawan");

        System.out.println("Total buku di perpustakaan: " + Buku.getJumlahBuku());
    }
}

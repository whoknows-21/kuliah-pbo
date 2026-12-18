/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Polymorphism;

/**
 *
 * @author USER
 */
public interface Peminjaman {
    void pinjam();
    void kembalikan();
}

abstract class Koleksi {
    protected String judul;
    protected int tahunTerbit;

    public Koleksi(String judul, int tahunTerbit) {
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
    }

    public void info() {
        System.out.println("Judul        : " + judul);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }

    public abstract double hitungDenda(int hariTerlambat);
}

class Buku extends Koleksi implements Peminjaman {
    private String penulis;
    private boolean statusDipinjam;

    public Buku(String judul, int tahunTerbit, String penulis) {
        super(judul, tahunTerbit);
        this.penulis = penulis;
        this.statusDipinjam = false;
    }

    @Override
    public void info() {
        System.out.println("=== INFORMASI BUKU ===");
        super.info();
        System.out.println("Penulis      : " + penulis);
        System.out.println("Akses        : Bisa dipinjam anggota");
        System.out.println("Status       : " + (statusDipinjam ? "Sedang Dipinjam" : "Tersedia"));
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat <= 0) {
            return 0;
        }
        // Tarif denda buku fisik: Rp2.000 per hari keterlambatan
        return hariTerlambat * 2000;
    }

    @Override
    public void pinjam() {
        if (!statusDipinjam) {
            statusDipinjam = true;
            System.out.println("[Berhasil] Buku \"" + judul + "\" telah dipinjam.");
        } else {
            System.out.println("[Gagal] Buku \"" + judul + "\" sedang dipinjam anggota lain.");
        }
    }

    @Override
    public void kembalikan() {
        if (statusDipinjam) {
            statusDipinjam = false;
            System.out.println("[Berhasil] Buku \"" + judul + "\" telah dikembalikan.");
        } else {
            System.out.println("[Info] Buku \"" + judul + "\" memang tidak sedang dipinjam.");
        }
    }
}

class EBook extends Koleksi {
    private String formatFile;
    private double ukuranMB;

    public EBook(String judul, int tahunTerbit, String formatFile, double ukuranMB) {
        super(judul, tahunTerbit);
        this.formatFile = formatFile;
        this.ukuranMB = ukuranMB;
    }

    @Override
    public void info() {
        System.out.println("=== INFORMASI E-BOOK ===");
        super.info();
        System.out.println("Format File  : " + formatFile + " (" + ukuranMB + " MB)");
        System.out.println("Akses        : Hanya baca di tempat (tidak dapat dipinjam)");
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        // E-book hanya dibaca di tempat sehingga tidak memiliki denda keterlambatan
        return 0;
    }
}

class Main {
    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Berorientasi Objek", 2023, "Budi Raharjo");
        EBook ebook1 = new EBook("Struktur Data & Algoritma", 2024, "PDF", 12.5);

        // Demonstrasi objek Buku
        buku1.info();
        buku1.pinjam();
        System.out.println("Denda terlambat 3 hari : Rp" + buku1.hitungDenda(3));
        buku1.kembalikan();

        System.out.println();

        // Demonstrasi objek E-Book
        ebook1.info();
        System.out.println("Denda keterlambatan    : Rp" + ebook1.hitungDenda(3));
    }
}
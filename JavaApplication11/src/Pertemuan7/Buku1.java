/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan7;


public class Buku1 {
    private String idBuku;
    private String judul;
    private int stok;
    
    public Buku1(String idBuku, String judul, int stok) {
        this.idBuku = idBuku;
        this.judul = judul;
        setStok(stok);
    }
    
    public String getIdBuku() {
        return idBuku;
    }
    
    public void setIdBuku(String idBuku) {
        this.idBuku = idBuku;
    }
    
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    public int getStok() {
        return stok;
    }
    
    public void setStok(int stok) {
        if (stok < 0) {
            System.out.println("[DITOLAK] Gagal mengubah stok! Stok tidak boleh negatif (Input: " + stok + ")");
        } else {
            this.stok = stok;
        }
    }

    // --- METHOD BARU: Menambah stok secara relatif ---
    public void tambahStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("[DITOLAK] Jumlah penambahan harus lebih dari 0!");
        } else {
            this.stok += jumlah;
            System.out.println("[BERHASIL] Stok " + judul + " bertambah " + jumlah + ". Total stok: " + this.stok);
        }
    }

    // --- METHOD BARU: Mengurangi stok secara relatif ---
    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("[DITOLAK] Jumlah pengurangan harus lebih dari 0!");
        } else if (this.stok - jumlah < 0) {
            System.out.println("[DITOLAK] Stok tidak mencukupi! (Stok saat ini: " + this.stok + ", dicoba kurangi: " + jumlah + ")");
        } else {
            this.stok -= jumlah;
            System.out.println("[BERHASIL] Stok " + judul + " berkurang " + jumlah + ". Sisa stok: " + this.stok);
        }
    }
    
    public void hitungDendaKeterlambatan(int hari) {
        int denda = hari * 1000;
        System.out.println("Denda Keterlambatan Standard: Rp " + String.format("%,d", denda));
    }
    
    public void tampilkanInformasi() {
        System.out.println("ID Buku  : " + idBuku);
        System.out.println("Judul    : " + judul);
        System.out.println("Stok     : " + stok);
    }
}

class BukuFiksi extends Buku1 {
    private String genre;
    
    public BukuFiksi(String idBuku, String judul, int stok, String genre) {
        super(idBuku, judul, stok);
        this.genre = genre;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    @Override
    public void hitungDendaKeterlambatan(int hari) {
        int denda = hari * 1500;
        System.out.println("Denda Keterlambatan Buku Fiksi (" + hari + " hari): Rp " + String.format("%,d", denda));
    }
    
    @Override
    public void tampilkanInformasi() {
        System.out.println("[ KOLEKSI BUKU FIKSI ]");
        super.tampilkanInformasi();
        System.out.println("Genre    : " + genre);
        hitungDendaKeterlambatan(3);
        System.out.println("=========================================");
    }
}

class BukuPelajaran extends Buku1 {
    private String mataPelajaran;
    
    public BukuPelajaran(String idBuku, String judul, int stok, String mataPelajaran) {
        super(idBuku, judul, stok);
        this.mataPelajaran = mataPelajaran;
    }
    
    @Override
    public void hitungDendaKeterlambatan(int hari) {
        int denda = hari * 2500;
        System.out.println("Denda Keterlambatan Buku Pelajaran (" + hari + " hari) : Rp " + String.format("%,d", denda));
    }
    
    @Override
    public void tampilkanInformasi() {
        System.out.println("[ KOLEKSI BUKU PELAJARAN ]");
        super.tampilkanInformasi();
        System.out.println("Mata Pel. : " + mataPelajaran);
        hitungDendaKeterlambatan(3);
        System.out.println("=========================================");
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Nama : Suta Kusuma Bhakti");
        System.out.println("NIM  : L200250002");
        System.out.println("=========================================");
        
        Buku1 buku1 = new Buku1("S-001", "Ensiklopedia", 5); 
        BukuFiksi buku2 = new BukuFiksi("S-002", "Laskar Pelangi", 3, "Novel");
        BukuPelajaran buku3 = new BukuPelajaran("S-003", "Pemrograman Dasar Java", 10, "Informatika");
        
        System.out.println("\n--- DATA BUKU AWAL ---");
        buku1.tampilkanInformasi();
        System.out.println("=========================================");
        buku2.tampilkanInformasi();
        buku3.tampilkanInformasi();
        
        System.out.println("\n--- SIMULASI PERUBAHAN STOK ---");
        // Mencoba mengurangi stok melebihi batas (Ditolak)
        buku1.kurangiStok(10);
        
        // Menambah stok pada buku2
        buku2.tambahStok(4);
        
        // Mengurangi stok pada buku3
        buku3.kurangiStok(5);
        
        
        System.out.println("\n--- DATA BUKU SETELAH UPDATE STOK ---");
        buku1.tampilkanInformasi();
        System.out.println("=========================================");
        buku2.tampilkanInformasi();
        buku3.tampilkanInformasi();
    }
}

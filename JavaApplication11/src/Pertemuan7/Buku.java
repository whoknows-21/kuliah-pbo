/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pertemuan7;
// Sistem Manajemen Koleksi Buku dan Simulasi Stok Perpustakaan
// Superclass utama yang merepresentasikan Buku secara umum
public class Buku {
    // Encapsulation: atribut private agar tidak dapat diakses langsung dari luar kelas
    private String idBuku;
    private String judul;
    private int stok;
    
    // Constructor untuk menginisialisasi nilai awal atribut
    public Buku(String idBuku, String judul, int stok) {
        this.idBuku = idBuku;
        this.judul = judul;
        setStok(stok); // Memanggil setter agar input awal melalui proses validasi
    }
    
    // Getter dan Setter untuk idBuku
    public String getIdBuku() {
        return idBuku;
    }
    
    public void setIdBuku(String idBuku) {
        this.idBuku = idBuku;
    }
    
    // Getter dan Setter untuk judul
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    // Getter dan Setter untuk stok dengan validasi nilai negatif
    public int getStok() {
        return stok;
    }
    
    public void setStok(int stok) {
        if (stok < 0) {
            System.out.println("[DITOLAK SETTER] Gagal mengubah stok! Stok tidak boleh negatif (Input: " + stok + ")");
        } else {
            this.stok = stok;
        }
    }

    // Method untuk menambah jumlah stok buku (penambahan relatif)
    public void tambahStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("[DITOLAK] Jumlah penambahan harus lebih dari 0!");
        } else {
            this.stok += jumlah;
            System.out.println("[BERHASIL] Stok " + judul + " bertambah " + jumlah + ". Total stok: " + this.stok);
        }
    }

    // Method untuk mengurangi jumlah stok buku dengan validasi sisa stok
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
    
    // Method dasar perhitungan denda keterlambatan
    public void hitungDendaKeterlambatan(int hari) {
        int denda = hari * 1000;
        System.out.println("Denda Keterlambatan Standard: Rp " + String.format("%,d", denda));
    }
    
    // Method untuk menampilkan informasi umum buku
    public void tampilkanInformasi() {
        System.out.println("ID Buku  : " + idBuku);
        System.out.println("Judul    : " + judul);
        System.out.println("Stok     : " + stok);
    }
}

// Subclass 1: Memeroleh warisan sifat dari class Buku
class BukuFiksi extends Buku {
    private String genre; // Atribut tambahan private
    
    public BukuFiksi(String idBuku, String judul, int stok, String genre) {
        super(idBuku, judul, stok); // Memanggil constructor milik superclass
        this.genre = genre;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    // Overriding method hitungDendaKeterlambatan khusus Buku Fiksi (Rp 1.500/hari)
    @Override
    public void hitungDendaKeterlambatan(int hari) {
        int denda = hari * 1500;
        System.out.println("Denda Keterlambatan Buku Fiksi (" + hari + " hari): Rp " + String.format("%,d", denda));
    }
    
    // Overriding method tampilkanInformasi khusus Buku Fiksi
    @Override
    public void tampilkanInformasi() {
        System.out.println("[ KOLEKSI BUKU FIKSI ]");
        super.tampilkanInformasi();
        System.out.println("Genre    : " + genre);
        hitungDendaKeterlambatan(3);
        System.out.println("=========================================");
    }
}

// Subclass 2: Memeroleh warisan sifat dari class Buku
class BukuPelajaran extends Buku {
    private String mataPelajaran; // Atribut tambahan private
    
    public BukuPelajaran(String idBuku, String judul, int stok, String mataPelajaran) {
        super(idBuku, judul, stok); // Memanggil constructor milik superclass
        this.mataPelajaran = mataPelajaran;
    }
    
    public String getMataPelajaran() {
        return mataPelajaran;
    }
    
    public void setMataPelajaran(String mataPelajaran) {
        this.mataPelajaran = mataPelajaran;
    }
    
    // Overriding method hitungDendaKeterlambatan khusus Buku Pelajaran (Rp 2.500/hari)
    @Override
    public void hitungDendaKeterlambatan(int hari) {
        int denda = hari * 2500;
        System.out.println("Denda Keterlambatan Buku Pelajaran (" + hari + " hari) : Rp " + String.format("%,d", denda));
    }
    
    // Overriding method tampilkanInformasi khusus Buku Pelajaran
    @Override
    public void tampilkanInformasi() {
        System.out.println("[ KOLEKSI BUKU PELAJARAN ]");
        super.tampilkanInformasi();
        System.out.println("Mata Pel : " + mataPelajaran);
        hitungDendaKeterlambatan(3);
        System.out.println("=========================================");
    }
}

// Class Main untuk menjalankan program
class Main {
    public static void main(String[] args) {
        // Baris 162-163: Menampilkan Identitas Mahasiswa
        System.out.println("Nama : Suta Kusuma Bhakti");
        System.out.println("NIM  : L200250002");
        System.out.println("=========================================");
        
        // Membuat minimal 3 Objek menggunakan Constructor
        Buku buku1 = new Buku("S-001", "Ensiklopedia", 5); 
        BukuFiksi buku2 = new BukuFiksi("S-002", "Laskar Pelangi", 3, "Novel");
        BukuPelajaran buku3 = new BukuPelajaran("S-003", "Pemrograman Dasar Java", 10, "Informatika");
        
        System.out.println("\n--- DATA BUKU AWAL ---");
        buku1.tampilkanInformasi();
        System.out.println("=========================================");
        buku2.tampilkanInformasi();
        buku3.tampilkanInformasi();
        
        System.out.println("\n--- UJI INPUT TIDAK VALID PADA SETTER ---");
        // Menguji input tidak valid (negatif) yang ditolak oleh setter
        buku1.setStok(-5); 
        
        System.out.println("\n--- SIMULASI PERUBAHAN STOK ---");
        buku2.tambahStok(5);  // Tambah stok
        buku3.kurangiStok(3); // Kurangi stok
        
        System.out.println("\n--- DATA BUKU SETELAH UPDATE STOK ---");
        buku1.tampilkanInformasi();
        System.out.println("=========================================");
        buku2.tampilkanInformasi();
        buku3.tampilkanInformasi();
    }
}
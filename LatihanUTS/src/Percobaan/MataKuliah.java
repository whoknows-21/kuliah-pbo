/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Percobaan;

/**
 *
 * @author USER
 */
public class MataKuliah {
    String namaMatkul;
    int sks;
    double biayaPerSks;
    float bobotUjian;
    boolean isWajib;
    
    public MataKuliah(){
        this.namaMatkul = "Belum Ditentukan";
        this.sks = 0;
        this.biayaPerSks = 0.0;
        this.bobotUjian = 0.0f;
        this.isWajib = false;
    }
    
    public MataKuliah(String namaMatkul, int sks, double biayaPerSks, float bobotUjian, boolean isWajib) {
        this.namaMatkul = namaMatkul;
        this.sks = sks;
        this.biayaPerSks = biayaPerSks;
        this.bobotUjian = bobotUjian;
        this.isWajib = isWajib;
    }
    
    public void infoMataKuliah() {
        System.out.println("Nama Mata Kuliah : " + namaMatkul);
        System.out.println("Jumlah SKS       : " + sks + " SKS");
        System.out.println("Biaya per SKS    : Rp" + biayaPerSks);
        System.out.println("Bobot Ujian      : " + bobotUjian + "%");
        System.out.println("Mata Kuliah Wajib: " + isWajib);
    }
}

class MataKuliahPraktikum extends MataKuliah{
    String ruangLab;
    double biayaAlatLab;
    
    public MataKuliahPraktikum(){
        super();
        this.ruangLab = "Lab RPL";
        this.biayaAlatLab = 0.0;
    }
    
    public MataKuliahPraktikum(String namaMatkul, int sks, double biayaPerSks, float bobotUjian, boolean isWajib, String ruangLab, double biayaAlatLab) {
        super(namaMatkul, sks, biayaPerSks, bobotUjian, isWajib);
        this.ruangLab = ruangLab;
        this.biayaAlatLab = biayaAlatLab;
    }
    
    @Override
    public void infoMataKuliah(){
        super.infoMataKuliah();
        System.out.println("Ruang Lab        : " + ruangLab);
        System.out.println("Biaya Alat Lab   : Rp" + biayaAlatLab);
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Mata Kuliah Teori (Constructor Default) ===");
        MataKuliah mk1 = new MataKuliah();
        mk1.infoMataKuliah();

        System.out.println("\n=== 2. Mata Kuliah Teori (Constructor Parameter) ===");
        MataKuliah mk2 = new MataKuliah("Algoritma & Struktur Data", 3, 250000.0, 40.5f, true);
        mk2.infoMataKuliah();

        System.out.println("\n=== 3. Mata Kuliah Praktikum (Constructor Default) ===");
        MataKuliahPraktikum mkPrak1 = new MataKuliahPraktikum();
        mkPrak1.infoMataKuliah();

        System.out.println("\n=== 4. Mata Kuliah Praktikum (Constructor Parameter) ===");
        MataKuliahPraktikum mkPrak2 = new MataKuliahPraktikum(
            "Pemrograman Berorientasi Objek", 4, 250000.0, 50.0f, true, "Lab Komputer 2", 150000.0
        );
        mkPrak2.infoMataKuliah();
    }
}


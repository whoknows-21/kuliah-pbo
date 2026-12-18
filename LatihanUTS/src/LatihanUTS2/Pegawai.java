/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanUTS2;

/**
 *
 * @author USER
 */
public class Pegawai {
    protected String nip;
    protected String nama;
    protected double gajiPokok;
    
    public Pegawai(String nip, String nama){
        this.nip = nip;
        this.nama = nama;
        this.gajiPokok = 3000000;
    }
    
    public Pegawai(String nip, String nama, double gajiPokok){
        this.nip = nip;
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }
    
    public double hitungGaji(){
        return gajiPokok;
    }
    
    public void tampilInfo(){
        System.out.println("NIP        :" + nip);
        System.out.println("Nama       :" + nama);
        System.out.println("Total Gaji :" + hitungGaji());
        
    }
}

class PegawaiTetap extends Pegawai{
    private double tunjangan;
    
    public PegawaiTetap(String nip, String nama, double gajiPokok, double tunjangan){
        super(nip,nama,gajiPokok);
        this.tunjangan = tunjangan;
    }
    
    @Override
    public double hitungGaji(){
        return gajiPokok + tunjangan;
    }
    
    @Override
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("Status     :Pegawai Tetap (Tunjangan : Rp" + tunjangan + ")");
    }
}

class PegawaiHarian extends Pegawai{
    private int jumlahHariMasuk;
    private double upahPerHari;
    
    public PegawaiHarian(String nip, String nama, int jumlahHariMasuk, double upahPerHari){
        super(nip,nama,0);
        this.jumlahHariMasuk = jumlahHariMasuk;
        this.upahPerHari = upahPerHari;
    }
    
    @Override
    public double hitungGaji(){
        return jumlahHariMasuk * upahPerHari;
    }
}

class Main {
    public static void main(String[] args) {
        PegawaiTetap pt = new PegawaiTetap("P001", "Budi Santoso", 5000000, 1500000);
        PegawaiHarian ph = new PegawaiHarian("H002", "Siti Aminah", 20, 120000);

        pt.tampilInfo();
        System.out.println("------------------------------------");
        ph.tampilInfo();
    }
}

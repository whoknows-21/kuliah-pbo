/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

/**
 *
 * @author USER
 */
public class Mahasiswa {
    String nama;
    int semester;
    double ipk;
    float presentaseKehadiran;
    
    public Mahasiswa(String nama, int semester, double ipk, float presentaseKehadiran){
        this.nama = nama;
        this.semester = semester;
        this.ipk = ipk;
        this.presentaseKehadiran = presentaseKehadiran;
    }
    
    public Mahasiswa(){
        this.nama = "Suta";
        this.semester = 3;
        this.ipk = 3.92;
        this.presentaseKehadiran = 95.5f;
    }
    
    public void tampilData(){
        System.out.println("Nama      : "+ nama);
        System.out.println("Semester  : "+ semester);
        System.out.println("IPK       : "+ ipk);
        System.out.println("Kehadiran : "+ presentaseKehadiran);  
    }
}

class MahasiswaBeasiswa extends Mahasiswa{
    String jenisBeasiswa;
    double nominalBantuan;
    
    public MahasiswaBeasiswa(){
        super();
        this.jenisBeasiswa = "Reguler";
        this.nominalBantuan = 1500000;
    }
    
    public MahasiswaBeasiswa(String nama, int semester, double ipk, float presentaseKehadiran, String jenisBeasiswa, double nominalBantuan){
        super(nama, semester, ipk, presentaseKehadiran);
        this.jenisBeasiswa = jenisBeasiswa;
        this.nominalBantuan = nominalBantuan;
    }
    
    @Override
    public void tampilData(){
        super.tampilData();
        System.out.println("Jenis Beasiswa  :" + jenisBeasiswa);
        System.out.println("Nominal Bantuan :" + nominalBantuan);
    }
}

class Main{
    public static void main(String [] args){
        
        System.out.println("Default Constructor");
        Mahasiswa m1 = new Mahasiswa();
        m1.tampilData();
        
        System.out.println("==============================");
        
        System.out.println("Parameter Constructor");
        Mahasiswa m2 = new Mahasiswa("Abel", 3, 3.90, 92.2f);
        m2.tampilData();
        
        System.out.println("==============================");
        
        System.out.println("Mahasiswa Beasiswa Default");
        MahasiswaBeasiswa mb1 = new MahasiswaBeasiswa();
        mb1.tampilData();
        
        System.out.println("==============================");
        
        System.out.println("Mahasiswa Beasiswa Parameter");
        MahasiswaBeasiswa mb2 = new MahasiswaBeasiswa("Riska", 3, 3.85, 90f, "Prestasi", 1000000);
        mb2.tampilData();
        
        
    }
}
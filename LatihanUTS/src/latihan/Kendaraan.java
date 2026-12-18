/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan;

/**
 *
 * @author USER
 */
public class Kendaraan {
    private String platNomer;
    private String merk;
    protected double tarifDasar;
    
    public Kendaraan(String platNomer, String merk, double tarifDasar){
        this.platNomer = platNomer;
        this.merk = merk;
        this.tarifDasar = tarifDasar;
    }
    
    public String getPlatNomer(){
        return platNomer;
    }
    
    public String getMerk(){
        return merk;
    }
    
    public double hitungBiayaSewa(int hari){
        return tarifDasar * hari;
    }
}

class Mobil extends Kendaraan{
    protected int kapasitasPenumpang;
    
    public Mobil(String platNomer, String merk, double tarifDasar, int kapasitasMobil){
        super(platNomer, merk, tarifDasar);
        this.kapasitasPenumpang = kapasitasPenumpang;
    }
    
    @Override
    public double hitungBiayaSewa(int hari){
        double biaya = super.hitungBiayaSewa(hari);
        if(kapasitasPenumpang > 6){
            biaya += (5000 * hari);
        }
        return biaya;
    }
}

class MobilListrik extends Mobil {
    private int kapasitasBaterai;

    public MobilListrik(String platNomor, String merk, double tarifDasar, int kapasitasPenumpang, int kapasitasBaterai) {
        super(platNomor, merk, tarifDasar, kapasitasPenumpang);
        this.kapasitasBaterai = kapasitasBaterai;
    }

    public int getKapasitasBaterai() {
        return kapasitasBaterai;
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        double biayaSebelumDiskon = super.hitungBiayaSewa(hari);
        double diskon = 0.10 * biayaSebelumDiskon; // Diskon subsidi 10%
        return biayaSebelumDiskon - diskon;
    }
}

class Main {
    public static void main(String[] args) {
        Mobil m1 = new Mobil("AD 1234 XY", "Toyota Avanza", 350000, 4);
        MobilListrik ml1 = new MobilListrik("AD 8888 EL", "Hyundai Ioniq 5", 800000, 5, 72);

        int durasi = 3;

        System.out.println("Mobil [" + m1.getPlatNomer() + " - " + m1.getMerk() + "]");
        System.out.println("Total Sewa " + durasi + " Hari : Rp " + m1.hitungBiayaSewa(durasi));

        System.out.println();

        System.out.println("Mobil Listrik [" + ml1.getPlatNomer() + " - " + ml1.getMerk() + " (" + ml1.getKapasitasBaterai() + " kWh)]");
        System.out.println("Total Sewa " + durasi + " Hari : Rp " + ml1.hitungBiayaSewa(durasi));
    }
}

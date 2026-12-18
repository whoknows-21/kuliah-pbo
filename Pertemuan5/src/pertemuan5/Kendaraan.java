

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan5;

class Kendaraan {
    protected String merek;
    protected int kecepatanMaks;
    
    public Kendaraan(String merek,int kecepatanMaks ){
        this.merek = merek;
        this.kecepatanMaks = kecepatanMaks;
    }
    
    public void info(){
        System.out.println("Merek          :"+merek);
        System.out.println("Kecepatam Maks :"+kecepatanMaks);
    }
    
    public void jalan(){
        System.out.println("Kendaraan sedang berjalan...");
    }
}

class Mobil extends Kendaraan {
    protected int jumlahPintu;

    public Mobil(String merek, int kecepatanMaks, int jumlahPintu) {
        super(merek, kecepatanMaks);
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public void jalan() {
        System.out.println("Mobil " + merek + " meluncur mulus di jalan raya.");
    }

    @Override
    public void info() {
        super.info(); // Memanggil method info() milik Kendaraan
        System.out.println("Jumlah Pintu    : " + jumlahPintu);
    }
}

class Motor extends Kendaraan {
    protected String jenisMesin;
    
    public Motor(String merek, int kecepatanMaks, String jenisMesin){
        super(merek, kecepatanMaks);
        this.jenisMesin = jenisMesin;
    }
    
    @Override
    public void jalan(){
        System.out.println("Motor "+merek+" melaju kencang!");
    }
    
    @Override
    public void info(){
        super.info();
        System.out.println("Jenis Mesin     :"+ jenisMesin);
    }
}

class MobilListrik extends Mobil {
    protected int kapasitasBaterai;

    public MobilListrik(String merek, int kecepatanMaks, int jumlahPintu, int kapasitasBaterai) {
        super(merek, kecepatanMaks, jumlahPintu);
        this.kapasitasBaterai = kapasitasBaterai;
    }

    @Override
    
    public void jalan() {
        System.out.println("Mobil listrik " + merek + " melaju tanpa suara mesin.");
    }

    @Override
    public void info() {
        super.info(); // Memanggil info() milik Mobil
        System.out.println("Kapasitas Baterai: " + kapasitasBaterai + " kWh");
    }
}

class Main {
    public static void main(String[] args) {
        // Membuat objek Mobil
        Mobil m = new Mobil("Toyota", 180, 4);
        System.out.println("=== INFO MOBIL ===");
        m.info();
        m.jalan();
        System.out.println();

        // Membuat objek Motor
        Motor motor1 = new Motor("Yamaha", 150, "4-Tak");
        System.out.println("=== INFO MOTOR ===");
        motor1.info();
        motor1.jalan();
        System.out.println();

        // Membuat objek MobilListrik (Bonus)
        MobilListrik ml = new MobilListrik("Tesla", 250, 4, 100);
        System.out.println("=== INFO MOBIL LISTRIK ===");
        ml.info();
        ml.jalan();
    }
}


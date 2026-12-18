public class Rekening {
    double saldo;
    String no_rekening;
    String nama;
    public Rekening(String no_rekening, String nama, double saldo){
        this.no_rekening = no_rekening;
        this.nama = nama;
        this.saldo = saldo;
    }
    public void cek_saldo(){
        System.out.println("Saldo "+ nama + ":" + saldo);
    }
    public void menabung(double jumlah){
        if (jumlah <= 0) {
            System.out.println("Jumlah Tabungan Tidak Valid");
            return;
        }
        saldo += jumlah;
        System.out.println("Berhasil menabung");
    }
    public void menarik(double jumlah) {
        if (jumlah <= 0 || jumlah > saldo) {
            System.out.println("Penarikan gagal, saldo tidak cukup atau jumlah tidak valid");
            return;
        }
        saldo -= jumlah;
        System.out.println("Berhasil menarik " + jumlah);
    }
    public void transfer(Rekening tujuan, double jumlah) {
        if (jumlah <= 0 || jumlah > saldo) {
            System.out.println("Transfer gagal, saldo tidak cukup atau jumlah tidak valid");
            return;
        }
        saldo -= jumlah;
        tujuan.saldo += jumlah;
        System.out.println("Berhasil transfer " + jumlah + " ke " + tujuan.nama);
    }
}
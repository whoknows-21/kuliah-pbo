/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package latihanuts;

/**
 *
 * @author USER
 */
public class Produk {
    String nama;
    public double price;
    
    public Produk(String nama, double price){
        this.nama = nama;
        setPrice(price);
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public double getPrice(){
        return price;
    }
    
    public void setPrice(double price){
        if (price < 1000){
            System.out.println("Harga tidak boleh kurang dari 1000!!!");
        }else{
            this.price = price;
        }
    }

    public void tampil(){
        System.out.println("Nama Produk  :" + nama);
        System.out.println("Harga Produk :Rp." + price);
    }
}

class DemoProduct{
    public static void main(String [] args){
        Produk p = new Produk("Susu", 100);
        p.tampil();
        System.out.println("======Cek Validasi=======");
        
        p.setPrice(100);
        p.setPrice(7000);       
        System.out.println("Harga saat ini :Rp."+p.getPrice());                                
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanuts;

/**
 *
 * @author USER
 */
public class Book {
    String judul;
    static int buku = 10;
    static String jurusan = "Tekni Informatika"; 
    
    public Book(String judul){
        this.judul = judul;
    }
    
    public void info(){
        System.out.println("Judul Buku  :"+ judul);
        System.out.println("Jumlah Stok :"+ buku);
        System.out.println("Jurusan     :"+ jurusan);
    }
}

class Main{
    public static void main(String [] args){
        Book b = new Book("Pemrograman Berorientasi Objek");
        b.info();
    }
}

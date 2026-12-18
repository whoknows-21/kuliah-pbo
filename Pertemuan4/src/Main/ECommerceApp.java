/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import model.Customer;
import model.Product;

public class ECommerceApp {
    public static void main(String[] args) {
        // Inisialisasi objek produk dan pelanggan
        Product laptop = new Product("Laptop Gaming", 10000000, 3);
        Customer customer = new Customer("C01", "Budi", 15000000);

        System.out.println("=== KONDISI AWAL ===");
        System.out.println("Produk : " + laptop.getName() + " | Harga: Rp" + String.format("%,.0f", laptop.getPrice()) + " | Stok: " + laptop.getStock());
        System.out.println("Pembeli: " + customer.getName() + " | Saldo: Rp" + String.format("%,.0f", customer.getBalance()));

        // Skenario 1: Pembelian berhasil (1 unit = Rp10.000.000)
        customer.buyProduct(laptop, 1);

        // Skenario 2: Pembelian gagal karena stok kurang (minta 5 unit, stok tersisa 2)
        customer.buyProduct(laptop, 5);

        // Skenario 3: Pembelian gagal karena saldo kurang (harga 1 unit Rp10.000.000, saldo tersisa Rp5.000.000)
        customer.buyProduct(laptop, 1);
    }
}

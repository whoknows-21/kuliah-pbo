/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Customer {
    private String id;
    private String name;
    private double balance;

    public Customer(String id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Method publik untuk menangani proses bisnis pembelian
    public void buyProduct(Product product, int quantity) {
        double totalCost = product.getPrice() * quantity;

        System.out.println("\n--- Memproses Transaksi ---");
        System.out.println("Pembeli : " + name);
        System.out.println("Barang  : " + product.getName() + " (" + quantity + " unit)");
        System.out.println("Total   : Rp" + String.format("%,.0f", totalCost));

        // Validasi 1: Ketersediaan stok
        if (product.getStock() < quantity) {
            System.out.println("Status  : GAGAL -> Stok tidak mencukupi (Tersedia: " + product.getStock() + ")");
            return;
        }

        // Validasi 2: Kecukupan saldo
        if (this.balance < totalCost) {
            System.out.println("Status  : GAGAL -> Saldo tidak mencukupi (Saldo: Rp" + String.format("%,.0f", this.balance) + ")");
            return;
        }

        // Proses mutasi saldo dan stok jika semua syarat terpenuhi
        if (product.reduceStock(quantity)) {
            this.balance -= totalCost;
            System.out.println("Status  : BERHASIL!");
            System.out.println("Sisa Saldo : Rp" + String.format("%,.0f", this.balance));
            System.out.println("Sisa Stok  : " + product.getStock());
        }
    }
}

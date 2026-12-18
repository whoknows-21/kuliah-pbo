/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Latihan;

/**
 *
 * @author USER
 */
// Interface dari materi
interface Payable {
    double calculatePay();
}

interface Taxable {
    double TAX_RATE = 0.05;
    double calculateTax();
}

// Abstract Class Employee dari materi
abstract class Employee implements Payable {
    private String name;
    private String id;
    private double baseSalary;

    public Employee(String name, String id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public double getBaseSalary() { return baseSalary; }

    public void displayInfo() {
        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);
        System.out.printf("Base : %.2f%n", baseSalary);
    }
}

// Class PermanentEmployee dari materi
class PermanentEmployee extends Employee implements Taxable {
    private double allowance;

    public PermanentEmployee(String name, String id, double baseSalary, double allowance) {
        super(name, id, baseSalary);
        this.allowance = allowance;
    }

    @Override
    public double calculatePay() {
        return getBaseSalary() + allowance;
    }

    @Override
    public double calculateTax() {
        return calculatePay() * TAX_RATE;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Allowance : %.2f%n", allowance);
        System.out.printf("Total Pay : %.2f%n", calculatePay());
        System.out.printf("Tax (5%%)  : %.2f%n", calculateTax());
    }
}

// 1. Class ContractEmployee (extends Employee)
class ContractEmployee extends Employee {
    private int overtimeHours;

    public ContractEmployee(String name, String id, double baseSalary, int overtimeHours) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double calculatePay() {
        return getBaseSalary() + (overtimeHours * 50000);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Overtime  : " + overtimeHours + " jam");
        System.out.printf("Total Pay : %.2f%n", calculatePay());
    }
}

// 2. Class Freelancer (implements Payable & Taxable)
class Freelancer implements Payable, Taxable {
    private String name;
    private double ratePerHour;
    private int hours;

    public Freelancer(String name, double ratePerHour, int hours) {
        this.name = name;
        this.ratePerHour = ratePerHour;
        this.hours = hours;
    }

    public String getName() { return name; }

    @Override
    public double calculatePay() {
        return ratePerHour * hours;
    }

    @Override
    public double calculateTax() {
        return calculatePay() * TAX_RATE;
    }
}

// 3. Class Main untuk pengujian
class MainLatihan3 {
    public static void main(String[] args) {
        Payable budi  = new PermanentEmployee("Budi", "EMP001", 3500000, 500000);
        Payable citra = new ContractEmployee("Citra", "EMP002", 3000000, 10);
        Payable andi  = new Freelancer("Andi", 150000, 20);

        System.out.printf("Gaji Budi  : %.2f%n", budi.calculatePay());
        System.out.printf("Gaji Citra : %.2f%n", citra.calculatePay());
        System.out.printf("Gaji Andi  : %.2f%n", andi.calculatePay());

        double totalGaji = budi.calculatePay() + citra.calculatePay() + andi.calculatePay();
        System.out.printf("Total gaji : %.2f%n", totalGaji);
    }
}



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanuts;

/**
 *
 * @author USER
 */
public class Employee {
    String firstName;
    String lastName;
    int age;
    boolean permanent;
    
    public Employee(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    } 
    
    public Employee(String firstName, String lastName, int age, boolean permanent){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.permanent = permanent;
    }
    
    
    public void info(){
        System.out.println("Nama Depan    :"+firstName);
        System.out.println("Nama Belakang :"+lastName);
        System.out.println("Umur          :"+age);
        System.out.println(permanent);
        System.out.println();        
    }
}

class Main{
    public static void main(String [] args){
        Employee e1 = new Employee("Rona", "Putri");
        Employee e2 = new Employee("Ahmed", "Sofyan", 25, true);
        
       e1.info();
       e2.info();
    }
}

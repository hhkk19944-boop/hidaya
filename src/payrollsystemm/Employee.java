/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package payrollsystemm;

import java.time.LocalDate;

public abstract class Employee implements Taxable,Comparable<Employee>,Bonuscalculable{
     private String id;
   private String name;
   protected double basesalary;
   private LocalDate joindate; 

    public Employee(String id, String name, double basesalary, LocalDate joindate) {
        this.id = id;
        this.name = name;
        this.basesalary = basesalary;
        this.joindate = joindate;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasesalary() {
        return basesalary;
    }

    public LocalDate getJoindate() {
        return joindate;
    }
     دال مجردة لحساب صافي المراتب
    public abstract double calculatenetsalary();
حساب الضريبة
    @Override
    public double calculatetax() {
         return calculatenetsalary()*TAX_RATE;
    }
دالة  تستخدم ترتيب تنازلي صافي مرتب

    @Override
    public int compareTo(Employee other) {
        return Double.compare(other.calculatenetsalary(), this.calculatenetsalary());
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", name=" + name + ", basesalary=" + basesalary + ", joindate=" + joindate + '}';
    }

    
    
    
   
   
}

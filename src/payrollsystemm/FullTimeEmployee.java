/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package payrollsystemm;

import java.time.LocalDate;

/**
 *
 * @author DELL
 */
الموظف
public class FullTimeEmployee extends Employee{
   private  double  allowance;

    public FullTimeEmployee( String id, String name, LocalDate joindate, double basesalary,double allowance) {
        super(id, name, basesalary, joindate);
        this.allowance = allowance;
    }

    @Override
    public double calculatenetsalary() {
         return basesalary+allowance;
    }

    @Override
    public double calculatebonus(double perfomancescore) {
        return basesalary*0.10 *perfomancescore;
    }
   
}

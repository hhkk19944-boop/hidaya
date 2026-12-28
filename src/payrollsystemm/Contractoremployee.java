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
موظف متقاعد
public class Contractoremployee extends Employee{
      private int hourlyrate;
    private int hoursworked;

    public Contractoremployee( String id, String name, LocalDate joindate, double basesalary,int hourlyrate, int hoursworked) {
        super(id, name, basesalary, joindate);
        this.hourlyrate = hourlyrate;
        this.hoursworked = hoursworked;
    }

    @Override
    public double calculatenetsalary() {
         return hourlyrate*hoursworked;
    }

    @Override
    public double calculatebonus(double perfomancescore) {
      if(perfomancescore>4.0){
                return basesalary+500;مكافاة
            
            }
            return 0;
    }
    
}

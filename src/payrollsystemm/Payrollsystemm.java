/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package payrollsystemm;

import java.util.*;
import java.time.*;


public class Payrollsystemm {


    public static void main(String[] args) {
        List<Employee> employee=new ArrayList<>();
        
  employee.add(new FullTimeEmployee("e01", "ahmed", LocalDate.of(2019, 3, 10), 5000, 1200) );
   employee.add(new FullTimeEmployee("e02", "0mer", LocalDate.of(2020, 7, 1), 6000, 1500) );
    employee.add(new FullTimeEmployee("e03", "sara", LocalDate.of(2015, 1, 20), 25, 160) );
     employee.add(new FullTimeEmployee("e04", "nour", LocalDate.of(2022, 11, 5), 30, 120) );
      employee.add(new FullTimeEmployee("e05", "alaa", LocalDate.of(2012, 5, 15), 4500, 900) );
      Collections.sort(employee); فرز القايمة تنازلي 
        System.out.println(employee);
     
      employee.sort(Comparator.comparing(Employee::getJoindate)); فرز حسب تاريخ الاقدم
        System.out.println(employee);
        double totaltax=0,totalbonus=0; حساب اجمالي الضريبة من  غير مكافاة 
        double score=4.5;
        for(Employee e:employee){
            totaltax+=e.calculatetax();
            totalbonus+=e.calculatebonus(score);
        }
        
        System.out.println(totaltax);
        System.out.println(totalbonus);
    }
    
}

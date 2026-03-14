package com.company.main;

import java.util.Scanner;
import com.company.employee.employee;
import com.company.service.employeeservice;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        employeeservice service = new employeeservice();

        try {

            System.out.println("Enter Employee Id:");
            int id=c.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name=c.nextLine();

            System.out.println("Enter Department:");
            String dept=c.nextLine();

            System.out.println("Enter Salary:");
            double salary=c.nextDouble();

            employee e = new employee(id, name, dept, salary);

            service.addEmployee(e);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
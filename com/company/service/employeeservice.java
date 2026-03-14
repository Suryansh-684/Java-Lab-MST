package com.company.service;

import java.io.*;
import com.company.employee.employee;
import com.company.exception.*;

public class employeeservice {

    String file = "employees.txt";

    public void addEmployee(employee e) throws Exception {

        if (e.sal < 10000)
            throw new invalidsalaryexception("Salary must be >=10000");

        BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));

        bw.write(e.empid+e.name+e.dept+e.sal);
        bw.newLine();

        bw.close();

        System.out.println("Employee Added");
    }
}
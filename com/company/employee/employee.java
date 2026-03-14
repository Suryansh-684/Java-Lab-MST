package com.company.employee;
public class employee {
    int empid;
    String name;
    String dept;
    double sal;
    public employee(int id, String n, String d, double s) {
        empid=id;
        name=n;
        dept=d;
        sal=s;
    }
    public void displayEmployee() {
        System.out.println(empid+name+dept+sal);
    }
}
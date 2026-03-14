package com.company.employee;
public class employee {
    public int empid;
    public String name;
    public String dept;
    public double sal;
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
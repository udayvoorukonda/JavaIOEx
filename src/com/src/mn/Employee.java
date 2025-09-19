package com.src.mn;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Employee implements Serializable {

    private int empid;
    private String empname;
    private double empsal;

    public Employee(int empid, String empname, double empsal) {
        this.empid = empid;
        this.empname = empname;
        this.empsal = empsal;
    }

    public String toString() {
        return "Employee [empid=" + empid + ", empname=" + empname + ", empsal=" + empsal + "]";
    }
	public static void main(String[] args) {

        Employee employeeToSave = new Employee(101, "Jane Smith", 75000.0);
        
        String fileName = "employee.txt";

        System.out.println(employeeToSave);

        try {
            
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);

            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

            objectOutputStream.writeObject(employeeToSave);

            objectOutputStream.close();
            fileOutputStream.close();
            
            System.out.println("data written to the file" + " "+ fileName);

        } 
        catch (Exception e) {
         
        }
        
        try {
            
            FileInputStream fileInputStream = new FileInputStream(fileName);

            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

            Employee employeeFromFile = (Employee) objectInputStream.readObject();

            objectInputStream.close();
            fileInputStream.close();

            System.out.println("The Employee object was read from the file.");
            System.out.println(employeeFromFile);

        } 
        catch (Exception e) {
            
        }
    }
}

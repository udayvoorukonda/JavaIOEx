package com.src.mn;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.Serializable;

class Employee implements Serializable {
    int employeeId;
    String name;
    double salary;

    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "Employee [ID=" + employeeId + ", Name=" + name + ", Salary=" + salary + "]";
    }
}

public class PipedIOEx {

    public static void main(String[] args) {

        try {
            PipedOutputStream pos = new PipedOutputStream();
            PipedInputStream pis = new PipedInputStream(pos);

            Thread sendingTask = new Thread(() -> { 
                try {
                    ObjectOutputStream oos = new ObjectOutputStream(pos);

                    System.out.println("Creating and sending an Employee object");
                    Employee emp = new Employee(303, "Alice Wonder", 85000.0);
                    
                    oos.writeObject(emp);
                    oos.close();

                } 
                catch (IOException e) {
                    e.printStackTrace();
                }
            });

            Thread receivingTask = new Thread(() -> {
                try {
                    ObjectInputStream ois = new ObjectInputStream(pis);
                    Employee readEmployee = (Employee) ois.readObject();

                    System.out.println("Successfully received the object");
                    System.out.println("---> " + readEmployee);

                    ois.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            sendingTask.start();
            receivingTask.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


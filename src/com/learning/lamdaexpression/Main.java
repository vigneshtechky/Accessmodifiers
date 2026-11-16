package com.learning.lamdaexpression;

import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Rahul", 35000);


        Consumer<Employee> consumer = employee -> {

            System.out.println("Employee ID: " + employee.id);
            System.out.println("Employee Name: " + employee.name);
            System.out.println("Employee Salary: " + employee.salary);

        };


        consumer.accept(emp);
    }
}





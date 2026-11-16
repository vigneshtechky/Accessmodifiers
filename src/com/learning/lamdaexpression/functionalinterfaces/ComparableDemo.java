package com.learning.lamdaexpression.functionalinterfaces;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableDemo {
    public static void main(String[] args) {
        //ordering ascending or descinding
        Comparable<Integer> intCompare = (num) -> {
            return num * 2;
        };
        System.out.println(intCompare.compareTo(5));

        //create object
        Employee e1 = new Employee(25);
        Employee e2 = new Employee(26);
        Employee e3 = new Employee(24);
        Employee e4 = new Employee(28);

//        int[] i={1,2,4};
        Employee[] empArray = {
                e1, e2, e3, e4
        };

        List<Employee> empList = Arrays.asList(empArray);


    }


}

class IntegerSort implements Comparable<Employee> {
    int number;

    @Override
    public int compareTo(Employee o) {
        if (number < 0) return -1;
        else if (number == 0) return 0;
        else return 1;
    }
}

class Employee {
    int age;

    public Employee(int age) {
        this.age = age;
    }
}

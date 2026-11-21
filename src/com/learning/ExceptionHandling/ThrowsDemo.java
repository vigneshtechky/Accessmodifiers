package com.learning.ExceptionHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Locale;

public class ThrowsDemo {
    public static void main(String[] args) throws FileNotFoundException {
        Student[] students = new Student[]{
                new Student(26),
                new Student("Vignesh", 24),
                new Student(25)
        };

        College college = new College();

        college.printStudents(students);


    }
}

class College {


    public void printStudents(Student[] students) throws FileNotFoundException {

        File file = new File("abc.txt");
        for (int i = 0; i <= students.length - 1; i++) {
            System.out.println(students[i].name.toLowerCase());
            System.out.println(students[i].age);
        }
        System.out.println("method end");

    }


}


class Student {
    String name;
    int age;


    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student(int age) {
        this.age = age;
    }
}

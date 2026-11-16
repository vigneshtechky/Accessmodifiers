package com.learning.lamdaexpression.functionalinterfaces;


import java.util.Arrays;
public class ComparableMain{

        public static void main(String[] args) {

            Student[] students = {
                    new Student(101, "Rahul", 85),
                    new Student(102, "Vignesh", 65),
                    new Student(103, "Kiran", 95)
            };

            Arrays.sort(students);

            for (Student s : students) {
                System.out.println(
                        s.id + " " + s.name + " " + s.marks
                );
            }
        }
    }






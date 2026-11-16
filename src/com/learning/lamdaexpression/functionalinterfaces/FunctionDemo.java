package com.learning.lamdaexpression.functionalinterfaces;

import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {
        Function<Integer, Integer> salaryBonus = (salary) -> {
            return salary + (salary * 10 / 100);

        };
        int result = salaryBonus.apply(30000);
        System.out.println("Final SAlary :" + result);
    }
}

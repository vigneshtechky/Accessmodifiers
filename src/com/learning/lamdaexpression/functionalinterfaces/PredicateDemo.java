package com.learning.lamdaexpression.functionalinterfaces;

import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        Predicate<Integer> isEven = (num) -> {
            return num % 2 ==0;
        };
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(7));
    }
}

package com.learning.lamdaexpression.functionalinterfaces;

import java.util.Locale;
import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<String> printName = (name) -> {
            System.out.println("Employee Name : " + name.toLowerCase());
        };
        printName.accept("Vignesh");
    }
}

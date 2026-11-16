package com.learning.lamdaexpression.functionalinterfaces;

import com.sun.org.apache.xpath.internal.objects.XNumber;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<Integer> randomNumber = () -> {
            return 100;
        };
        System.out.println(randomNumber.get());
    }
}

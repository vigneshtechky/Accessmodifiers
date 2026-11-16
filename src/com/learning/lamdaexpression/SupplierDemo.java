package com.learning.lamdaexpression;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<String> msgSupplier = () -> "Hello Ashok";
        String message = msgSupplier.get();
        System.out.println(message);
    }
}

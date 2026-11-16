package com.learning.lamdaexpression;

import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<String>printCoustmer = s -> System.out.println(s);
        printCoustmer.accept("Hello Ashok");
    }
}

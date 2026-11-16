package com.learning.lamdaexpression;

import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;

public class LamdaExpressionDemo {

    public static void main(String[] args) {
        //default Functional interfaces--Function(transforming one data type to another data type)

        Function<String, String> fI = (colour) -> {
            return colour.toLowerCase();
        };

        System.out.println("length of the String: " + fI.apply("ASHOK"));

// predicate is used to check the condition and returns Booleans
        Predicate<String> checkkumar = (name) -> {
            return name.contains("kumar");
        };

        System.out.println("kumar is present:" + checkkumar.test("ashok"));


    }
}

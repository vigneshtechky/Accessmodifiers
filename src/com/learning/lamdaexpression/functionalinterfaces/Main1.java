package com.learning.lamdaexpression.functionalinterfaces;

import java.util.function.DoublePredicate;

public class Main1 {
    public static void main(String[] args) {

      IsValid  a = (num) ->
        {
            if (num % 2 == 0) {
                return true;

            } else {
                return false;
            }
        };
    }



}


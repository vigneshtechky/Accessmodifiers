package com.learning.functionalprogramming;

import java.util.Arrays;

public class Imperative {
    public static void main(String[] args) {
//How to do
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i <= arr.length - 1; i++) {
            sum = sum + arr[i];
        }
        System.out.println(sum);
    }
}


class Declarative {
    public static void main(String[] args) {
//What to do
        int[] arr = {1, 2, 3, 4, 5};
        int sum = Arrays.stream(arr).sum();


        System.out.println(sum);
    }
}

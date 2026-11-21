package com.learning.collectionPractise;

import java.util.*;

//Vector
public class VPractise {
    public static void main(String[] args) {
//        size - no of elements present in list
//        capacity - Array Capacity
        // we created obected array
        Vector v1 = new Vector();
        v1.add("yadagiri");
        v1.add("jeevan");
        v1.add("ramreh");

        Vector v2 = new Vector();
        v2.add("Suresh");
        v2.add("Ramesh");
        //        if we add a index number it will be replaced.
        v1.add(0, "Raj");
        System.out.println(v1);
        for (int i = 0; i < v2.size(); i++) {
            v1.add(v2.get(i));
        }

        System.out.println(v1);
    }
}

package com.learning.functionalprogramming;

public class Main {
    public static void main(String[] args) {
        //lamda expression (anonomyous methodName and classname);
        Door hd = (colour) -> System.out.println("door is" + colour);
        hd.doorColour("red");

    }
}



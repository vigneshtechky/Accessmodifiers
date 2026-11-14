package com.learning.functionalprogramming;

public class Main {
    public static void main(String[] args) {
        //lamda expression (anonomyous methodName and classname);
        Door hd = () -> System.out.println("door is black");
        hd.doorColour();

    }
}



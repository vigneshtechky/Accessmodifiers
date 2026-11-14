package com.learning.functionalprogramming;

public class Main {
    public static void main(String[] args) {
        //lamda expression (anonomyous methodName and classname);
        Door hd = () -> {
            return "door colour is white";
        };

        hd.doorColour();

    }
}



package com.learning.functionalprogramming;

public class Main {
    public static void main(String[] args) {
        //lamda expression (anonomyous methodName and classname);
        Door hd = (colour) -> {
            return "door colour is" + colour;
        };
        hd.doorColour("black");

    }
}



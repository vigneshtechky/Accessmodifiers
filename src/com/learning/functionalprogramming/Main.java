package com.learning.functionalprogramming;

public class Main {
    public static void main(String[] args) {
        //lamda expression
        Door hd = () -> System.out.println("door is black");
        hd.doorColour();


        //anonyomous-->(No) class
        Door hdf = new Door() {
            @Override
            public void doorColour() {
                System.out.println("door is white");
            }
        };


        hdf.doorColour();
    }
}



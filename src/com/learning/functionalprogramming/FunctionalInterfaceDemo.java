package com.learning.functionalprogramming;

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        ThumsupBottle i = new ThumsupBottle();
        i.bottleColour();
    }
}

//   when we write a single method this is called functional interface

interface Bottle{

    void bottleColour();

    }
class ThumsupBottle implements Bottle{

    @Override
    public void bottleColour() {
        System.out.println(" Thumsup Bottle Colour is Black");
    }
}
package com.learning.functionalprogramming;

public class Main {
    public static void main(String[] args) {

        Door d = new HouseDoor();
        d.doorColour();


        Door hd = () -> System.out.println("door is black");
        hd.doorColour();
    }
}


//imperative way
class HouseDoor implements Door {
    @Override
    public void doorColour() {
        System.out.println("door colour is red");
    }
}


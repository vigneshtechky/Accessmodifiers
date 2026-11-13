package com.learning.polymorphism;

public class RunTimePolymorphism {


    public static void main(String[] args) {

        Mother m = new Son();
        //method overrding
        //interface, inheritance
        m.printName();

    }

}


class Mother {

    public void printName() {
        System.out.println("print mother name");
    }

}


class Son extends Mother {

    public void printName() {
        System.out.println("print son name");
    }
}

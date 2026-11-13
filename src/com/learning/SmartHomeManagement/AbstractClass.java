package com.learning.SmartHomeManagement;

public class AbstractClass {
    public static void main(String[] args) {
        Dell d = new Dell();
        d.Security();
        d.copy();
        d.paste();
    }


}


//non-access Modifier
abstract class Ipad implements Laptop {
    //abstract methods and non-abstract methods(method body)
    @Override
    public void Security() {

        System.out.println("security provided by Ipad");
    }

    public abstract void copy();

    public abstract void paste();


}


class Dell extends Ipad {

    @Override
    public void copy() {
        System.out.println("copy from dell");
    }

    @Override
    public void paste() {
        System.out.println("paste from dell");
    }
}


interface Laptop {
    //abstract methods
    void Security();

    void copy();

    void paste();
}
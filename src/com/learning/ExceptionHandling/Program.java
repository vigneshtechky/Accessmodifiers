package com.learning.ExceptionHandling;

public class Program {
    public static void main(String[] args){
        System.out.println("Program Execution Start");
        int fNumber = 5;
        int sNumber = 0;
        int result =0;

        try {
            result = fNumber/sNumber;
        }
       catch (ArithmeticException ae){
           System.out.println(ae.toString());//write a logic to enter this message into log files
           throw ae;//after the throw we cannot write any statments.
       }
        finally {//optional block
            System.out.println("finallyBlock");
        }
        System.out.println("output is :"+result);
        System.out.println("Program execution End");
    }
}

package com.example;

public class HelloWorld {
    public static String message(){
        return "Hello from jenkins Pipeline";
    }
    public static void main(String[] args){
        System.out.println(message());
    }
}

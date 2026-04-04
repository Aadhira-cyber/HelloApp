package com.example;

public class App
{
        public static void main(String[] args) {
        System.out.println("Starting Program...");
        UC1(args); 
        UC2(args);
        UC3(args);
    }
    public static void UC1 (String[] args) 
    {
        System.out.println( "Hello World!" );
    }
    public static void UC2(String[] args) {
        if (args.length > 0) {
        String name = args[0];
        System.out.println("Hello, "+ name + "!");
    }
    else{
        System.out.println("Hello, World!");}
    } 
    public static void UC3(String[] args){
        String name = "World";
        if (args.length>0){
            name = args[0];
        }
        System.out.println("Hello, "+name+"!");
    }

} 

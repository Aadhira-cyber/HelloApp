package com.example;

public class App
{
        public static void main(String[] args) {
        System.out.println("Starting Program...");
        UC1(args); 
        UC2(args);
        UC3(args);
        UC4(args);
        UC5(args);
        UC6(args);
        UC7(args);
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

    public static void UC4(String[] args) {
        String name;

        if (args.length == 0) {
            name = "World";
        } else {

            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }
            name = nameBuilder.toString();
        }
        System.out.println("Hello, " + name + "!");
    }

    public static void UC5 (String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;
            for (String name : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(name);
                first = false; 
            }
            System.out.println("Hello, " + nameBuilder.toString() + "!");
        }
    }

    public static void UC6(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder nameBuilder = new StringBuilder();
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }
            String finalNames = nameBuilder.toString();
            if (finalNames.length() > 0) {
                finalNames = finalNames.substring(0, finalNames.length() - 2);
            }

            System.out.println("Hello, " + finalNames + "!");
        }
    }

    public static void UC7(String[] args) {
     
        String names = "World";

        if (args.length > 0) {
            names = String.join(", ", args);
        }

        System.out.println("Hello, " + names + "!");
    }
}


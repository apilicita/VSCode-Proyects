package com.example;

import com.example.App.B;

public class App {

    static class A {
    }

    static class B {
    }

    public static void main(String[] args) {

        /*
         * Recordando el Pattern Matching con la sentencia if y el operador instanceof
         */

        A objA = new A();
        B objB = new B();

        Object obj = objA;

        if (obj instanceof A variableA)
            System.out.println("Caso 1");
        else if (obj instanceof B variableB)
            System.out.println("Caso 2");

        /* Pattern Matching con switch expresion */

        // obj = 4;
        obj = "Sebas es de Barranquilla";
        // obj = 3.14;

        String result = switch (obj) {
            case Integer i -> "It's an integer: " + i;
            case String s -> "It's a string: " + s;
            case Double d -> "It's a double: " + d;
            default -> "It's something else";
        };

        System.out.println(result);

        /* La clausula when con pattern maching */
        obj = 42;

        String category = switch (obj) {
            case Integer i when i < 0 -> "Negative integer";
            case Integer i when i > 0 -> "Positive integer";
            case Integer i -> "Zero";
            case String s when s.length() > 5 -> "Long string";
            case String s -> "Short string";
            default -> "Something else";
        };
        System.out.println(category); // Outputs: Positive integer

        
        /* Control de null */
        String str = null;
        //String str = "Sebas es de Barranquilla";
        
        String description = switch (str) {
             case null -> "It's null!";
            /*case null, default  -> "It's null or not a string!";*/
            case String s -> "It's a string of length " + s.length();
            
        };
        System.out.println(description); // Outputs: It's null!

    }
}

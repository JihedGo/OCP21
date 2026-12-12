package com.ocp.operators;

public class JavaOperators {
    public static void main(String[] args) {
        // Data Types
        int x = 1;
        int z;
        try {
            z = 100 / --x ;
            System.out.println(z);

        }catch( Exception e ) {
            System.out.println("bang");
        }
        System.out.println(x);
        System.out.println(7%4);
        // Exception throws
           /* int [] ia = {0,1,2,3};
            int idx   = ((int)(Math.random() * 101) - 50);
            System.out.println(ia[idx%ia.length]);*/
        // promotion
        /*var nullValue = switch (null) {
            case null -> null;
            case String s when s.equals("") -> "";
            default -> 3;
        };**/
        boolean isConnected = true;
        var result = isConnected ? "Connected" : "Disconnected";
        System.out.println(String.valueOf(0));
        System.out.println(result instanceof String);
        System.out.println("Result is : " + result);
    }
}

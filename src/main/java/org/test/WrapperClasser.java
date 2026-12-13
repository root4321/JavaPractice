package org.test;

public class WrapperClasser     {

    public static void main(String[] args) {

        Integer i = Integer.valueOf("10");
        Boolean b = Boolean.valueOf("true");

        System.out.println("Integer value: " + i);
        System.out.println("Boolean value: " + b);

        //implicit conversion
        int num1=12345;
        long num2=num1;

        System.out.println("Implicit conversion from int to long: " + num2);

        //explicit conversion
        long num3=123456789L;
        int num4=(int)num3;
        System.out.println("implicit conversion from int to long: " + num4);

    }
}


//package com.exam;


package com.exam;

public class calci {

    private int unusedField = 50;

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static void checkCodeQuality() {

        int unusedVariable = 100;

        System.out.println("Checking code quality");

        if (true) {
            System.out.println("This condition is always true");
        }
    }
    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else if(number < 0){
            return false;
        }
        else if(number > 0){
            return true;
        }
        else {
        	return false;
        }
        
    }


    public static boolean check() {
        return true;
    }

    public static void main(String[] args) {

        System.out.println("Addition: " + add(10, 20));
        System.out.println("Subtraction: " + subtract(20, 10));
        System.out.println("Multiplication: " + multiply(10, 20));
        System.out.println("Division: " + divide(20, 10));

        checkCodeQuality();
    }
}

package keshav.in.exception;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the div no : ");
        int num1 = sc.nextInt();
        int num2 =sc.nextInt();
        try {
            int result = num1 / num2;
            System.out.println("result is " + result);
        } catch (ArithmeticException exception){
            System.out.println("div by zero ,enter valid value");

        }catch(Throwable t){
            System.out.println("you are wrong");
        }

    }
}

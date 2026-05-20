package keshav.in.exception;

import java.util.Scanner;

public class DivTwoInteger {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your first number");
        int first =sc.nextInt();
        System.out.println("enter second");
        int second = sc.nextInt();
        try {
            int result = first/second;
            System.out.printf("result is % d",result);
        } catch(ArithmeticException exception) {
            if (exception.getMessage()
                    .equals("/ by zero")){
                System.out.println("divide by zero occurs");
            }else{
              throw exception;
           }

        }
    }
}

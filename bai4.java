
package lec_4ifelse;

import java.util.Scanner;

public class bai4 
{
    public static void main(String [] args)
    {
         Scanner sc = new Scanner(System.in);

        System.out.print("First number: ");
        int num1 = sc.nextInt();

        System.out.print("Second number: ");
        int num2 = sc.nextInt();

        System.out.print("Operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                break;
            case '-':
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                break;
            case '*':
                System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println(num1 + " / " + num2 + " = " + ((double) num1 / num2));
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid operator. Please use +, -, *, or /.");
        }
    }
}

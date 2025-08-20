
package lec_4ifelse;

import java.util.Scanner;

public class bai7 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter first  number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter third number: ");
        int c = sc.nextInt();
        int max;
        if (a >= b && a >= c) 
        {
            max = a;
        } 
        else if (b >= a && b >= c) 
        {
            max = b;
        } 
        else 
        {
            max = c;
        }

        System.out.println("So lon nhat la: " + max);
    }
}

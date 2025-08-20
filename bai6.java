
package lec_4ifelse;

import java.util.Scanner;


public class bai6 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap: ");
        double n = sc.nextDouble();
        if (n >= 9.0 && n <= 10)
        {
            System.out.println("Excellent");
        }
        else if(n >= 8.0 && n <= 8.9)
        {
            System.out.println("Good");
        }
        else if(n >= 6.5 && n <= 7.9)
        {
            System.out.println("Fair");
        }
        else if (n >= 5.0 && n <= 6.4)
        {
            System.out.println("Average");
        }
        else if(n <= 5.0)
        {
            System.out.println("Fail");
        }
        else 
        {
            System.out.println("error!!");
        }
    }
}

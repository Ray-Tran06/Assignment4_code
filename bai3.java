package lec_4ifelse;

import java.util.Scanner;

public class bai3 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " la nam nhuan.");
        } else {
            System.out.println(year + " khong phai nam nhau.");
        }
    }
}

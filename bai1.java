package lec_4ifelse;

import java.util.Scanner;

public class bai1 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap n: ");
        int n = sc.nextInt();
        
        if(n % 2 == 0)
        {
            System.out.println("So chan " + n);
        }
        else
        {
            System.out.println("So le "+ n);
        }
    }
}

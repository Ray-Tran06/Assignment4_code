
package lec_4ifelse;

import java.util.Scanner;

public class bai11 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap canh a: ");
        int a = sc.nextInt();

        System.out.print("Nhap canh b: ");
        int b = sc.nextInt();

        System.out.print("Nhap canh c: ");
        int c = sc.nextInt();

        
        if (a + b > c && a + c > b && b + c > a) 
        {
            
            if (a == b && b == c) 
            {
                System.out.println("Đay la tam giac đeu.");
            } 
            else if (a == b || b == c || a == c) 
            {
                System.out.println("Đay la tam giác can.");
            }
            else 
            {
                System.out.println("Đay la tam giac thuong.");
            }
        } 
        else 
        {
            System.out.println("Ba canh nay khong thanh !!error.");
        }
    }
}

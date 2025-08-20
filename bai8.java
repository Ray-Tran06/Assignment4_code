
package lec_4ifelse;

import java.util.Scanner;

public class bai8 
{
    public static int quadrant(double x, double y)
    {
        if (x > 0 && y > 0) 
        {
            return 1; 
        } 
        else if (x < 0 && y > 0) 
        {
            return 2; 
        } 
        else if (x < 0 && y < 0) 
        {
            return 3; 
        } 
        else 
        {
            return 0;
        }
    }
    public static void main (String [] args)
    {
       Scanner sc = new Scanner(System.in);

        System.out.println("nhap x: ");
        double x = sc.nextDouble();
        System.out.println("Nhap y: ");
        double y = sc.nextDouble();
        System.out.println("Diem toa do la: " + quadrant(x, y));
    }
}

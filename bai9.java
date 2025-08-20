
package lec_4ifelse;

import java.util.Scanner;

public class bai9 
{
    public static void main (String [] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap: ");
        int n = sc.nextInt();
        int giatriTuyetDoi = (n >= 0) ? n : -n;

        System.out.println("Gia tri tuyet doi la: " + giatriTuyetDoi); 
    }
}
